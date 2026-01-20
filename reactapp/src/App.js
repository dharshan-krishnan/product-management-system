import React, { useState } from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Login from "./components/Login";
import Register from "./components/Register";
import NavBar from "./components/NavBar";
import Home from "./components/Home";
import AddProduct from "./components/AddProduct";
import ViewProduct from "./components/ViewProduct";
import Footer from "./components/Footer";
import "./App.css";

function App() {
  const [loggedIn, setLoggedIn] = useState(true);

  return (
    <Router>
      {/* Navbar is shown regardless of login for now */}
      {loggedIn && <NavBar/>} 

      <Routes>
        
        <Route path="/register" element={<Register />} />
        <Route path="/" element={<Login setLoggedIn={setLoggedIn} />} />
        <Route path="/home" element={<Home />} />
        <Route path="/add" element={<AddProduct />} />
        <Route path="/view" element={<ViewProduct />} />
        
      </Routes>

      <Footer />
    </Router>
  );
}

export default App;





// // import React from 'react';
// // import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
// // import Navbar from './components/NavBar';
// // import Login from './components/Login';
// // import Register from './components/Register';
// // import DashBoard from './components/DashBoard';
// // import Home from './components/Home';
// // import AddProduct from './components/AddProduct';
// // import ViewProduct from './components/ViewProduct';
// // import ProductPage from './components/ProductPage';
// // import CategoryPage from './components/CategoryPage';
// // import InventoryPage from './components/InventoryPage';
// // import SupplierPage from './components/SupplierPage';
// // import './App.css';

// // function App() {
// //   const token = localStorage.getItem('auth_token');
// //   return (
// //     <Router>
// //       <Navbar />
// //       <Routes>
// //         <Route path="/" element={token ? <DashBoard /> : <Navigate to="/login" />} />
// //         <Route path="/login" element={<Login />} />
// //         <Route path="/register" element={<Register />} />
// //         <Route path="/home" element={<Home />} />
// //         <Route path="/add" element={<AddProduct />} />
// //         <Route path="/view" element={<ViewProduct />} />
// //         <Route path="/products" element={<ProductPage />} />
// //         <Route path="/categories" element={<CategoryPage />} />
// //         <Route path="/inventory" element={<InventoryPage />} />
// //         <Route path="/suppliers" element={<SupplierPage />} />
// //       </Routes>
// //     </Router>
// //   );
// // }
// // export default App;

// import React, {useState} from 'react';
// import Home from './components/Home';
// import AddProduct from './components/AddProduct';
// import ViewProduct from './components/ViewProduct';
// import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
// import NavBar from './components/NavBar';
// import Login from './components/Login';
// import Register from './components/Register';
// import Dashboard from './components/DashBoard';
// import ProductPage from './components/ProductPage';
// import CategoryPage from './components/CategoryPage';
// import InventoryPage from './components/InventoryPage';
// import SupplierPage from './components/SupplierPage';
// import './App.css';
// // import { useState } from 'react';

// function App() {
//   const token = localStorage.getItem('auth_token');
//   const [loggedIn, setLoggedIn] = useState(false);

//   return (
//     <Router>
//       {/* <NavBar /> */}
//       {loggedIn && <NavBar/>} 
//       <Routes>
//       <Route path="/" element={<Login setLoggedIn={setLoggedIn} />} />
//         <Route path="/" element={token ? <Dashboard /> : <Navigate to="/login" />} />
//         <Route path="/home" element={<Home />} />
//         <Route path="/add" element={<AddProduct />} />
//         <Route path="/view" element={<ViewProduct />} />
//         <Route path="/" element={token ? <Dashboard /> : <Navigate to="/login" />} />
//         {/* <Route path="/login" element={<Login />} /> */}

//         <Route path="/register" element={<Register />} />
//         <Route path="/products" element={<ProductPage />} />
//         <Route path="/categories" element={<CategoryPage />} />
//         <Route path="/inventory" element={<InventoryPage />} />
//         <Route path="/suppliers" element={<SupplierPage />} />
//       </Routes>
//     </Router>
//   );
// }
// export default App;
