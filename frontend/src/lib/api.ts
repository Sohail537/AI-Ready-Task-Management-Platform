const API_BASE_URL = process.env.NEXT_PUBLIC_API_BASE_URL;

export async function getJson<T>(
    endpoint: string,
    signal?: AbortSignal
): Promise<T> {
    if (!API_BASE_URL) {
        throw new Error("API base URL is not configured");
    }

    const response = await fetch(`${API_BASE_URL}${endpoint}`, {
        method: "GET",
        headers: {
            "Content-Type": "application/json",
        },
        signal,
    });

    if (!response.ok) {
        throw new Error(`API request failed: ${response.status}`);
    }

    const data: T = await response.json();

    return data;
}
