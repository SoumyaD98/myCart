import { BrowserRouter,Navigate,Route, Routes } from 'react-router-dom';
import LoginPage from './pages/LoginPage';
import { AuthProvider } from './auth/AuthContext';
import RequireAuth from './auth/RequireAuth';
import DashboardPage from './pages/DashboardPage';
import AppLayout from './layout/AppLayout';
import ProductsPage from './pages/ProductsPage';
import OrderPage from './pages/OrderPage';
import AdminPage from './pages/AdminPage';

function App() {
  return (
    <BrowserRouter>
    <AuthProvider>
    <Routes>
      <Route path='/login' element={<LoginPage/>}/>
      <Route element={<RequireAuth allowGuest={true}/>}>
      <Route element={<AppLayout/>}>
      <Route path="/products" element={<ProductsPage/>}></Route>
      <Route path="/" element={<DashboardPage/>}></Route>
      </Route>
      </Route>
      <Route element={<RequireAuth/>}>
      <Route element={<AppLayout/>}>
      <Route path="/products" element={<ProductsPage/>}></Route>
      <Route path="/orders" element={<OrderPage/>}></Route>
      <Route path="/admin" element={<AdminPage/>}></Route>
      <Route path="/" element={<DashboardPage/>}>
      </Route>
      </Route>
      <Route path='*' element={<Navigate to="/" replace/>}/>
      </Route>
    </Routes>
    </AuthProvider>
    </BrowserRouter>
  );
}

export default App;
