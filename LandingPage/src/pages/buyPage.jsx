import React from "react";
import { useNavigate } from "react-router-dom";
import Header from "../components/Header";
import Button from "../components/Button";
import "./BuyPage.css";
import { buyOrder } from "../api/apiService";
import headphonesImg from "../assets/headphones.jpg";
import powerbankImg from "../assets/powerbank.jpg";
import speaker from "../assets/speaker.jpg";

const products = [
  {
    id: "p1",
    name: "Wireless Headphones",
    image: headphonesImg,
    price: "₹4,999",
    desc: "Comfortable, long-battery headphones."
  },
  {
    id: "p2",
    name: "Portable Charger",
    image: powerbankImg,
    price: "₹1,299",
    desc: "Lightweight powerbank for travel."
  },
  {
    id: "p3",
    name: "Bluetooth Speaker",
    image: speaker,
    price: "₹2,499",
    desc: "Compact speaker with clear sound."
  }
];

export default function BuyPage() {
  const navigate = useNavigate();

  const handleBuy = async (productId) => {
    // Keep backend call identical to your app
    try {
      const data = await buyOrder(productId); // pass id if API accepts it
      const sessionId = data?.sessionId ?? null;
      navigate("/confirm", { state: { sessionId, productId } });
    } catch (err) {
      console.error("buyOrder failed", err);
      alert("Unable to start purchase. Try again.");
    }
  };

  return (
    <>
      <Header />

      {/* push content down so header doesn't overlap */}
      <main className="page-container">
        <h1 className="title">Exclusive Gadgets Collection</h1>

        <div className="products-grid" role="list">
          {products.map((p) => (
            <article key={p.id} className="product-card" role="listitem">
              <img
                src={`${p.image}?auto=format&fit=crop&w=800&q=60`}
                alt={p.name}
                className="product-image"
              />
              <div className="product-info">
                <h2>{p.name}</h2>
                <p>{p.desc}</p>
                <h3>{p.price}</h3>

                <div className="card-actions">
                  <Button text="Buy Now" onClick={() => handleBuy(p.id)} />
                </div>
              </div>
            </article>
          ))}
        </div>
      </main>
    </>
  );
}
