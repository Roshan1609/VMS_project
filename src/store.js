import { configureStore } from "@reduxjs/toolkit";
import { PolicyReducer } from "./store/action/reducer/PolicyReducer";

export const store= configureStore({
    reducer:{
        policy:PolicyReducer   
    }
    
})
