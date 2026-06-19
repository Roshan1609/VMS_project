import { configureStore } from "@reduxjs/toolkit";
import { UserReducer } from "./store/reducer/Reducer";

export const store=configureStore({
    reducer:{
        user:UserReducer
    }
})