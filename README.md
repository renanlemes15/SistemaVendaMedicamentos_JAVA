# Sistema de Venda de Medicamentos

![Badge de Status](https://img.shields.io/badge/status-conclu%C3%ADdo-green)
![Badge de Disciplina](https://img.shields.io/badge/disciplina-%20Programação-blue)
![Badge de Tecnologia](https://img.shields.io/badge/tecnologia-Java-orange)

## Sobre o Projeto

Este projeto é uma aplicação de console desenvolvida em Java como parte da avaliação prática da disciplina de **Programação de Computadores**.

O objetivo principal do projeto é demonstrar a aplicação prática e correta de conceitos fundamentais de Programação Orientada a Objetos (POO), como Herança, Polimorfismo e Encapsulamento, em um cenário de negócio simulado.

## Descrição do Problema

O desafio consistiu em desenvolver um sistema para gerenciar a venda de medicamentos de marca e genéricos. O sistema deveria ser capaz de diferenciar os dois tipos de medicamento, aplicar descontos específicos para cada um (10% para marca, 20% para genéricos) e calcular o valor total de uma venda, exibindo os totais com e sem os descontos aplicados.

## Conceitos de POO Aplicados

A estrutura do projeto foi pensada para exercitar os pilares da Orientação a Objetos:

* **Herança:** Foi criada uma classe base `Medicamento` com atributos comuns (nome, valor). As classes `MedicamentoMarca` e `MedicamentoGenerico` herdam de `Medicamento`, especializando o comportamento e adicionando atributos específicos, como `marca`.

* **Polimorfismo:** O polimorfismo é um conceito central nesta aplicação. A classe `Farmacia` gerencia uma lista de objetos do tipo `Medicamento`, mas pode armazenar instâncias de suas subclasses (`MedicamentoMarca` e `MedicamentoGenerico`). Ao calcular o valor total, o método invoca o cálculo de preço de cada objeto, e o Java se encarrega de executar a implementação correta do método para aplicar o desconto apropriado (10% ou 20%), dependendo do tipo real do objeto.

* **Encapsulamento:** Todos os atributos das classes foram definidos como `private`, com acesso controlado por meio de métodos públicos (getters e setters), garantindo a integridade e a segurança dos dados dos objetos.

## Estrutura das Classes

-   **`Medicamento`**: Classe base (abstrata) que define as características comuns a todos os medicamentos.
-   **`MedicamentoMarca`**: Subclasse que representa medicamentos de marca, herdando de `Medicamento` e adicionando o atributo `marca`. Aplica um desconto de 10%.
-   **`MedicamentoGenerico`**: Subclasse que representa medicamentos genéricos, herdando de `Medicamento`. Aplica um desconto de 20%.
-   **`Farmacia`**: Classe responsável por gerenciar a "venda", mantendo uma lista de medicamentos e calculando os valores totais.

## Tecnologias Utilizadas

-   **Linguagem:** Java
-   **IDE:** Apache NetBeans

## Exemplo de Saída no Console
```text
----------------Resumo da compra----------------
- Paracetamol - R$: R$ 10,00 -> R$ R$ 8,00
- Ibuprofeno - R$: R$ 15,00 -> R$ R$ 12,00
- Dipirona - R$: R$ 8,00 -> R$ R$ 6,40
- Aspirina (Bayer) - R$: R$ 20,00 -> R$ R$ 18,00
- Allegra (Sanofi) - R$: R$ 35,00 -> R$ R$ 31,50
------------------------------------------------
- Total sem desconto: R$ 88.00
- Total com desconto: R$ 75.90

```
