<template>
  <div class="card">
    <h2>{{ isEditing ? 'Editar Empleado' : 'Nuevo Empleado' }}</h2>

    <form @submit.prevent="save">
      <label>Nombre</label>
      <input v-model="name" type="text" required />

      <label>Cargo</label>
      <input v-model="position" type="text" />

      <label>Ciudad</label>
      <input v-model="city" type="text" required />

      <button type="submit">{{ isEditing ? 'Actualizar' : 'Guardar' }}</button>
    </form>

    <p v-if="error">{{ error }}</p>
  </div>
</template>

<script>
import { createEmployee, updateEmployee } from '../services/employeeService'

export default {
  name: 'EmployeeForm',

  props: {
    employeeToEdit: {
      type: Object,
      default: null,
    },
  },

  emits: ['saved'],

  data() {
    return {
      name: '',
      position: '',
      city: '',
      error: null,
    }
  },

  computed: {
    isEditing() {
      return this.employeeToEdit !== null
    },
  },

  mounted() {
    if (this.employeeToEdit) {
      this.name = this.employeeToEdit.name
      this.position = this.employeeToEdit.position
      this.city = this.employeeToEdit.city
    }
  },

  methods: {
    save() {
      const employeeData = {
        name: this.name,
        position: this.position,
        city: this.city,
      }

      const request = this.isEditing
        ? updateEmployee(this.employeeToEdit.id, employeeData)
        : createEmployee(employeeData)

      request
        .then(() => {
          this.$emit('saved')
        })
        .catch(() => {
          this.error = this.isEditing
            ? 'No se pudo actualizar el empleado.'
            : 'No se pudo crear el empleado. Revisa los datos.'
        })
    },
  },
}
</script>

<style scoped>
.card {
  background: white;
  padding: 20px;
  border-radius: 6px;
  margin-bottom: 15px;
}
input {
  display: block;
  width: 100%;
  padding: 8px;
  margin-bottom: 10px;
  box-sizing: border-box;
}
</style>
