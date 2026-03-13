import React from "react";
import { Navigate,Outlet } from "react-router-dom";
import { useAuth } from "./AuthContext";

export default function RequireAuth({allowGuest = false}){
  const {user,loading} = useAuth();
  if(loading)
    return <div style={{padding:30}}>Checking session...</div>
  if(!user)
    return <Navigate to="/login" replace />
  if(!allowGuest && user.role === "GUEST")
    return <Navigate to="/login" replace />
  return <Outlet />
}