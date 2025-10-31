# Sistema de Cálculos do Dia a Dia

Aplicação simples em **Java** que realiza cálculos comuns, como IMC, salário líquido, conversão de moedas, juros e consumo de energia elétrica.  
O projeto foi desenvolvido com foco em **Programação Orientada a Objetos (POO)**, utilizando **abstração**, **herança**, **interfaces** e **polimorfismo**.

## Estrutura do Projeto

- **Classes Principais:**
  - `Calculo` (abstrata)
  - `CalculoIMC`
  - `CalculoSalario`
  - `ConversaoMoeda`
  - `CalculoJuros`
  - `CalculoEnergia`
  - `Main`

- **Interfaces:**
  - `Calculavel`
  - `Exibivel`
  - `Conversivel`
  - `Temporal`

## Pré-requisitos

- **Java 21+** instalado  

## Como compilar e executar

1. **Compile todos os arquivos Java para a pasta `bin/`:**  
   ```bash
   javac -d bin ./*.java
   ```

2. **Execute o programa:**  
   ```bash
   java -cp bin Main
   ```

## Conceitos aplicados

- **Abstração:** Classe base `Calculo` define a estrutura comum.  
- **Herança:** Classes como `CalculoIMC` e `CalculoSalario` estendem `Calculo`.  
- **Interfaces:** Tipos de comportamento (`Conversivel`, `Temporal`, etc.).  
- **Polimorfismo:** `Main` trata todas as classes como `Calculo`.

## Diagrama de Classes

![Diagrama UML](class_uml_diagram.png)

## Autor

Desenvolvido como exercício prático por Henrique Macedo.
