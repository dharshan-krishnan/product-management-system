
import React, { useState } from "react";
import "./AddProduct.css";

function AddProduct() {
    const [form, setForm] = useState({
        productName: "",
        productCategory: "",
        supplierPhone: "",
        manufactureDate: "",
        productType: "",
        lastSuppliedTo: "",
    });

    const [errors, setErrors] = useState({});

    const validate = () => {
        let tempErrors = {};
        if (!form.productName) tempErrors.productName = "Product name is required";
        if (!form.productCategory) tempErrors.productCategory = "Category is required";
        if (!form.supplierPhone) tempErrors.supplierPhone = "Supplier phone is required";
        if (!form.manufactureDate) tempErrors.manufactureDate = "Manufacture date is required";
        if (!form.productType) tempErrors.productType = "Product type is required";
        if (!form.lastSuppliedTo) tempErrors.lastSuppliedTo = "Last supplied to is required";
        setErrors(tempErrors);
        return Object.keys(tempErrors).length === 0;
    };

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        if (validate()) {
            await fetch("https://8080-fcbefbeeeddfefebbbebeaddeeeaffeffa.premiumproject.examly.io/addProduct", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(form)
            });
            alert("Product added successfully!");
            setForm({
                productName: "",
                productCategory: "",
                supplierPhone: "",
                manufactureDate: "",
                productType: "",
                lastSuppliedTo: "",
            });
        }
    };

    return (
        <div className="add-product">
            <h2>Add New Product</h2>
            <form onSubmit={handleSubmit}>
                <label htmlFor="productName">Product Name:</label>
                <input id="productName" name="productName" value={form.productName} onChange={handleChange} />
                {errors.productName && <p className="error">{errors.productName}</p>}

                <label htmlFor="productCategory">Product Category:</label>
                <input id="productCategory" name="productCategory" value={form.productCategory} onChange={handleChange} />
                {errors.productCategory && <p className="error">{errors.productCategory}</p>}

                <label htmlFor="supplierPhone">Supplier Phone:</label>
                <input id="supplierPhone" name="supplierPhone" value={form.supplierPhone} onChange={handleChange} />
                {errors.supplierPhone && <p className="error">{errors.supplierPhone}</p>}

                <label htmlFor="manufactureDate">Manufacture Date:</label>
                <input id="manufactureDate" type="date" name="manufactureDate" value={form.manufactureDate} onChange={handleChange} />
                {errors.manufactureDate && <p className="error">{errors.manufactureDate}</p>}

                <label htmlFor="productType">Product Type:</label>
                <select id="productType" name="productType" value={form.productType} onChange={handleChange}>
                    <option value="">--Select--</option>
                    <option value="Raw Material">Raw Material</option>
                    <option value="Finished Goods">Finished Goods</option>
                    <option value="Consumable">Consumable</option>
                </select>
                {errors.productType && <p className="error">{errors.productType}</p>}

                <label htmlFor="lastSuppliedTo">Last Supplied To:</label>
                <select id="lastSuppliedTo" name="lastSuppliedTo" value={form.lastSuppliedTo} onChange={handleChange}>
                    <option value="">--Select--</option>
                    <option value="Client A">Client A</option>
                    <option value="Client B">Client B</option>
                    <option value="Client C">Client C</option>
                    <option value="Client D">Client D</option>
                </select>
                {errors.lastSuppliedTo && <p className="error">{errors.lastSuppliedTo}</p>}

                <button type="submit">Add Product</button>
            </form>
        </div>
    );
}

export default AddProduct;
