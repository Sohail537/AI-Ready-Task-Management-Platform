"use client";

import { useState, useEffect } from "react";
import { getJson } from "@/lib/api";

interface Post {
    id: number;
    title: string;
    body: string;
}

export default function TaskLoader() {
    const [posts, setPosts] = useState<Post[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const controller = new AbortController();

        async function fetchData() {
            setLoading(true);
            setError("");

            try {
                const data = await getJson<Post[]>("/posts", controller.signal);
                setPosts(data);
            } catch (error) {
                if (error instanceof Error && error.name === "AbortError") {
                    console.log("Request was cancelled");
                    return;
                }

                setError(error instanceof Error ? error.message : "Something went wrong");
            } finally {
                if (!controller.signal.aborted) {
                    setLoading(false);
                }
            }
        }

        fetchData();

        return () => {
            controller.abort();
        };
    }, []);

    return (
        <div>
            <h2>Task Loader</h2>

            {loading && <p>Loading posts...</p>}

            {!loading && error && <p>{error}</p>}

            {!loading && !error && (
                <>
                    <p>Total Posts: {posts.length}</p>

                    <ul>
                        {posts.map((post) => (
                            <li key={post.id}>{post.title}</li>
                        ))}
                    </ul>
                </>
            )}
        </div>
    );
}