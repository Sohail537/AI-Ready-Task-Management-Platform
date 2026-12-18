type TaskStatus = "PENDING" | "IN_PROGRESS" | "COMPLETED";

interface StatusLabelProps {
  status: TaskStatus;
}

export default function StatusLabel({
  status,
}: StatusLabelProps) {
  return <span>{status.replace("_", " ")}</span>;
}
