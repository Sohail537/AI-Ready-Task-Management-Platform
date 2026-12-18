interface StatCardProps {
  title: string;
  value: number;
  description: string;
}

export default function StatCard({
  title,
  value,
  description,
}: StatCardProps) {
  return (
    <div>
      <h2>{title}</h2>

      <p>{value}</p>

      <small>{description}</small>
    </div>
  );
}
