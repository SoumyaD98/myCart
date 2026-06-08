import React, { useEffect, useState } from "react";
import { http } from "../api/http";
 
export default function ProductsPage() {
  const [items, setItems] = useState([]);
  const [page, setPage] = useState(0);     
  const [size, setSize] = useState(10);
  const [totalPages, setTotalPages] = useState(0);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
 
  useEffect(() => {
    const load = async () => {
      setLoading(true);
      setError("");
      try {
        const res = await http.get("/products", {
          params: { page, size }
        });
 
        setItems(res.data?.content || []);
        setTotalPages(res.data?.totalPages ?? 0);
      } catch (e) {
        setError("Failed to load products");
      } finally {
        setLoading(false);
      }
    };
 
    load();
  }, [page, size]);
 
  return (
    <div>
      <h2>Products</h2>
 
      {error && <div className="alert">{error}</div>}
 
      <div className="row" style={{ marginBottom: 12 }}>
        <span className="badge">Page: {page + 1} / {Math.max(totalPages, 1)}</span>
 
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
            <option value={20}>20</option>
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
                <th style={{ textAlign: "left", padding: 12 }}>Name</th>
                <th style={{ textAlign: "left", padding: 12 }}>Price</th>
                <th style={{ textAlign: "left", padding: 12 }}>Status</th>
              </tr>
            </thead>
            <tbody>
              {items.map((p) => (
                <tr key={p.id} style={{ borderTop: "1px solid var(--border)" }}>
                  <td style={{ padding: 12 }}>{p.id}</td>
                  <td style={{ padding: 12 }}>{p.name}</td>
                  <td style={{ padding: 12 }}>{p.price}</td>
                  <td style={{ padding: 12 }}>
                    <span className="badge">{p.active ? "ACTIVE":"INACTIVE"}</span>
                  </td>
                </tr>
              ))}
 
              {items.length === 0 && (
                <tr>
                  <td colSpan={4} style={{ padding: 16, color: "var(--muted)" }}>
                    No products found
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}