# Estudos ADS

Exercícios de programação feitos durante o curso de Análise e Desenvolvimento de Sistemas (UNIPAR), em Kotlin e Java. Cada pasta é um exercício independente.

| Exercício | Linguagem | O que pratica |
| --- | --- | --- |
| [Fibonacci](kotlin/fibonacci) | Kotlin | Recursão e validação da entrada com regex |
| [CRUD de convidados](kotlin/crud-festa) | Kotlin | CRUD em memória no console: cadastro, listagem, edição, exclusão e busca dos convidados de uma festa, com validação das entradas |
| [Pokémon da 1ª geração](kotlin/pokemon-151) | Kotlin | Coleções (`Map` e `List`): os tipos dos 151 Pokémon e os tipos contra os quais cada um tem vantagem |
| [Aplicativos Swing](java/swing-apps) | Java | Interfaces gráficas com Swing: calculadora, calculadora de IMC, agenda diária, cadastro de contatos e lançamento de notas com cálculo de média |

## Como rodar

**Kotlin (console):** abra a pasta do exercício no IntelliJ IDEA e execute o `main`, ou compile com o `kotlinc`:

```bash
cd kotlin/crud-festa
kotlinc src/*.kt -include-runtime -d app.jar
java -jar app.jar
```

**Java Swing:** as telas foram desenhadas no GUI Designer do IntelliJ IDEA (arquivos `.form`), então o jeito mais simples é abrir a pasta `java/swing-apps` no IntelliJ e executar o `main` da tela desejada. Cada tela tem o seu.

## Origem

Esses exercícios ficavam em repositórios separados e foram reunidos aqui com o histórico de commits preservado.
