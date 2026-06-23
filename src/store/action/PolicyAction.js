import axios from "axios"

const userconfig = {
    headers: {
        'Authorization': "Bearer " + localStorage.getItem('token')
    }
}

const getAllApi = "http://localhost:8080/api/proposal/all/policy"
export const getAll = (page=0,size=5) => {
    return async (dispatch) => {
        const response = await axios.get(`${getAllApi}?page=${page}&size=${size}`, userconfig)
        let action = {
            type: 'GET_ALL',
            payload: response.data
        }
        dispatch(action)
    }
}

