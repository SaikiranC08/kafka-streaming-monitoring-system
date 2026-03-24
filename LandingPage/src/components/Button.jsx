import React, { useState } from 'react';

function Button({ text, onClick }) {
  const [isClicked, setIsClicked] = useState(false);

  const handleClick = (e) => {
    setIsClicked(true);
    if (onClick) onClick(e);

    // reset click animation after short delay
    setTimeout(() => setIsClicked(false), 200);
  };

  return (
    <button
      onClick={handleClick}
      style={{
        margin: '10px',
        padding: '12px 28px',
        fontSize: '16px',
        borderRadius: '10px',
        border: 'none',
        backgroundColor: isClicked ? '#0b5ed7' : '#007bff',
        color: 'white',
        boxShadow: isClicked
          ? 'inset 0 2px 5px rgba(0,0,0,0.3)'
          : '0 4px 10px rgba(0,0,0,0.2)',
        cursor: 'pointer',
        transform: isClicked ? 'scale(0.95)' : 'scale(1)',
        transition: 'all 0.15s ease',
      }}
      onMouseEnter={(e) => (e.target.style.backgroundColor = '#0056b3')}
      onMouseLeave={(e) =>
        (e.target.style.backgroundColor = isClicked ? '#0b5ed7' : '#007bff')
      }
    >
      {text}
    </button>
  );
}

export default Button;
