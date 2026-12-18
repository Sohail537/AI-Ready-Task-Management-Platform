import Link from "next/link";

export default function HomePage() {
  return (
    <main>
      <h1>Task Management Platform</h1>

      <p>
        Organize your work, manage tasks,
        and track your progress.
      </p>

      <nav>
        <Link href="/login">Login</Link>
        {" | "}
        <Link href="/dashboard">Dashboard</Link>
      </nav>
    </main>
  );
}