import api from './api'

export function getBenefitsByEmployee(employeeId) {
  return api.get(`/employees/${employeeId}/benefits`)
}

export function createBenefit(employeeId, benefitData) {
  return api.post(`/employees/${employeeId}/benefits`, benefitData)
}

export function updateBenefit(id, benefitData) {
  return api.put(`/benefits/${id}`, benefitData)
}

export function deleteBenefit(id) {
  return api.delete(`/benefits/${id}`)
}
