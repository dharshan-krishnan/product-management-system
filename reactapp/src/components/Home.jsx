import React from "react";
import { Link } from "react-router-dom";
import "./Home.css";

function Home() { 
return (
  <div className="home">
    <h1>Welcome to the Product Management System</h1>
    <p>
      Manage your products effectively — add, view, and maintain product
      records with ease.
    </p>
    <div>
      <img
        src="https://www.pngmart.com/files/23/Cart-Icon-PNG-HD.png"
        alt="Home Banner"
        style={{ width: "100%", height: "auto" }}
      />
    </div>
    <Link to="/add">Add Product</Link>
  </div>
);
 }

export default Home;



