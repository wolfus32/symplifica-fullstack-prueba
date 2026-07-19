<template>
  <div>
    <h2>Lista de Empleados</h2>

    <p v-if="loading">Cargando empleados...</p>
    <p v-if="error">{{ error }}</p>

    <table v-if="!loading && employees.length > 0">
      <thead>
        <tr>
          <th>Nombre</th>
          <th>Cargo</th>
          <th>Ciudad</th>
          <th colspan="3"></th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="employee in employees" :key="employee.id">
          <td>{{ employee.name }}</td>
          <td>{{ employee.position }}</td>
          <td>{{ employee.city }}</td>
          <td><button @click="viewDetail(employee.id)">Ver detalle</button></td>
          <td><button @click="edit(employee)">Editar</button></td>
          <td><button @click="remove(employee.id)">Eliminar</button></td>
        </tr>
      </tbody>
    </table>

    <p v-if="!loading && employees.length === 0">No hay empleados registrados todavia.</p>
  </div>
</template>

<script>
import { getEmployees, deleteEmployee } from '../services/employeeService'

export default {
  name: 'EmployeeList',

  emits: ['view-detail', 'edit'],

  data() {
    return {
      employees: [],
      loading: true,
      error: null,
    }
  },

  mounted() {
    this.loadEmployees()
  },

  methods: {
    loadEmployees() {
      this.loading = true
      getEmployees()
        .then((response) => {
          this.employees = response.data
        })
        .catch(() => {
          this.error = 'No se pudo conectar con el backend.'
        })
        .finally(() => {
          this.loading = false
        })
    },

    viewDetail(id) {
      this.$emit('view-detail', id)
    },

    edit(employee) {
      this.$emit('edit', employee)
    },

    remove(id) {
      const confirmed = confirm('¿Seguro que deseas eliminar este empleado?')
      if (!confirmed) return

      deleteEmployee(id)
        .then(() => {
          this.loadEmployees()
        })
        .catch(() => {
          this.error = 'No se pudo eliminar el empleado.'
        })
    },
  },
}
</script>

<style scoped>
table {
  width: 100%;
  border-collapse: collapse;
  background: white;
}
th,
td {
  padding: 10px;
  border-bottom: 1px solid #eee;
  text-align: left;
}
</style>
