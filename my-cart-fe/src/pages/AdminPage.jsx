import React, { useState } from "react";
import { http } from "../api/http";
import Toast from "../components/Toast";
 
export default function AdminPage() {
  const [name, setName] = useState("");
  const [price, setPrice] = useState("");
 
  const [stockProductId, setStockProductId] = useState("");
  const [stockQty, setStockQty] = useState("");
 
  const [toast, setToast] = useState({ type: "success", message: "" });
 
  const createProduct = async (e) => {
    e.preventDefault();
 
    if (!name.trim()) return setToast({ type: "error", message: "Name is required" });
    const p = Number(price);
    if (!p || p <= 0) return setToast({ type: "error", message: "Price must be > 0" });
 
    try {
      const res = await http.post("products/admin/createProduct", { name: name.trim(), price: p });
      setToast({ type: "success", message: `Product created with id: ${res.data.id}` });
      setName("");
      setPrice("");
    } catch (e) {
      setToast({ type: "error", message: "Create product failed" });
    }
  };
 
  const setStock = async (e) => {
    e.preventDefault();
 
    const pid = Number(stockProductId);
    const q = Number(stockQty);
 
    if (!pid || pid <= 0) return setToast({ type: "error", message: "Valid productId required" });
    if (q < 0 || Number.isNaN(q)) return setToast({ type: "error", message: "Qty must be >= 0" });
 
    try {
      await http.put(`inventory/admin/${pid}/stock`, null, { params: { qty: q } });
      setToast({ type: "success", message: `Stock updated for product ${pid}` });
      setStockProductId("");
      setStockQty("");
    } catch (e) {
      setToast({ type: "error", message: "Update stock failed" });
    }
  };
 
  return (
    <div>
      <h2>Admin</h2>
 
      <div className="card" style={{ marginBottom: 16 }}>
        <div style={{ fontWeight: 800, marginBottom: 10 }}>Create Product</div>
 
        <form onSubmit={createProduct}>
          <label>
            Name
            <input className="input" value={name} onChange={(e) => setName(e.target.value)} />
          </label>
 
          <div style={{ height: 12 }} />
 
          <label>
            Price
            <input
              className="input"
              type="number"
              value={price}
              onChange={(e) => setPrice(e.target.value)}
              min={0}
              step="0.5"
            />
          </label>
 
          <div style={{ height: 16 }} />
 
          <button className="btn" type="submit">
            Create
          </button>
        </form>
      </div>
 
      <div className="card">
        <div style={{ fontWeight: 800, marginBottom: 10 }}>Set Stock</div>
 
        <form onSubmit={setStock}>
          <label>
            Product ID
            <input
              className="input"
              value={stockProductId}
              onChange={(e) => setStockProductId(e.target.value)}
              placeholder="e.g. 1"
            />
          </label>
 
          <div style={{ height: 12 }} />
 
          <label>
            Qty
            <input
              className="input"
              type="number"
              value={stockQty}
              onChange={(e) => setStockQty(e.target.value)}
              placeholder="e.g. 10"
            />
          </label>
 
          <div style={{ height: 16 }} />
 
          <button className="btn" type="submit">
            Update Stock
          </button>
        </form>
      </div>
 
      <Toast type={toast.type} message={toast.message} onClose={() => setToast({ type: "success", message: "" })} />
    </div>
  );
}