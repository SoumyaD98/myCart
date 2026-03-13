import React from "react";
import { Link, Outlet } from "react-router-dom";
import { useAuth } from "../auth/AuthContext";

export default function AppLayout(){
  const{user,logout} = useAuth();
  return(
    <>
    <div className="navbar">
      <div className="navbar-inner">
        <div className="row">
          <div className="brand">MyCart</div>
          <Link to="/" className="badge">Dashboard</Link>
          <Link to="/products" className="badge">Products</Link>
          {user?.role!=="GUEST" && <Link to="/orders" className="badge">Orders</Link>}
          {user?.role==="ADMIN" && <Link to="/admin" className="badge">Admin</Link>}
        </div>
        <div className="row">
        {user?.role ==="GUEST" ? (
          <>
           <span className="badge">Guest</span>
           <button onClick={logout} className="badge" style={{cursor:"pointer"}}>
            Login
          </button>
          </>
        ):(
          <>
          <span className="badge">{user?.email}</span>
          <span className="badge">{user?.role}</span>
          <button onClick={logout} className="badge" style={{cursor:"pointer"}}>
            Logout
          </button>
          </>)}
        </div>
      </div>
    </div>
    <div className="container">
      <Outlet/>
    </div>
    </>
  )
}