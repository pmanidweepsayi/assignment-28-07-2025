import React from "react";

const SweetsList = () => {
  const sweets = [
    { id: 1, name: "Gulab Jamun", price: 200 },
    { id: 2, name: "Rasgulla", price: 250 },
    { id: 3, name: "Jalebi", price: 150 },
  ];

  return (
    <div>
      <h2>Sweets List</h2>
      {sweets.map((sweet) => (
        <p key={sweet.id}>
          {sweet.name} - Price: {sweet.price} ₹
        </p>
      ))}
    </div>
  );
};

export default SweetsList;
