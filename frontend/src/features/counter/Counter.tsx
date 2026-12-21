"use client";

import { useSelector, useDispatch } from "react-redux";
import type { RootState, AppDispatch } from "@/lib/store";

import {
    increment,
    decrement,
    incrementByAmount,
    reset,
} from "./counterSlice";

export default function Counter() {
    const count = useSelector(
        (state: RootState) => state.counter.value
    );
    const dispatch = useDispatch<AppDispatch>();

    return (
        <div>
            <h2>Redux Counter</h2>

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
