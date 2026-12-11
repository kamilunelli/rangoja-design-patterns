# Padrões de Projeto — RangoJá (Entrega 1)

Para cada padrão: o problema que ele resolve, as classes participantes (com o
caminho no código), um diagrama de classes e a alternativa que foi descartada.

---

## Singleton (RF03)

**Problema.** A taxa de serviço e o raio máximo de entrega são configurações
**globais**: valem para a aplicação inteira e precisam ser as mesmas em qualquer
ponto do programa. Além disso, o gerador de IDs de pedido (`PED-000001`,
`PED-000002`...) precisa de um **único** contador — se existissem vários, os IDs
se repetiriam. O Singleton garante que existe **exatamente uma** instância de cada
um desses objetos, acessível de qualquer lugar.

**Classes participantes.**
- `src/rangoja/config/Configuracao.java` — interface que expõe as configurações
  (`taxaServicoPercentual()`, `raioMaximoEntregaKm()`).
- `src/rangoja/config/ConfiguracaoPlataforma.java` — o Singleton que implementa
  `Configuracao` (guarda os valores globais).
- `src/rangoja/config/GeradorIdPedido.java` — o Singleton que gera IDs sequenciais
  usando `AtomicLong`.
- `src/rangoja/dominio/CalculadoraTaxaServico.java` — **cliente** que recebe a
  `Configuracao` pelo construtor (não chama `getInstance()` por dentro).

Implementação: **Singleton clássico e seguro para threads** — construtor privado,
campo `private static final` com **inicialização ansiosa** (a única instância é
criada quando a classe é carregada, o que já é thread-safe) e método `getInstance()`.
O gerador usa `AtomicLong` porque o Singleton garante **um único objeto**, mas não
garante que o incremento do contador seja atômico sob concorrência — o `AtomicLong`
resolve isso.

**Diagrama.**

```mermaid
classDiagram
    class Configuracao {
        <<interface>>
        +taxaServicoPercentual() BigDecimal
        +raioMaximoEntregaKm() double
    }
    class ConfiguracaoPlataforma {
        -INSTANCIA$ ConfiguracaoPlataforma
        -ConfiguracaoPlataforma()
        +getInstance()$ ConfiguracaoPlataforma
    }
    class GeradorIdPedido {
        -INSTANCIA$ GeradorIdPedido
        -proximo AtomicLong
        -GeradorIdPedido()
        +getInstance()$ GeradorIdPedido
        +proximoId() String
    }
    class CalculadoraTaxaServico {
        -config Configuracao
        +CalculadoraTaxaServico(Configuracao)
        +calcular(BigDecimal) BigDecimal
    }
    Configuracao <|.. ConfiguracaoPlataforma
    CalculadoraTaxaServico --> Configuracao : usa
```

**Riscos do Singleton e como evitamos a dependência escondida.**
O Singleton tem dois riscos conhecidos:
1. **Estado global** — como qualquer parte do código pode acessá-lo, fica difícil
   rastrear quem lê ou altera a configuração, e difícil testar isoladamente.
2. **Dependência escondida** — se uma classe chama `getInstance()` lá dentro dos
   seus métodos, quem olha a assinatura dela **não percebe** que ela depende da
   configuração; a dependência fica "escondida".

**Como o grupo evitou a dependência escondida:** o Singleton implementa a interface
`Configuracao`, e a `CalculadoraTaxaServico` **recebe a configuração pelo construtor**
(`new CalculadoraTaxaServico(config)`) em vez de chamar `ConfiguracaoPlataforma.getInstance()`
por dentro. Assim a dependência fica **explícita** (aparece na assinatura) e a classe
fica **testável** — em um teste, dá para passar uma `Configuracao` falsa, sem depender
do Singleton real.

**Alternativa descartada.** Os idiomas **enum singleton** e **holder** (citados nos
slides) seriam mais modernos, mas foram descartados porque o enunciado pede
explicitamente o Singleton **clássico** (construtor privado + campo `static` +
`getInstance()`). Também consideramos **não usar Singleton** e passar a configuração
e o gerador manualmente por toda a aplicação — descartado porque seria repetitivo e,
no caso do gerador de IDs, não garantiria um único contador.

---

## Factory Method (RF04)

**Problema.** Um pedido pode ser criado por **canais diferentes** — aplicativo,
balcão e telefone — e cada canal tem regra própria: o **balcão não tem entrega** e
o **telefone cobra taxa de atendimento**. Queríamos criar o pedido adequado a cada
canal **sem espalhar `if/else` ou `switch`** pelo código e de um jeito que permitisse
**adicionar um canal novo sem alterar** o código existente.

**Classes participantes.**
- `src/rangoja/dominio/Pedido.java` — o **produto** criado (guarda canal, se tem
  entrega e a taxa de atendimento).
- `src/rangoja/canal/CriadorPedido.java` — o **criador abstrato**, com o método
  fábrica `criarPedido(String id)`.
- `src/rangoja/canal/CriadorPedidoApp.java` — criador concreto (entrega sim, taxa 0).
- `src/rangoja/canal/CriadorPedidoBalcao.java` — criador concreto (sem entrega, taxa 0).
- `src/rangoja/canal/CriadorPedidoTelefone.java` — criador concreto (entrega sim,
  taxa de atendimento R$ 3,00).

A escolha do criador concreto fica em **um só lugar** (no `Main`). Cada subclasse dá
a sua própria versão do método fábrica — é o **polimorfismo** que substitui o `if/else`.
Canal novo no futuro = **uma subclasse nova**, sem tocar no que já existe.

**Diagrama.**

```mermaid
classDiagram
    class CriadorPedido {
        <<abstract>>
        +criarPedido(String id)* Pedido
    }
    class CriadorPedidoApp {
        +criarPedido(String id) Pedido
    }
    class CriadorPedidoBalcao {
        +criarPedido(String id) Pedido
    }
    class CriadorPedidoTelefone {
        -TAXA_ATENDIMENTO$ BigDecimal
        +criarPedido(String id) Pedido
    }
    class Pedido {
        -id String
        -canal String
        -temEntrega boolean
        -taxaAtendimento BigDecimal
        +calcularSubtotal() BigDecimal
    }
    CriadorPedido <|-- CriadorPedidoApp
    CriadorPedido <|-- CriadorPedidoBalcao
    CriadorPedido <|-- CriadorPedidoTelefone
    CriadorPedido ..> Pedido : cria
```

**Alternativa descartada.** Um **método único com `if/else` (ou `switch`)** sobre o
tipo de canal — algo como `criarPedido(String canal) { if (canal == "APP") ... else
if (canal == "BALCAO") ... }`. Foi descartada por dois motivos: (1) o enunciado proíbe
`if/else`/`switch` extensos para escolher comportamento onde um padrão se aplica; e
(2) cada canal novo exigiria **alterar** esse método central, violando o princípio de
manter o código fechado para modificação. Com o Factory Method, adicionar um canal é
só criar uma subclasse nova.

---

## Abstract Factory (RF05)

**Problema.** O pagamento pode ser feito por **provedores diferentes** (PagFácil,
Banco do Vale). Cada provedor fornece **três peças que precisam combinar entre si**:
um processador de pagamento, um gerador de comprovante e um validador antifraude.
Não faz sentido usar o processador de um provedor com o comprovante de outro. O
Abstract Factory garante que, ao escolher um provedor, todas as peças criadas são
da **mesma família** (compatíveis).

**Classes participantes.**
- Produtos abstratos (interfaces):
  - `src/rangoja/pagamento/ProcessadorPagamento.java`
  - `src/rangoja/pagamento/GeradorComprovante.java`
  - `src/rangoja/pagamento/ValidadorAntifraude.java`
- Fábrica abstrata: `src/rangoja/pagamento/ProvedorPagamento.java` (declara os
  três métodos `criarProcessador()`, `criarComprovante()`, `criarAntifraude()`).
- Fábricas concretas (uma por família):
  - `src/rangoja/pagamento/PagFacilFactory.java`
  - `src/rangoja/pagamento/BancoDoValeFactory.java`
- Produtos concretos:
  - Família PagFácil: `ProcessadorPagFacil`, `ComprovantePagFacil`, `AntifraudePagFacil`.
  - Família Banco do Vale: `ProcessadorBancoDoVale`, `ComprovanteBancoDoVale`, `AntifraudeBancoDoVale`.

A escolha da fábrica concreta fica em **um só lugar** (no `Main`). Depois disso, o
resto do código só conversa com as interfaces — trocar de provedor é trocar a fábrica.

**Diagrama.**

```mermaid
classDiagram
    class ProvedorPagamento {
        <<interface>>
        +criarProcessador() ProcessadorPagamento
        +criarComprovante() GeradorComprovante
        +criarAntifraude() ValidadorAntifraude
    }
    class ProcessadorPagamento {
        <<interface>>
        +processar(BigDecimal valor)
    }
    class GeradorComprovante {
        <<interface>>
        +gerar(String idPedido, BigDecimal valor) String
    }
    class ValidadorAntifraude {
        <<interface>>
        +aprovar(BigDecimal valor) boolean
    }

    ProvedorPagamento <|.. PagFacilFactory
    ProvedorPagamento <|.. BancoDoValeFactory

    ProcessadorPagamento <|.. ProcessadorPagFacil
    ProcessadorPagamento <|.. ProcessadorBancoDoVale
    GeradorComprovante <|.. ComprovantePagFacil
    GeradorComprovante <|.. ComprovanteBancoDoVale
    ValidadorAntifraude <|.. AntifraudePagFacil
    ValidadorAntifraude <|.. AntifraudeBancoDoVale

    PagFacilFactory ..> ProcessadorPagFacil : cria
    PagFacilFactory ..> ComprovantePagFacil : cria
    PagFacilFactory ..> AntifraudePagFacil : cria
    BancoDoValeFactory ..> ProcessadorBancoDoVale : cria
    BancoDoValeFactory ..> ComprovanteBancoDoVale : cria
    BancoDoValeFactory ..> AntifraudeBancoDoVale : cria
```

**Diferença para o Factory Method.** O Factory Method (RF04) cria **um** produto
(o `Pedido`) e a decisão vem por **herança** (uma subclasse por canal). O Abstract
Factory cria **vários produtos que combinam** (processador + comprovante + antifraude)
e a decisão vem de um **objeto fábrica** (uma fábrica por provedor).

**Custo do padrão.** Adicionar uma **família nova** (ex.: um provedor "PixJá") é
barato: basta uma fábrica nova + seus três produtos, sem tocar no código existente.
Já adicionar um **produto novo** à família (ex.: um "notificador") é caro: obriga a
alterar a interface da fábrica e **todas** as fábricas concretas.

**Alternativa descartada.** Criar as peças soltas com `new` espalhado pelo código
(ex.: o `Main` instanciando `new ProcessadorPagFacil()` e `new ComprovanteBancoDoVale()`
diretamente). Foi descartada porque nada garantiria que as peças fossem do **mesmo
provedor** — seria fácil misturar famílias por engano — e porque trocar de provedor
exigiria mexer em vários pontos do código, em vez de trocar uma única fábrica.

---

## Diagrama de classes geral

Visão geral do núcleo do RangoJá, agrupada por pacote. O `Main` é o único ponto que
escolhe as classes concretas (o criador de canal e a fábrica de pagamento); o resto
do código depende apenas de interfaces e classes abstratas.

```mermaid
classDiagram
    direction LR

    namespace dominio {
        class Restaurante {
            -nome String
            +adicionarItem(ItemCardapio)
            +getCardapio() List~ItemCardapio~
        }
        class ItemCardapio {
            -nome String
            -preco BigDecimal
            -categoria String
            -tempoPreparoMinutos int
        }
        class Pedido {
            -id String
            -canal String
            -temEntrega boolean
            -taxaAtendimento BigDecimal
            +calcularSubtotal() BigDecimal
        }
        class CalculadoraTaxaServico {
            +calcular(BigDecimal) BigDecimal
        }
    }

    namespace config {
        class Configuracao {
            <<interface>>
            +taxaServicoPercentual() BigDecimal
            +raioMaximoEntregaKm() double
        }
        class ConfiguracaoPlataforma {
            +getInstance()$ ConfiguracaoPlataforma
        }
        class GeradorIdPedido {
            +getInstance()$ GeradorIdPedido
            +proximoId() String
        }
    }

    namespace canal {
        class CriadorPedido {
            <<abstract>>
            +abrirPedido(String, List) Pedido
            #criarPedido(String)* Pedido
        }
        class CriadorPedidoApp
        class CriadorPedidoBalcao
        class CriadorPedidoTelefone
    }

    namespace pagamento {
        class ProvedorPagamento {
            <<interface>>
            +criarProcessador() ProcessadorPagamento
            +criarComprovante() GeradorComprovante
            +criarAntifraude() ValidadorAntifraude
        }
        class ProcessadorPagamento {
            <<interface>>
        }
        class GeradorComprovante {
            <<interface>>
        }
        class ValidadorAntifraude {
            <<interface>>
        }
        class PagFacilFactory
        class BancoDoValeFactory
    }

    Restaurante o-- ItemCardapio
    Pedido o-- ItemCardapio
    CalculadoraTaxaServico --> Configuracao : usa
    Configuracao <|.. ConfiguracaoPlataforma

    CriadorPedido <|-- CriadorPedidoApp
    CriadorPedido <|-- CriadorPedidoBalcao
    CriadorPedido <|-- CriadorPedidoTelefone
    CriadorPedido ..> Pedido : cria

    ProvedorPagamento <|.. PagFacilFactory
    ProvedorPagamento <|.. BancoDoValeFactory
    ProvedorPagamento ..> ProcessadorPagamento : cria
    ProvedorPagamento ..> GeradorComprovante : cria
    ProvedorPagamento ..> ValidadorAntifraude : cria
```

> Para não poluir, as fábricas de pagamento mostram só a relação com as interfaces
> de produto; os seis produtos concretos (um processador, um comprovante e um
> antifraude por provedor) estão detalhados no diagrama da seção **Abstract Factory**.
