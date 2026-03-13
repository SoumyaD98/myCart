import React from "react";
 
export default function Toast({ type = "success", message, onClose }) {
  if (!message) return null;
 
  const bg =
    type === "error"
      ? "rgba(255, 92, 108,0.5)"
      : "rgba(79, 123, 255, 0.5)";
 
  const border =
    type === "error"
      ? "1px solid rgba(255, 92, 108, 0.25)"
      : "1px solid rgba(79, 124, 255, 0.25)";
 
  return (
    <div
      className="card"
      style={{
        position: "fixed",
        right: 20,
        bottom: 20,
        width: 360,
        padding: 14,
        background: bg,
        border,
      }}
    >
      <div style={{ display: "flex", justifyContent: "space-between", gap: 10 }}>
        <div style={{ fontWeight: 700 }}>
          {type === "error" ? "Error" : "Success"}
        </div>
        <button className="badge" style={{ cursor: "pointer" }} onClick={onClose}>
          Close
        </button>
      </div>
      <div style={{ marginTop: 8, color: "var(--text)" }}>{message}</div>
    </div>
  );
}
 