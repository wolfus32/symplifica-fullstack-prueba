<template>
  <div>
    <h4>{{ isEditing ? 'Editar Beneficio' : 'Agregar Beneficio' }}</h4>
    <form @submit.prevent="save">
      <label>Nombre del beneficio</label>
      <input v-model="benefitName" type="text" required />

      <label>Monto</label>
      <input v-model.number="amount" type="number" step="any" required />

      <button type="submit">{{ isEditing ? 'Actualizar' : 'Agregar' }}</button>
      <button v-if="isEditing" type="button" @click="cancel">Cancelar</button>
    </form>
    <p v-if="error">{{ error }}</p>
  </div>
</template>

<script>
import { createBenefit, updateBenefit } from '../services/benefitService'

export default {
  name: 'BenefitForm',

  props: {
    employeeId: {
      type: Number,
      required: true,
    },
    benefitToEdit: {
      type: Object,
      default: null,
    },
  },

  emits: ['saved', 'cancel'],

  data() {
    return {
      benefitName: '',
      amount: null,
      error: null,
    }
  },

  computed: {
    isEditing() {
      return this.benefitToEdit !== null
    },
  },

  watch: {
    benefitToEdit(newValue) {
      this.fillForm(newValue)
    },
  },

  mounted() {
    this.fillForm(this.benefitToEdit)
  },

  methods: {
    fillForm(benefit) {
      if (benefit) {
        this.benefitName = benefit.benefit_name
        this.amount = benefit.amount
      } else {
        this.benefitName = ''
        this.amount = null
      }
    },

    save() {
      const benefitData = {
        benefit_name: this.benefitName,
        amount: this.amount,
      }

      const request = this.isEditing
        ? updateBenefit(this.benefitToEdit.id, benefitData)
        : createBenefit(this.employeeId, benefitData)

      request
        .then(() => {
          this.fillForm(null)
          this.$emit('saved')
        })
        .catch(() => {
          this.error = this.isEditing
            ? 'No se pudo actualizar el beneficio.'
            : 'No se pudo agregar el beneficio.'
        })
    },

    cancel() {
      this.$emit('cancel')
    },
  },
}
</script>

<style scoped>
input {
  display: block;
  width: 100%;
  padding: 8px;
  margin-bottom: 10px;
  box-sizing: border-box;
}
</style>
