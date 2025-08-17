import React from "react";
import ServiceCard from "./ServiceCard";
import "bootstrap/dist/css/bootstrap.min.css";

function TailorShop() {
  const services = [
    {
      serviceName: "Shirts",
      price: 500,
      fabricsAvailable: ["Cotton", "Linen", "Silk"],
    },
    {
      serviceName: "Pants",
      price: 700,
      fabricsAvailable: ["Denim", "Cotton", "Linen"],
    },
    {
      serviceName: "Lehenga",
      price: 3000,
      fabricsAvailable: ["Silk", "Georgette", "Velvet"],
    },
    {
      serviceName: "Blouse",
      price: 800,
      fabricsAvailable: ["Cotton", "Silk", "Designer Fabric"],
    },
  ];

  return (
    <div className="container mt-4">
      <h2 className="text-center mb-4">Tailoring Shop Services</h2>
      <div className="row">
        {services.map((service, index) => (
          <ServiceCard
            key={index}
            serviceName={service.serviceName}
            price={service.price}
            fabricsAvailable={service.fabricsAvailable}
          />
        ))}
      </div>
    </div>
  );
}

export default TailorShop;
