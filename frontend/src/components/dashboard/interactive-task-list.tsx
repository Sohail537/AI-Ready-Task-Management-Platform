"use client";

import { useState } from "react";

interface Task {
  id: number;
  title: string;
  completed: boolean;
}

const initialTasks: Task[] = [
  {
    id: 1,
    title: "Learn React components",
    completed: false,
  },
  {
    id: 2,
    title: "Understand TypeScript",
    completed: false,
  },
  {
    id: 3,
    title: "Practice React state",
    completed: false,
  },
];

export default function InteractiveTaskList() {
  const [tasks, setTasks] = useState<Task[]>(initialTasks);

  function toggleTask(taskId: number) {
    setTasks((currentTasks) =>
      currentTasks.map((task) =>
        task.id === taskId
          ? { ...task, completed: !task.completed }
          : task
      )
    );
  }

  function resetTasks() {
    setTasks(initialTasks);
  }

  const completedCount = tasks.filter(
    (task) => task.completed
  ).length;

  return (
    <section>
      <h2>My Tasks</h2>

      <p>
        Completed: {completedCount} / {tasks.length}
      </p>

      <ul>
        {tasks.map((task) => (
          <li key={task.id}>
            <span>
              {task.title} —{" "}
              {task.completed ? "Completed" : "Pending"} {" "}
            </span>

            <button onClick={() => toggleTask(task.id)}>
              {task.completed ? "Undo" : "Complete"}
            </button>
          </li>
        ))}
      </ul>

      <button onClick={resetTasks}>Reset Tasks</button>
    </section>
  );
}