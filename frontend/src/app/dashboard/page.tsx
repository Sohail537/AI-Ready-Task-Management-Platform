import { selectCurrentUser } from "@/features/auth/authSlice";
import Counter from "@/features/counter/Counter";
import { useAppSelector } from "@/lib/hooks";

export default function Home() {

    return (
        <main>
            <Counter />
        </main>
    );
}