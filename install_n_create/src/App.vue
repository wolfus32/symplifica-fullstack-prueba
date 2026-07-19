<template>
  <div class="app">
    <header>
      <h1>Symplifica - Dashboard de Empleados</h1>
    </header>

    <main>
      <div v-if="view === 'list'">
        <button @click="showNewForm">+ Nuevo Empleado</button>
        <EmployeeList @view-detail="showDetail" @edit="showEditForm" />
      </div>

      <div v-else-if="view === 'form'">
        <button @click="backToList">&larr; Volver</button>
        <EmployeeForm :employeeToEdit="editingEmployee" @saved="backToList" />
      </div>

      <div v-else-if="view === 'detail'">
        <button @click="backToList">&larr; Volver</button>
        <EmployeeDetail :employeeId="selectedEmployeeId" />
      </div>
    </main>
  </div>
</template>

<script>
import EmployeeList from './components/EmployeeList.vue'
import EmployeeForm from './components/EmployeeForm.vue'
import EmployeeDetail from './components/EmployeeDetail.vue'

export default {
  name: 'App',

  components: { EmployeeList, EmployeeForm, EmployeeDetail },

  data() {
    return {
      view: 'list',
      selectedEmployeeId: null,
      editingEmployee: null,
    }
  },

  methods: {
    showDetail(id) {
      this.selectedEmployeeId = id
      this.view = 'detail'
    },

    showNewForm() {
      this.editingEmployee = null
      this.view = 'form'
    },

    showEditForm(employee) {
      this.editingEmployee = employee
      this.view = 'form'
    },

    backToList() {
      this.view = 'list'
    },
  },
}
</script>

<style>
body {
  font-family: Arial, sans-serif;
  background-color: #f5f5f5;
  margin: 0;
}
.app {
  max-width: 900px;
  margin: 0 auto;
  padding: 20px;
}
header h1 {
  color: #2c3e50;
}
button {
  cursor: pointer;
  padding: 8px 14px;
  border: none;
  border-radius: 4px;
  background-color: #42b883;
  color: white;
  font-size: 14px;
  margin-bottom: 15px;
  margin-right: 6px;
}
button:hover {
  background-color: #369870;
}
</style>
