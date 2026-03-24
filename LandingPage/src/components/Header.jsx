import React from "react";
import "./Header.css";

export default function Header() {
  return (
    <header className="new-header">
      {/* Left Section */}
      <div className="header-left">
        <div className="logo-text">TechKart</div>
        <span className="tagline">Electronics • Deals • Gadgets</span>
      </div>

      {/* Center Search */}
      <div className="header-center">
        <input
          type="text"
          placeholder="Search for gadgets, accessories..."
          className="search-input"
        />
        <button className="search-button">🔍</button>
      </div>

      {/* Right Section */}
      <div className="header-right">
        <button className="cart-btn">🛒</button>
        <div className="user-avatar">SK</div>
      </div>
    </header>
  );
}
