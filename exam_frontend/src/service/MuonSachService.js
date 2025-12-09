import axios from "axios";
const api = axios.create({
  baseURL:"http://localhost:8080/muon-sach",
  headers:{
    "Content-Type":"application/json"
  }
})
export const getAllMuonSach = async()=>{
  const {data:resp} = await api.get("/hien-thi")
  return resp;
}
export const getAllSach = async()=>{
  const {data:resp} = await api.get("/sach")
  return resp;
}