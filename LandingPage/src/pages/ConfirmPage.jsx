import React from "react";
import { useLocation, useNavigate } from "react-router-dom";
import Header from "../components/Header";
import Button from "../components/Button";
import { confirmOrder, cancelOrder } from "../api/apiService";
import "./BuyPage.css";

export default function ConfirmPage() {
  const location = useLocation();
  const navigate = useNavigate();
  const { sessionId, productId } = location.state || {};

  const handleConfirm = async () => {
    try {
      const resp = await confirmOrder(sessionId);
      alert(resp?.message ?? "Order confirmed");
      navigate("/");
    } catch (err) {
      console.error(err);
      alert("Confirm failed");
    }
  };

  const handleCancel = async () => {
    try {
      const resp = await cancelOrder(sessionId);
      alert(resp?.message ?? "Order cancelled");
      navigate("/");
    } catch (err) {
      console.error(err);
      alert("Cancel failed");
    }
  };

  return (
    <>
      <Header />
      <div className="confirm-wrapper">
        <div className="confirm-modal">
          <h2>Confirm your purchase</h2>
          <p>Product ID: <strong>{productId ?? "—"}</strong></p>
          <div className="confirm-actions">
            <Button text="Confirm" onClick={handleConfirm} />
            <Button text="Cancel" onClick={handleCancel} />
          </div>
        </div>
      </div>
    </>
  );
}
