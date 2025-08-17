import React, { Component } from "react";

class MenuItem extends Component {
  render() {
    const { name, price, category, available } = this.props;
    return (
      <div style={{ border: "1px solid black", padding: "10px", margin: "10px" }}>
        <h3>{name}</h3>
        <p>Price: ₹{price}</p>
        <p>Category: {category}</p>
        <p>Available: {available ? "Yes" : "No"}</p>
      </div>
    );
  }
}

export default MenuItem;
