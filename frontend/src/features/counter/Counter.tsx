"use client";

import { selectCurrentUser } from "../auth/authSlice";
import {
    increment,
    decrement,
    incrementByAmount,
    reset,
} from "./counterSlice";
import { useAppDispatch, useAppSelector } from "@/lib/hooks";

export default function Counter() {
    const count = useAppSelector(
        (state) => state.counter.value
    );
    const user = useAppSelector(selectCurrentUser);
    const dispatch = useAppDispatch();

    return (
        <div>
            <h2>Redux Counter</h2>
            <p>Welcome, {user?.email}</p><br />

            <p>Count: {count}</p>

            <button onClick={() => dispatch(increment())}>
                Increment
            </button>

            <button onClick={() => dispatch(incrementByAmount(5))}>
                Increment by 5
            </button>

            <button onClick={() => dispatch(decrement())}>
                Decrement
            </button>

            <button onClick={() => dispatch(reset())}>
                Reset
            </button>
        </div>
    );
}
