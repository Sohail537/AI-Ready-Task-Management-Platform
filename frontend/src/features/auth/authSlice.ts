import { RootState } from "@/lib/store";
import { createSlice, PayloadAction } from "@reduxjs/toolkit";

interface AuthUser {
    userId: number;
    email: string;
}

interface AuthState {
    token: string | null;
    user: AuthUser | null;
}

const initialState: AuthState = {
    token: null,
    user: null,
}

const authSlice = createSlice({
    name: "auth",
    initialState,
    reducers: {
        setCredentials: (
            state,
            action: PayloadAction<{
                token: string;
                user: AuthUser;
            }>
        ) => {
            state.token = action.payload.token;
            state.user = action.payload.user;
        },

        logout: (state) => {
            state.token = null;
            state.user = null;
        }
    }
});

export const { setCredentials, logout } = authSlice.actions;
export default authSlice.reducer;

export const selectCurrentUser = (state: RootState) =>
    state.auth.user;

export const selectAuthToken = (state: RootState) =>
    state.auth.token;

export const selectIsAuthenticated = (state: RootState) =>
    Boolean(state.auth.token);