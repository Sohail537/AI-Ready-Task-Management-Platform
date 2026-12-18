import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "Task Management Platform",
  description: "An enterprise-ready task management application",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  );
}
