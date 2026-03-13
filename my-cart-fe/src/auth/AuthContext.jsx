import React,{createContext, useContext,
  useMemo,useState
} from "react";

import { http, setBasicAuth, clearAuth } from "../api/http";

const AuthContext = createContext(null);

export function AuthProvider({children}){
  const[user,setUser] = useState(null);
  const[loading,setLoading] = useState(false);
  const login = async(username,password)=>{
    setLoading(true);
    try{
      setBasicAuth(username,password);
      const res = await http.get("/me"); //Backend returns {email,role}
      setUser(res.data);
      return{ok:true}
    }catch(e){
      clearAuth();
      setUser(null);
      return{ok:false,message:"Invalid credentials or server not reachable"};
    }finally{
      setLoading(false);
    }
  };

  const logout =()=>{
    clearAuth();
    setUser(null);
  };

  const continueAsGuest = ()=>{
    clearAuth();
    setUser({role:"GUEST"})
  }

  const value = useMemo(()=>({
    user,loading,login,logout,continueAsGuest
  }),[user,loading]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>

}

export function useAuth(){
  return useContext(AuthContext);
}