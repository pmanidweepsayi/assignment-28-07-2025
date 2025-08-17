import React from "react";
import GroceryList from "./Question1";
import Car from "./Question2";
import Phone from "./Question3";
import SweetsList from "./Question4";
import Electronics from "./Question5";
import CanteenMenu from "./Question6";
import JuiceList from "./Question7";
import Restaurant from "./Question8";
import TempleList from "./Question9";
import TailorShop from "./Question10";


function App() {
  const groceries = ["Rice", "Wheat", "Sugar", "Milk", "Oil"];

  return (
    <div>
      <h1>My React Lab</h1>

      {/* Question 1: Grocery List */}
      <section>
        <h2>Question 1: Grocery List</h2>
        <GroceryList items={groceries} />
      </section>

      <hr />

      {/* Question 2: Car Details */}
      <section>
        <h2>Question 2: Car Details</h2>
        <Car brand="Toyota" model="Fortuner" color="Black" year="2022" />
      </section>

      <hr />

      {/* Question 3 */}
      <section>
        <h2>Question 3: Phone with useState</h2>
        <Phone />
      </section>

      <hr />

{/* Question 4 */}
<section>
  <h2>Question 4: Sweets List</h2>
  <SweetsList />
</section>

<hr />

{/* Question 5 */}
<section>
  <h2>Question 5: Electronics with multiple useState</h2>
  <Electronics />
</section>

<hr />

{/* Question 6 */}
<section>
  <h2>Question 6: Canteen Menu</h2>
  <CanteenMenu />
</section>

<hr />

      {/* Question 7 */}
      <section>
        <h2>Question 7: Juice List</h2>
        <JuiceList />
      </section>

      <hr />

      {/* Question 8 */}
      <section>
        <h2>Question 8: Restaurant Menu (Class Components)</h2>
        <Restaurant />
      </section>

      <hr />

      {/* Question 9 */}
      <section>
        <h2>Question 9: Temple List</h2>
        <TempleList />
      </section>


      <hr />

{/* Question 10 */}
<section>
<TailorShop />
</section>









    </div>
  );
}

export default App;
