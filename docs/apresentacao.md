# Roteiro da Apresentação Final

## 1. Modelo inicial (v1) × modelo final (v3)

| Aspecto | v1 (inicial) | v3 (implementado) | Motivo |
|---|---|---|---|
| Usuários | `Cliente` e `Agente` como subclasses de `Usuario` | `Usuario` (login) com `Cliente` ou `Agente` associado | Separa credenciais dos dados de cada perfil |
| Agentes | `Empresa` e `Banco` | `Agente` abstrato com `Empresa` e `Banco` (na v2 eram só valores de enum) | Contrato e crédito precisam referenciar o agente |
| Contrato | `Pedido` → `Contrato` → `ContratoCredito` | `Contrato` ligado ao `Pedido`; `ContratoCredito` opcional no `Pedido` | O crédito é pedido junto com o aluguel, antes de existir contrato |
| Propriedade do automóvel | associações com cliente, empresa e banco | enum `TipoProprietario`, definido na execução do contrato | O enunciado liga a propriedade ao tipo de contrato |
| Pedido | só `status` | datas, diária, parecer financeiro, ciclo de vida completo | Necessário para a análise e para o cliente acompanhar |
| Pacotes | controller/model/repository/view | + service, dto, config, exception | Regras de negócio fora do controller |
| Autenticação | usuário e senha | login devolve um JWT, enviado nas demais requisições | A senha trafega só no login |

## 2. Demonstração (≈ 5 min)
1. Subir com `APP_SEED=true` (usuários `empresa`, `banco`, `cliente`, senha `123456`).
2. Tentar acessar sem login → 401.
3. Cliente: criar pedido com crédito do banco → status **EM ANÁLISE**.
4. Cliente: modificar e cancelar um pedido.
5. Agente: aprovar com parecer → executar contrato escolhendo a propriedade → cliente vê **CONTRATADO** e o contrato em **Contratos**.
6. CRUD do cliente (Meu cadastro) e limite de 3 rendimentos.
7. Agente: gerir automóveis.

## 3. Alinhamento modelo × código
- Cada classe do diagrama v3 corresponde a uma classe em `backend/.../model`.
- Cada pacote do diagrama corresponde a um pacote Java / pasta do front-end.
- Testes automatizados cobrem o ciclo de vida do pedido e as regras de negócio.
