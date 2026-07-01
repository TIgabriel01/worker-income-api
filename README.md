# Worker Income API

Projeto desenvolvido em Java + Spring Boot

## Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- H2 Database

## Funcionalidade

Calcula o salário mensal de um funcionário considerando:

- salário base
- contratos por hora
- departamento
- nível do funcionário

## Endpoint

GET

/workers/{id}/income/{year}/{month}

Exemplo:

/workers/1/income/2020/2