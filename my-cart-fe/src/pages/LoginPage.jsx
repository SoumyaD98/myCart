import React,{useEffect,useState} from "react";
import { useAuth } from "../auth/AuthContext";
import { useNavigate } from "react-router-dom";

export default function LoginPage(){
  const {login,loading,user,continueAsGuest} = useAuth();
  const navigate = useNavigate();
  const [username,setUsername] = useState("");
  const [password,setPassword] = useState("");
  const [error,setError] = useState(null);

  useEffect(()=>{
    if(user && user.role!=="GUEST")navigate("/",{replace:true});
  },[user,navigate])

  const onSubmit = async(e)=>{
    e.preventDefault();
    setError("");
    const res = await login(username,password);
    if(!res.ok){
      setError(res.message);
      return;
    }
    // navigate("/",{replace:true});
  };

  return (
    <div className="container" style={{ maxWidth: 520, marginTop: 90 }}>
      <div className="card">
        <h2 style={{ marginTop: 0 }}>Login</h2>
        {/* <p style={{ color: "var(--muted)", marginTop: 6 }}>
          We call <b>/me</b> after login to get your role.
        </p> */}

        {error && <div className="alert">{error}</div>}

        <form onSubmit={onSubmit}>
          <label>
            Email
            <input className="input" value={username} onChange={(e) => setUsername(e.target.value)} />
          </label>

          <div style={{ height: 12 }} />

          <label>
            Password
            <input
              className="input"
              type="password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
            />
          </label>

          <div style={{ height: 16 }} />

          <button className="btn" disabled={loading}>
            {loading ? "Logging in..." : "Login"}
          </button>
          <div style={{height:12}}/>
          <button 
            type="button"
            className="btn"
            style={{background:"transparent", border:"1px solid var(--border)"}}
            onClick={() => {
              continueAsGuest();
              navigate("/")
            }}
            >
              Continue as Guest
            </button>
        </form>
      </div>
    </div>
 
  )
}