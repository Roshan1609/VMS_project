const initialState={
    policy:[],
    TotalPages:0,
    TotalRecords:0
}

export const PolicyReducer=(state=initialState,action)=>{
        if(action.type==='GET_ALL'){
            return{
                ...state,
                policy:action.payload.data,
                TotalPages:action.payload.totalPages,
                TotalRecords:action.payload.totalRecords
            }
        }
        return state
}