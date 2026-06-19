import axios from "axios";

const getApi = "https://rickandmortyapi.com/api/character";

export const getAll = (page = 1) => {
  return async (dispatch) => {
    try {
      const response = await axios.get(`${getApi}?page=${page}`);

      dispatch({
        type: "GET_ALL",
        payload: {
          data: response.data.results,
          totalPages: response.data.info.pages,
          totalRecords: response.data.info.count,
        },
      });
    } catch (err) {
    }
  };
};