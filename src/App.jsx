import { Link, Route, Routes } from "react-router-dom"
import AddUser from "./components/AddUser"
import UserList from "./components/Userlist"
import Navbar from "./components/Navbar"
import Redux from "./components/Redux"
const App = () => {
  return (
    <div>
      <Navbar/>
      <Routes>
        <Route path="/add-user" element={<AddUser />}></Route>
        <Route path="/users" element={<UserList />}></Route>
        <Route path="/redux" element={<Redux/>}></Route>
      </Routes>
    </div>
  )

}
export default App