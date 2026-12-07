/**
 * Configurações globais e geração de IDs — padrão <b>Singleton</b> (RF03).
 *
 * <p>A implementar (pessoa 1): uma classe de configuração única (taxa de serviço,
 * raio máximo de entrega) e um gerador de IDs no formato {@code PED-000001},
 * {@code PED-000002}... usando {@code AtomicLong}.</p>
 *
 * <p>Singleton clássico e seguro para threads: construtor privado, campo
 * {@code static} e {@code getInstance()}. Para evitar dependência escondida,
 * o Singleton implementa uma interface (ex.: {@code Configuracao}) e as classes
 * recebem a configuração pelo construtor, em vez de chamar {@code getInstance()}
 * lá dentro.</p>
 */
package rangoja.config;
