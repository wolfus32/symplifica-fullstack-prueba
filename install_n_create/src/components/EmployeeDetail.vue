<template>
  <div>
    <div v-if="employee" class="card">
      <h2>{{ employee.name }}</h2>
      <p><strong>Cargo:</strong> {{ employee.position }}</p>
      <p><strong>Ciudad:</strong> {{ employee.city }}</p>

      <div v-if="location">
        <p v-if="location.latitud">
          <strong>Coordenadas:</strong> Lat {{ location.latitud }}, Lon {{ location.longitud }}
        </p>
        <p v-else>{{ location.mensaje }}</p>
      </div>
    </div>

    <div class="card">
      <h3>Beneficios</h3>
      <table v-if="benefits.length > 0">
        <thead>
          <tr>
            <th>Beneficio</th>
            <th>Monto</th>
            <th colspan="2"></th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="benefit in benefits" :key="benefit.id">
            <td>{{ benefit.benefit_name }}</td>
            <td>{{ benefit.amount }}</td>
            <td><button @click="selectForEdit(benefit)">Editar</button></td>
            <td><button @click="remove(benefit.id)">Eliminar</button></td>
          </tr>
        </tbody>
      </table>
      <p v-else>Este empleado no tiene beneficios registrados.</p>

      <BenefitForm
        :employeeId="employeeId"
        :benefitToEdit="editingBenefit"
        @saved="onBenefitSaved"
        @cancel="editingBenefit = null"
      />
    </div>
  </div>
</template>

<script>
import { getEmployeeById, getEmployeeLocation } from '../services/employeeService'
import { getBenefitsByEmployee, deleteBenefit } from '../services/benefitService'
import BenefitForm from './BenefitForm.vue'

export default {
  name: 'EmployeeDetail',

  components: { BenefitForm },

  props: {
    employeeId: {
      type: Number,
      required: true,
    },
  },

  data() {
    return {
      employee: null,
      location: null,
      benefits: [],
      editingBenefit: null,
    }
  },

  mounted() {
    this.loadEmployee()
    this.loadLocation()
    this.loadBenefits()
  },

  methods: {
    loadEmployee() {
      getEmployeeById(this.employeeId).then((response) => {
        this.employee = response.data
      })
    },

    loadLocation() {
      getEmployeeLocation(this.employeeId).then((response) => {
        this.location = response.data
      })
    },

    loadBenefits() {
      getBenefitsByEmployee(this.employeeId).then((response) => {
        this.benefits = response.data
      })
    },

    selectForEdit(benefit) {
      this.editingBenefit = benefit
    },

    onBenefitSaved() {
      this.editingBenefit = null
      this.loadBenefits()
    },

    remove(id) {
      const confirmed = confirm('¿Seguro que deseas eliminar este beneficio?')
      if (!confirmed) return

      deleteBenefit(id).then(() => {
        this.loadBenefits()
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
table {
  width: 100%;
  border-collapse: collapse;
}
th,
td {
  padding: 10px;
  border-bottom: 1px solid #eee;
  text-align: left;
}
</style>
