const BASE = import.meta.env.VITE_API_URL || 'http://localhost:8080/api'

let token = null // JWT em memoria + sessionStorage
try { token = sessionStorage.getItem('token') } catch { /* ignora */ }

let expirou = () => {}
export const aoExpirar = (fn) => { expirou = fn }
export const temToken = () => !!token

export function setToken(novo) {
  token = novo || null
  try {
    if (token) sessionStorage.setItem('token', token)
    else sessionStorage.removeItem('token')
  } catch { /* ignora */ }
}

async function req(metodo, caminho, corpo) {
  // Login e cadastro sao publicos: nao enviam token (um token vencido faria o servidor recusar).
  const publico = caminho === '/auth/login' || caminho === '/auth/register'
  const headers = { 'Content-Type': 'application/json' }
  if (token && !publico) headers.Authorization = `Bearer ${token}`
  const res = await fetch(BASE + caminho, {
    method: metodo,
    headers,
    body: corpo ? JSON.stringify(corpo) : undefined,
  })
  if (res.status === 204) return null
  const dados = await res.json().catch(() => ({}))
  if (!res.ok) {
    if (res.status === 401) {
      if (publico) throw new Error('Usuário ou senha inválidos')
      expirou()
      throw new Error('Sessão expirada. Entre novamente.')
    }
    throw new Error(dados.erro || dados.message || `Erro ${res.status}`)
  }
  return dados
}

export const api = {
  registrar: (b) => req('POST', '/auth/register', b),
  login: (b) => req('POST', '/auth/login', b),
  eu: () => req('GET', '/auth/me'),
  bancos: () => req('GET', '/bancos'),
  automoveis: () => req('GET', '/automoveis'),
  criarAutomovel: (b) => req('POST', '/automoveis', b),
  atualizarAutomovel: (id, b) => req('PUT', `/automoveis/${id}`, b),
  removerAutomovel: (id) => req('DELETE', `/automoveis/${id}`),
  clientes: () => req('GET', '/clientes'),
  cliente: (id) => req('GET', `/clientes/${id}`),
  atualizarCliente: (id, b) => req('PUT', `/clientes/${id}`, b),
  removerCliente: (id) => req('DELETE', `/clientes/${id}`),
  pedidos: () => req('GET', '/pedidos'),
  criarPedido: (b) => req('POST', '/pedidos', b),
  modificarPedido: (id, b) => req('PUT', `/pedidos/${id}`, b),
  cancelarPedido: (id) => req('POST', `/pedidos/${id}/cancelar`),
  avaliarPedido: (id, b) => req('POST', `/pedidos/${id}/avaliar`, b),
  contratarPedido: (id, b) => req('POST', `/pedidos/${id}/contratar`, b),
  contratos: () => req('GET', '/contratos'),
}
