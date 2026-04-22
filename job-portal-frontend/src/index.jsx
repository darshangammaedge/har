import React from "react";
import ReactDOM from "react-dom/client";
import App from "./App";

// Root element (public/index.html me div id="root" hona chahiye)
const root = ReactDOM.createRoot(document.getElementById("root"));

root.render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
);