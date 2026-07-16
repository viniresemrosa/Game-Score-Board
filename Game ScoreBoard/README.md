# Game Score Board

CLI em Java que processa partidas de jogadores, calcula médias de pontuação e monta um ranking — usando Streams e Collections.

Projeto feito como parte da Fase 1 do meu roadmap de Backend AI Engineering em Java, praticando POO, Collections (`Map`, `List`, `Set`) e Streams desde o zero.

## O que o projeto faz

- Armazena jogadores e suas pontuações em um `Map<String, List<Integer>>`
- Calcula a média de pontuação de cada jogador com Streams (`.average()`)
- Monta um ranking ordenado da maior pra menor média usando `Comparator`
- Imprime o resultado formatado no console

## Exemplo de saída

```
1º - Banana - média: 16.7
2º - Ana - média: 15.0
3º - Bacana - média: 13.3
```

## Conceitos praticados

- Programação Orientada a Objetos (encapsulamento, construtores)
- Collections: `Map`, `List`, `Set`, `ArrayList`, `HashMap`
- Streams: `.stream()`, `.mapToDouble()`, `.average()`
- `Comparator` para ordenação por critério calculado

## Como rodar

```bash
javac src/*.java -d out
java -cp out Main
```

## Status

✅ Concluído — Fase 1 do roadmap
