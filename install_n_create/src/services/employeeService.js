import api from './api'

export function getEmployees() {
  return api.get('/employees')
}

export function getEmployeeById(id) {
  return api.get(`/employees/${id}`)
}

export function createEmployee(employeeData) {
  return api.post('/employees', employeeData)
}

export function updateEmployee(id, employeeData) {
  return api.put(`/employees/${id}`, employeeData)
}

export function deleteEmployee(id) {
  return api.delete(`/employees/${id}`)
}

export function getEmployeeLocation(id) {
  return api.get(`/employees/${id}/location`)
}
