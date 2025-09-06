

import React, { useState } from "react";
import { Outlet, useLocation } from "react-router-dom";
import Navbar from "../nav/Navbar";

const Handler = () => {
  const location = useLocation();
  const isMainPage = location.pathname === "/";
  const [updateTrigger, setUpdateTrigger] = useState(false); // ✅ Track updates

  return (
    <div className={`min-h-screen ${isMainPage ? "overflow-hidden" : "overflow-x-auto"} w-full`}>
      {/* <Navbar /> */}
      <div className="content min-w-full">
        <Outlet context={{ updateTrigger, setUpdateTrigger }} /> {/* ✅ Pass state */}
      </div>
    </div>
  );
};

export default Handler;

