# Sistema de Monitoramento de Fake News e Qualidade da Informação

Disciplina: DIM0501 - Boas Práticas de Programação  
Semestre: 2026.1

## Descrição

Sistema de linha de comando para cadastro e análise de notícias. Permite inserir textos
de notícias e classificá-los automaticamente como **confiável**, **duvidosa** ou **falsa**
com base em critérios heurísticos simples.

## Funcionalidades

- Cadastrar notícia com classificação **manual**
- Cadastrar notícia com classificação **automática** (análise do texto)
- Listar todas as notícias cadastradas

## Critérios de Análise Automática

Cada critério abaixo adiciona 1 ponto de suspeita ao texto:

| Critério | Descrição |
|---|---|
| Ausência de fonte | Texto não contém a palavra "FONTE" |
| Linguagem sensacionalista | Texto contém "!!!" |
| Linguagem alarmista | Texto contém "URGENTE" |
| Texto muito curto | Texto com menos de 10 caracteres |

**Resultado:** 0 pontos → confiavel · 1 ponto → duvidosa · 2+ pontos → falsa

## Estrutura do Projeto

```
projeto/
├── Noticia.java        # Modelo de dados (texto + classificação)
├── NoticiaService.java # Lógica de negócio e análise de confiabilidade
├── MenuInterface.java  # Interface de linha de comando
└── Main.java           # Ponto de entrada da aplicação
```

## Como Compilar e Executar

**Compilar:**
```bash
javac *.java
```

**Executar:**
```bash
java Main
```

## Requisitos

- Java 8 ou superior
