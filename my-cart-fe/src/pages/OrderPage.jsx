import React, { useEffect, useState } from "react";
import { http } from "../api/http";
import Toast from "../components/Toast";
 
export default function OrdersPage() {
  const [orders, setOrders] = useState([]);
  const [page, setPage] = useState(0); 
  const [size, setSize] = useState(5);
  const [totalPages, setTotalPages] = useState(0);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
 
  const [productId, setProductId] = useState("");
  const [qty, setQty] = useState(1);
 
  const [toast, setToast] = useState({ type: "success", message: "" });
 
  const loadOrders = async (p = page, s = size) => {
    setLoading(true);
    setError("");
    try {
      const res = await http.get("/customer/orders", {
        params: { page: p, size: s },
      });

      setOrders(res.data.content || []);
      setTotalPages(res.data.totalPages ?? 0);
    } catch (e) {
      setError("Failed to load orders");
    } finally {
      setLoading(false);
    }
  };
 
  useEffect(() => {
    loadOrders(page, size);
  }, [page, size]);
 
  const createOrder = async (e) => {
    e.preventDefault();
 
    const pid = Number(productId);
    const q = Number(qty);
 
    if (!pid || pid <= 0) return setToast({ type: "error", message: "Enter valid productId" });
    if (!q || q <= 0) return setToast({ type: "error", message: "Enter valid qty" });
 
    try {

      await http.post("/customer/orders", {
        items: [{ productId: pid, qty: q }],
      });
 
      setToast({ type: "success", message: "Order placed successfully" });
      setProductId("");
      setQty(1);
      setPage(0);
      await loadOrders(0, size);
    } catch (e) {
      setToast({ type: "error", message: "Order creation failed" });
    }
  };
 
  const cancelOrder = async (orderId) => {
    try {
      await http.patch(`/customer/orders/${orderId}/cancel`);
      setToast({ type: "success", message: `Order ${orderId} cancelled` });
      await loadOrders(page, size);
    } catch (e) {
      setToast({ type: "error", message: `Cancel failed for order ${orderId}` });
    }
  };
 
  return (
    <div>
      <h2>My Orders</h2>
 
      {error && <div className="alert">{error}</div>}
      <div className="card" style={{ marginBottom: 16 }}>
        <div style={{ fontWeight: 800, marginBottom: 10 }}>Quick Order</div>
 
        <form onSubmit={createOrder} className="row" style={{ alignItems: "flex-end", flexWrap: "wrap" }}>
          <div style={{ minWidth: 220 }}>
            <label>
              Product ID
              <input
                className="input"
                value={productId}
                onChange={(e) => setProductId(e.target.value)}
                placeholder="e.g. 1"
              />
            </label>
          </div>
 
          <div style={{ minWidth: 220 }}>
            <label>
              Qty
              <input
                className="input"
                type="number"
                value={qty}
                onChange={(e) => setQty(e.target.value)}
                min={1}
              />
            </label>
          </div>
 
          <button className="badge" style={{ cursor: "pointer", padding: "10px 14px" }} type="submit">
            Place Order
          </button>
        </form>
      </div>
 
      <div className="row" style={{ marginBottom: 12 }}>
        <span className="badge">
          Page: {page + 1} / {Math.max(totalPages, 1)}
        </span>
 
        <label className="badge" style={{ cursor: "pointer" }}>
          Size:&nbsp;
          <select
            value={size}
            onChange={(e) => {
              setPage(0);
              setSize(Number(e.target.value));
            }}
          >
            <option value={5}>5</option>
            <option value={10}>10</option>
          </select>
        </label>
 
        <button
          className="badge"
          style={{ cursor: "pointer" }}
          onClick={() => setPage((p) => Math.max(p - 1, 0))}
          disabled={page === 0 || loading}
        >
          Prev
        </button>
 
        <button
          className="badge"
          style={{ cursor: "pointer" }}
          onClick={() => setPage((p) => (p + 1 < totalPages ? p + 1 : p))}
          disabled={loading || page + 1 >= totalPages}
        >
          Next
        </button>
      </div>
 
      {loading ? (
        <div className="card">Loading...</div>
      ) : (
        <div className="card" style={{ padding: 0, overflow: "hidden" }}>
          <table style={{ width: "100%", borderCollapse: "collapse" }}>
            <thead>
              <tr style={{ background: "rgba(255,255,255,0.04)" }}>
                <th style={{ textAlign: "left", padding: 12 }}>ID</th>
                <th style={{ textAlign: "left", padding: 12 }}>Status</th>
                <th style={{ textAlign: "left", padding: 12 }}>Total</th>
                <th style={{ textAlign: "left", padding: 12 }}>Created</th>
                <th style={{ padding: 12 }} />
              </tr>
            </thead>
            <tbody>
              {orders.map((o) => (
                <tr key={o.id} style={{ borderTop: "1px solid var(--border)" }}>
                  <td style={{ padding: 12 }}>{o.id}</td>
                  <td style={{ padding: 12 }}>
                    <span className="badge">{o.status}</span>
                  </td>
                  <td style={{ padding: 12 }}>{o.totalAmount ?? "-"}</td>
                  <td style={{ padding: 12 }}>
                    {o.createdAt ? new Date(o.createdAt).toLocaleString() : "-"}
                  </td>
                  <td style={{ padding: 12 }}>
                    {o.status === "CREATED" && (
                      <button
                        className="badge"
                        style={{ cursor: "pointer" }}
                        onClick={() => cancelOrder(o.id)}
                      >
                        Cancel
                      </button>
                    )}
                  </td>
                </tr>
              ))}
 
              {orders.length === 0 && (
                <tr>
                  <td colSpan={5} style={{ padding: 16, color: "var(--muted)" }}>
                    No orders found
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      )}
 
      <Toast type={toast.type} message={toast.message} onClose={() => setToast({ type: "success", message: "" })} />
    </div>
  );
}
 