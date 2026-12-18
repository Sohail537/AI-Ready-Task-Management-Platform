"use client";

import { useState } from "react";

type BackendStatus = "CHECKING" | "ONLINE" | "OFFLINE";

export default function BackendStatus() {

    const [status, setStatus] = useState<BackendStatus>("CHECKING");

    async function checkBackendStatus() {
        try {
            const response = await fetch("http://localhost:8080/api/health");

            if (!response.ok) {
                console.log("Backend Offline");
                setStatus("OFFLINE");
            } else {
                console.log("Backend Online");
                setStatus("ONLINE");
            }

            const data = await response.json();
            console.log(data);
        } catch (error) {
            console.error("Error checking backend status:", error);
            setStatus("OFFLINE");
        }

    }

    return (
        <div>
            <h2>Backend Status</h2>

            <p>{status}</p>

            <button onClick={() => {checkBackendStatus()}}>
                Retry
            </button>
        </div>
    );
}
