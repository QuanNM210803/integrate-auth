import React from "react";

export default function HomePage() {
  const token = localStorage.getItem("token");

  return (
    <div className="p-8">
      <h1 className="text-2xl font-bold">Trang Home</h1>
      <p>Token của bạn: {token}</p>
    </div>
  );
}
