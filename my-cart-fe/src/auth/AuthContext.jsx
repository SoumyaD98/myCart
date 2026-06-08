import React,{createContext, useCallback, useContext,
  useMemo,useState
} from "react";

import { http } from "../api/http";

const AuthContext = createContext(null);

export function AuthProvider({children}){
  const[user,setUser] = useState(null);
  const[loading,setLoading] = useState(false);
  //JWT based login
  const login = async(username,password)=>{
    setLoading(true);
    try{

      // setBasicAuth(username,password);

      //CALL LOGIN API
      const res = await http.post("/auth/login", {
        username,
        password
      });

      //STORE TOKEN
      const token = res.data;
      localStorage.setItem("token",token);

      //GET USER AND ROLE
      const payload = JSON.parse(atob(token.split(".")[1]));
      setUser({
        email: payload.sub,
        role: payload.role
      });
      return { ok: true };

      // const res = await http.get("/me"); //Backend returns {email,role}
      // setUser(res.data);
      // return{ok:true}
    }catch(e){
      // clearAuth();
      localStorage.removeItem("token");
      setUser(null);
      return{ok:false,message:"Invalid credentials or server not reachable"};
    }finally{
      setLoading(false);
    }
  };

  const logout =()=>{
    // clearAuth();
    localStorage.removeItem("token");
    setUser(null);
  };

  
// ✅ OPTIONAL: restore session on refresh
const loadUserFromToken = useCallback(() => {
  const token = localStorage.getItem("token");

  if (token) {
    try {
      const payload = JSON.parse(atob(token.split(".")[1]));
      setUser({
        email: payload.sub,
        role: payload.role
      });
    } catch {
      localStorage.removeItem("token");
      setUser({role:"GUEST"});
    }
  }
  else{
    localStorage.removeItem("token");
    setUser({role:"GUEST"});
  }
},[]);

  const continueAsGuest = ()=>{
    // clearAuth();
    localStorage.removeItem("token");
    setUser({role:"GUEST"});
  }

  const value = useMemo(()=>({
    user,loading,login,logout,continueAsGuest,loadUserFromToken
  }),[user,loading]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>

}

export function useAuth(){
  return useContext(AuthContext);
}