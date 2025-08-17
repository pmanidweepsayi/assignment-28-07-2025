import React, { Component } from "react";
import MenuItem from "./MenuItem";

class Restaurant extends Component {
  render() {
    return (
      <div>
        <h2>Restaurant Details</h2>
        <p><b>Name:</b> Food Paradise</p>
        <p><b>Location:</b> Hyderabad</p>
        <p><b>Open Hours:</b> 10:00 AM - 11:00 PM</p>

        <h3>Menu</h3>
        <MenuItem name="Idli" price={30} category="Breakfast" available={true} />
        <MenuItem name="Chicken Biryani" price={180} category="Lunch" available={true} />
        <MenuItem name="Paneer Butter Masala" price={150} category="Dinner" available={true} />
        <MenuItem name="Ice Cream" price={70} category="Dessert" available={false} />
      </div>
    );
  }
}

export default Restaurant;
