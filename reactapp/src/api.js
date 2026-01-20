const BASE_URL = "https://8080-fcbefbeeeddfefebbbebeaddeeeaffeffa.premiumproject.examly.io";

export const api = {
    addProduct: async (productData) => {
        const response = await fetch(`${BASE_URL}/addProduct`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(productData),
        });

        if (!response.ok) {
            throw new Error(`Failed to add product:${response.statusText}`);
        }

        return response.json();
    },

    getAllProducts: async () => {
        const response = await fetch(`${BASE_URL}/getAllProduct`);
        if (!response.ok) {
            throw new Error(`Failed to fetch products:${response.statusText}`);
        }
        return response.json();
    },

    updateProduct: async (id, productData) => {
        const response = await fetch(`${BASE_URL}/updateProduct/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(productData),
        });

        if (!response.ok) {
            throw new Error(`Failed to update product:${response.statusText}`);
        }

        return response.json();
    },

    deleteProduct: async (id) => {
        const response = await fetch(`${BASE_URL}/deleteProduct/${id}`, {
            method: "DELETE",
        });

        if (!response.ok) {
            throw new Error(`Failed to delete product:${response.statusText}`);
        }
    },
};

export default api;