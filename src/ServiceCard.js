import React from "react";

function ServiceCard({ serviceName, price, fabricsAvailable }) {
  return (
    <div className="col-md-3 mb-4">
      <div className="card shadow-sm">
        <div className="card-body">
          <h5 className="card-title">{serviceName}</h5>
          <p className="card-text">Price: ₹{price}</p>
          <h6>Fabrics Available:</h6>
          <ul>
            {fabricsAvailable.map((fabric, index) => (
              <li key={index}>{fabric}</li>
            ))}
          </ul>
        </div>
      </div>
    </div>
  );
}

export default ServiceCard;
