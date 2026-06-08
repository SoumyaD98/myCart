import { BrowserRouter,Navigate,Route, Routes } from 'react-router-dom';
import LoginPage from './pages/LoginPage';
import { AuthProvider } from './auth/AuthContext';
import RequireAuth from './auth/RequireAuth';
import DashboardPage from './pages/DashboardPage';
import AppLayout from './layout/AppLayout';
import ProductsPage from './pages/ProductsPage';
import OrderPage from './pages/OrderPage';
import AdminPage from './pages/AdminPage';
import { useEffect } from 'react';
import { useAuth } from './auth/AuthContext';

function App() {
 
//Without this on page refresh user becomes null and logs out immediately
const { loadUserFromToken } = useAuth();

useEffect(() => {
  loadUserFromToken();
}, [loadUserFromToken]);

  return (
    <BrowserRouter>
    {/* <AuthProvider> */}
    <Routes>
      <Route path='/login' element={<LoginPage/>}/>

      {/* ✅ PUBLIC + GUEST */}
      <Route element={<RequireAuth allowGuest={true}/>}>
      <Route element={<AppLayout/>}>
      <Route path="/products" element={<ProductsPage/>}></Route>
      <Route path="/" element={<DashboardPage/>}></Route>
      </Route>
      </Route>

      {/* ✅ AUTHENTICATED ONLY */}
      <Route element={<RequireAuth/>}>
      <Route element={<AppLayout/>}>
      {/* <Route path="/products" element={<ProductsPage/>}></Route> */}
      <Route path="/orders" element={<OrderPage/>}></Route>
      <Route path="/admin" element={<AdminPage/>}></Route>
      {/* <Route path="/" element={<DashboardPage/>}> */}
      {/* </Route> */}
      </Route>
      <Route path='*' element={<Navigate to="/" replace/>}/>
      </Route>
    </Routes>
    {/* </AuthProvider> */}
    </BrowserRouter>
  );
}

export default App;
