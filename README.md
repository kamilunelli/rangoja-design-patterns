# RangoJá

Núcleo de uma plataforma de pedidos e delivery para restaurantes do Alto Vale do
Itajaí. Projeto da disciplina **55PPR — Padrões de Projeto** (UDESC CEAVI),
Prof. Ivens Diego Müller.

Aplicação de **console**, em **Java 17 puro** (sem frameworks nem bibliotecas
externas). Os dados ficam em memória; a demonstração é feita rodando o `main`.

## Integrantes

- Samuel de Souza Marcelino
- Kamille Lunelli

## Como compilar e executar

No IntelliJ: abra a pasta do projeto, localize `src/rangoja/Main.java` e rode o
`main` (botão ▶ na margem).

Pela linha de comando (a partir da raiz do projeto):

```bash
javac -d out src/rangoja/Main.java src/rangoja/dominio/*.java
java -cp out rangoja.Main
```

## Funcionalidades (Entrega 1)

| RF | Descrição | Padrão |
|----|-----------|--------|
| RF01 | Cadastrar restaurantes e itens de cardápio | — |
| RF02 | Criar pedidos com um ou mais itens e calcular o subtotal | — |
| RF03 | Configurações globais e gerador de IDs `PED-000001`... | Singleton |
| RF04 | Criar pedidos por canal (app, balcão, telefone) | Factory Method |
| RF05 | Pagamento por diferentes provedores | Abstract Factory |

Documentação dos padrões: [`docs/padroes.md`](docs/padroes.md).

## Decisões

- **Valores monetários**: usamos `BigDecimal` (recomendado pelo enunciado) para
  evitar erros de arredondamento de `double`.

## Declaração de uso de IA

Utilizamos a IA para agilizar o processo de desenvolvimento, onde nós apenas
recebíamos o caminho dado por ela e nós mesmos preenchíamos os arquivos de código.
Fizemos tudo em partes e com calma para entender cada processo de cada padrão de
projeto, e dividimos isso nos commits. A IA que utilizamos foi o Claude Code.
Utilizamos a função /code-review para o Claude dar uma última analisada antes de
subir o código totalmente.
