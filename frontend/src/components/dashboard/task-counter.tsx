"use client";

import { useState } from "react";

export default function TaskCounter() {
  const [count, setCount] = useState<number>(0);

  function completeTask() {
    setCount(previousCount => previousCount + 1);
  }

  function resetTasks() {
    setCount(0);
  }

  return (
    <section>
      <h2>Completed Tasks</h2>

      <p>{count}</p>

      <button onClick={completeTask}>
        Complete Task
      </button>

      <button onClick={resetTasks}>
        Reset
      </button>
    </section>
  );
}
