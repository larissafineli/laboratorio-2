import { useCallback, useEffect, useState } from 'react'
import { Navigate, NavLink, Route, Routes, useLocation } from 'react-router'
import { api, aoExpirar, setToken, temToken } from './api'
import Auth from './pages/Auth.jsx'
import Pedidos from './pages/Pedidos.jsx'
import Contratos from './pages/Contratos.jsx'
import Perfil from './pages/Perfil.jsx'
import Agente from './pages/Agente.jsx'

export default function App() {
  const [usuario, setUsuario] = useState(null)
  const [carregando, setCarregando] = useState(temToken)
  const location = useLocation()

  const sair = useCallback(() => {
    setToken(null)
    setUsuario(null)
  }, [])

  useEffect(() => {
    aoExpirar(sair)
    if (temToken()) api.eu().then(setUsuario).catch(sair).finally(() => setCarregando(false))
  }, [sair])

  if (carregando) return null

  if (!usuario) {
    // Guarda a rota pedida para voltar a ela depois do login.
    const paraLogin = <Navigate to="/login" replace state={{ de: location.pathname }} />
    return (
      <Routes>
        <Route path="/login" element={<Auth modo="login" onLogin={setUsuario} />} />
        <Route path="/cadastro" element={<Auth modo="registro" onLogin={setUsuario} />} />
        <Route path="*" element={paraLogin} />
      </Routes>
    )
  }

  const agente = usuario.papel !== 'CLIENTE'
  const destino = location.state?.de || '/pedidos'
  return (
    <>
      <header>
        <strong>🚗 Aluguel de Carros</strong>
        <nav>
          <NavLink to="/pedidos">Pedidos</NavLink>
          <NavLink to="/contratos">Contratos</NavLink>
          {agente
            ? <NavLink to="/gestao">Clientes e automóveis</NavLink>
            : <NavLink to="/perfil">Meu cadastro</NavLink>}
          <button onClick={sair}>Sair ({usuario.login})</button>
        </nav>
      </header>
      <main>
        <Routes>
          <Route path="/pedidos" element={<Pedidos usuario={usuario} />} />
          <Route path="/contratos" element={<Contratos usuario={usuario} />} />
          {agente
            ? <Route path="/gestao" element={<Agente />} />
            : <Route path="/perfil" element={<Perfil usuario={usuario} onExcluido={sair} />} />}
          <Route path="/login" element={<Navigate to={destino} replace />} />
          <Route path="/cadastro" element={<Navigate to="/pedidos" replace />} />
          <Route path="*" element={<Navigate to="/pedidos" replace />} />
        </Routes>
      </main>
    </>
  )
}
