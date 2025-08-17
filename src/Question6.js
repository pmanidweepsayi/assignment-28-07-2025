import React from "react";
import CanteenItem from "./CanteenItem";

const CanteenMenu = () => {
  return (
    <div>
      <h2>Canteen Menu</h2>
      <p><strong>Canteen Name:</strong> Green Leaf Canteen</p>
      <p><strong>Location:</strong> Near College Campus</p>
      <p><strong>Open Hours:</strong> 8:00 AM - 8:00 PM</p>

      <h3>Items:</h3>
      <CanteenItem name="Idli" price={30} category="Breakfast" available="Yes" />
      <CanteenItem name="Veg Thali" price={80} category="Lunch" available="Yes" />
      <CanteenItem name="Samosa" price={20} category="Snack" available="No" />
    </div>
  );
};

export default CanteenMenu;
