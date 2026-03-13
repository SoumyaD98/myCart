import React, { useEffect, useState } from "react";
import { http } from "../api/http";
import { useAuth } from "../auth/AuthContext";
 
export default function DashboardPage() {
  const { user } = useAuth();
  const [top, setTop] = useState([]);
  const [loading, setLoading] = useState(false);
  const [err, setErr] = useState("");
 
  useEffect(() => {
    // if (!user || user.role === "GUEST") return;
 
    const load = async () => {
      setLoading(true);
      setErr("");
      try {
        const res = await http.get("/products/top", { params: { limit: 5 } });
        setTop(res.data || []);
      } catch (e) {
        setErr("Failed to load top-selling products");
      } finally {
        setLoading(false);
      }
    };
 
    load();
  }, [user]);
 
  return (
    <div>
      <h2>Dashboard</h2>
 
      <div className="card" style={{ marginBottom: 16 }}>
        <div style={{ fontWeight: 800, fontSize: 16 }}>Welcome</div>
        <div style={{ color: "var(--muted)", marginTop: 6 }}>
          Logged in as <span className="badge">{user?.role}</span>
        </div>
      </div>
 
      <div className="card">
        <div style={{ display: "flex", justifyContent: "space-between", gap: 12 }}>
          <div style={{ fontWeight: 800 }}>Top Selling Products</div>
          <span className="badge">limit=5</span>
        </div>
 
        {err && <div className="alert">{err}</div>}
 
        {loading ? (
          <div style={{ color: "var(--muted)", marginTop: 12 }}>Loading...</div>
        ) : (
          <div style={{ marginTop: 12, overflowX: "auto" }}>
            <table style={{ width: "100%", borderCollapse: "collapse" }}>
              <thead>
                <tr style={{ background: "rgba(255,255,255,0.04)" }}>
                  <th style={{ textAlign: "left", padding: 10 }}>Product</th>
                  <th style={{ textAlign: "left", padding: 10 }}>Units Sold</th>
                </tr>
              </thead>
              <tbody>
                {top.map((row, idx) => (
                  <tr key={idx} style={{ borderTop: "1px solid var(--border)" }}>
                    <td style={{ padding: 10 }}>{row.productName ?? null}</td>
                    <td style={{ padding: 10 }}>{row.quantity ?? 0}</td>
                  </tr>
                ))}
 
                {top.length === 0 && (
                  <tr>
                    <td colSpan={2} style={{ padding: 12, color: "var(--muted)" }}>
                      No data yet
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}
 