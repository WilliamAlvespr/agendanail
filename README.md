# Agenda de serviços de unha

Este projeto é uma API feita com Java e Spring Boot para criar e cancelar agendamentos.

## Padrão de projeto: Strategy

O padrão Strategy permite escolher entre diferentes regras para realizar uma operação.

A interface EstrategiaCancelamento define a regra para  cancelamento. CancelamentoCliente e CancelamentoAdm implementam regras diferentes. nos serviços AgendamentoService, o requisito "soliciante" determina qual a estratégia usar, depois "Agenda" agenda chama "podeCancelar" que é o metodo usado para cancelamento