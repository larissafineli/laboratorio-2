import { useEffect, useState } from 'react'
import { api } from '../api'
import { isoParaBr } from '../components/CampoData.jsx'

export default function Contratos({ usuario }) {
  const agente = usuario.papel !== 'CLIENTE'
  const [contratos, setContratos] = useState(null)
  const [erro, setErro] = useState('')

  useEffect(() => {
    api.contratos().then(setContratos).catch((e) => setErro(e.message))
  }, [])

  if (erro) return <p className="erro">{erro}</p>
  if (!contratos) return null

  return (
    <>
      <h2>{agente ? 'Contratos de aluguel' : 'Meus contratos'}</h2>
      {contratos.length === 0 && <p className="mut">Nenhum contrato.</p>}
      {contratos.map((c) => {
        const p = c.pedido
        return (
          <div className="card" key={c.id}>
            <div className="linha">
              <strong>Contrato #{c.id} — {p.automovel.marca} {p.automovel.modelo} ({p.automovel.placa})</strong>
              <span className="badge">{c.tipoPropriedade}</span>
            </div>
            <p className="mut">
              {agente && <>Cliente: {p.cliente.nome} · </>}
              Pedido #{p.id} · {isoParaBr(p.dataInicio)} a {isoParaBr(p.dataFim)} · total R$ {c.valorTotal}
            </p>
            <p className="mut">
              Automóvel registrado em nome de: {c.tipoPropriedade.toLowerCase()}
              {c.dataAssinatura && <> · assinado em {isoParaBr(c.dataAssinatura)}</>}
              {c.agente && <> por {c.agente.nome}</>}
            </p>
            {p.contratoCredito && (
              <p className="mut">Crédito: {p.contratoCredito.banco.nome} · R$ {p.contratoCredito.valor} · {p.contratoCredito.taxaJurosMensal}% a.m.</p>
            )}
          </div>
        )
      })}
    </>
  )
}
