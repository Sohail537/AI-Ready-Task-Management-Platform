"use client";

import { useEffect, useState } from "react";

type BackendStatus = "CHECKING" | "ONLINE" | "OFFLINE";

export default function BackendStatus() {

    const [status, setStatus] = useState<BackendStatus>("CHECKING");
    const [retryCount, setRetryCount] = useState(0);

    useEffect(() => {
        const controller = new AbortController();

        async function checkBackendStatus() {
            setStatus("CHECKING");

            try {
                const response = await fetch( "http://localhost:8080/api/health", {
                        signal: controller.signal
                    }
                );

                if (!response.ok) {
                    throw new Error("Backend request failed");
                }
                setStatus("ONLINE");
            } catch (error) {
                if (error instanceof Error && error.name === "AbortError") {
                    console.log("Request cancelled");
                    return;
                }

                console.error("Error checking backend status:", error);
                setStatus("OFFLINE");
            }
        }

        checkBackendStatus();

        return () => {
            controller.abort();
        };
    }, [retryCount]);

    return (
        <div>
            <h2>Backend Status</h2>

            <p>
                {status === "CHECKING" && "Checking backend..."}
                {status === "ONLINE" && "Backend Online"}
                {status === "OFFLINE" && "Backend Offline"}
            </p>

            <button
                onClick={() => setRetryCount(count => count + 1)}
                disabled={status === "CHECKING"}
            >
                Retry
            </button>
        </div>
    );
}