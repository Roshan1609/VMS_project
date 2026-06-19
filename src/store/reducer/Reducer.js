const initialState={
    user:[],
    totalRecords:0,
    totalPages:0
}
export const UserReducer=(state=initialState,action)=>{
    if(action.type==='GET_ALL'){
        return{
            ...state,
            user:action.payload.data,
            totalRecords:action.payload.TotalRecords,
            totalPages:action.payload.TotalPages
        }
    }
    return state
}