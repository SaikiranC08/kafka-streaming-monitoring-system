const API_BASE_URL = "http://localhost:8080/api/events";

// ---------------- BUY ----------------
export async function buyOrder() {
  const res = await fetch(`${API_BASE_URL}/buy`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      // sessionId: null,
      type: "buy_clicked",
      product: "MacBook Pro M2",
      amount: 149999,
      timestamp: new Date().toISOString()
    })
  });

  return res.json(); // returns sessionId
}

// ---------------- CONFIRM ----------------
export async function confirmOrder(sessionId) {
  const res = await fetch(`${API_BASE_URL}/confirm`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      sessionId: sessionId,
      type: "confirmed",
      timestamp: new Date().toISOString()
    })
  });

  return res.json().catch(() => ({})); // backend returns empty body
}

// ---------------- CANCEL ----------------
export async function cancelOrder(sessionId) {
  const res = await fetch(`${API_BASE_URL}/cancel`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      sessionId: sessionId,
      type: "cancelled",
      timestamp: new Date().toISOString()
    })
  });

  return res.json().catch(() => ({})); // backend returns empty body
}
