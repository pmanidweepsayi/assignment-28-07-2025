import React, { useState } from "react";

const Electronics = () => {
  const [name] = useState("Laptop");
  const [brand, setBrand] = useState("Dell");
  const [price, setPrice] = useState(50000);

  const updateBrand = () => {
    setBrand("HP");
  };

  const increasePrice = () => {
    setPrice(price + 5000);
  };

  return (
    <div>
      <h2>Electronics Item</h2>
      <p><strong>Name:</strong> {name}</p>
      <p><strong>Brand:</strong> {brand}</p>
      <p><strong>Price:</strong> ₹{price}</p>

      <button onClick={updateBrand}>Update Brand</button>
      <button onClick={increasePrice}>Increase Price</button>
    </div>
  );
};

export default Electronics;
