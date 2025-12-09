<template>
  <div class="container">
    <table class="table">
      <thead>
        <tr>
          <th scope="col">Id</th>
          <th scope="col">Nguoi Muon</th>
          <th scope="col">So Ngay Muon</th>
          <th scope="col">Da Tra</th>
          <th scope="col">Ten Sach</th>
          <th scope="col">Tac Gia</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="muonSach in listMuonSach" :key="muonSach.id">
          <td>{{ muonSach.id }}</td>
          <td>{{ muonSach.nguoi_muon }}</td>
          <td>{{ muonSach.so_ngay_muon }}</td>
          <td>{{ muonSach.da_tra == true ? "Da tra" : "Chua tra" }}</td>
          <td>{{ muonSach.ten_sach }}</td>
          <td>{{ muonSach.tac_gia }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>
<script setup>
import { getAllMuonSach, getAllSach } from '@/service/MuonSachService'
import { onMounted, ref } from 'vue'

const listMuonSach = ref([])
const listSach = ref([])
const handleGetAllData = async()=>{
  try {
    listMuonSach.value = await getAllMuonSach();
    listSach.value = await getAllSach();
  } catch (error) {
    console.log(error);
  }
}
onMounted(handleGetAllData)
</script>

<style scoped></style>
