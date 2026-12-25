import { getJson } from "@/lib/api";

import type {
    LoginRequest,
    LoginResponse,
} from "@/types/auth";

export async function loginUser( credentials: LoginRequest ): Promise<LoginResponse> {
    const API_BASE_URL = process.env.NEXT_PUBLIC_API_BASE_URL;

    if (!API_BASE_URL) {
        throw new Error("API URL is not configured");
    }

    const response = await fetch(
        `${API_BASE_URL}/api/auth/login`,
        {
            method: "POST",

            headers: {
                "Content-Type": "application/json",
            },

            body: JSON.stringify(credentials),
        }
    );

    if (!response.ok) {
        throw new Error(
            response.status === 401
                ? "Invalid email or password"
                : `Login failed: ${response.status}`
        );
    }

    return response.json() as Promise<LoginResponse>;
}
