# A Garagem de Vice City

Laboratório Prático 03 de **Programação Orientada a Objetos** 

Em Leonida, Lucia e Jason precisam organizar a garagem: quais veículos possuem, quanto gastaram, de que categorias são e quantos quilômetros rodaram em cada um. O projeto modela essa garagem em Java usando o framework de coleções (`List`, `Set` e `Map`).

## Conceitos praticados

| Etapa | Conceito | O que foi feito |
|-------|----------|-----------------|
| 1 | `List` / `ArrayList` | `adicionar`, `listar`, `totalGasto`, `buscar` (ignora maiúsculas/minúsculas) e `remover` |
| 2 | `equals`, `hashCode` e `Set` | Dois veículos são iguais quando têm o mesmo modelo; `adicionar` rejeita repetidos; `categorias()` devolve um `TreeSet` ordenado |
| 3 | `Comparable` / `Collections.sort` | `Veiculo` compara pelo preço; `ordenadosPorPreco()` ordena uma **cópia**, sem alterar a lista original |
| 4 | `Map` / `TreeMap` | `registrarViagem` acumula quilômetros por modelo; `relatorioKm()` imprime em ordem alfabética |

## Estrutura

```
Garagem/
├── Veiculo.java       # modelo, categoria, preço; equals/hashCode/compareTo
├── Garagem.java       # dono, lista de veículos e mapa de quilometragem
├── TesteEtapa1.java   # List
├── TesteEtapa2.java   # equals, hashCode e Set
├── TesteEtapa3.java   # Comparable
└── TesteEtapa4.java   # Map
```

## Como compilar e executar

Requer JDK 8 ou superior. A partir da pasta que contém `Garagem/`:

```bash
javac Garagem/*.java
java Garagem.TesteEtapa1
java Garagem.TesteEtapa2
java Garagem.TesteEtapa3
java Garagem.TesteEtapa4
```

## Decisões de projeto

- **Igualdade por modelo:** `equals` e `hashCode` usam apenas o `modelo`, o mesmo critério de `buscar` e `remover`.
- **Ordenação por preço:** `compareTo` usa `Double.compare` e `ordenadosPorPreco()` trabalha em uma cópia da lista.
- **`TreeSet` e `TreeMap`:** mantêm categorias e modelos sempre em ordem alfabética.


