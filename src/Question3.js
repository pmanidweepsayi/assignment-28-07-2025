import React, { useState } from "react";

const Phone = () => {
  const [phone, setPhone] = useState({
    brand: "Samsung",
    model: "S23",
    price: 70000,
  });

  const updatePrice = () => {
    setPhone({ ...phone, price: phone.price + 5000 });
  };

  return (
    <div>
      <h2>Phone Details</h2>
      <p>Brand: {phone.brand}</p>
      <p>Model: {phone.model}</p>
      <p>Price: ₹{phone.price}</p>
      <button onClick={updatePrice}>Update Price</button>
    </div>
  );
};

export default Phone;
