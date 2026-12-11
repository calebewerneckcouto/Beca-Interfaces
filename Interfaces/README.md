# Interfaces em Java

Projeto IntelliJ com os exemplos do capítulo **Interfaces** do curso *Java e Orientação a Objetos* (Prof. Dr. Nelio Alves – devsuperior.com.br / educandoweb.com.br).

## Como abrir e executar

1. Descompacte o projeto.
2. No IntelliJ IDEA: **File → Open** e selecione a pasta `Interfaces`.
3. Configure o JDK (17 ou superior) em **File → Project Structure → Project SDK**, se necessário.
4. Clique com o botão direito em qualquer `Program.java` → **Run**.

> A aula 4 lê arquivos da pasta `dados/` (caminho relativo, em vez de `C:\temp\in.txt`). Mantenha o *Working directory* da execução como a pasta do projeto (padrão do IntelliJ).

## Estrutura

```
Interfaces/
├── dados/
│   ├── nomes.txt
│   └── funcionarios.csv
└── src/
    ├── aula01_locadora/            locadora de carros (interface + injeção de dependência)
    ├── aula02_heranca_vs_interface/ Shape, AbstractShape, Rectangle, Circle
    ├── aula03_diamante/            Device, Scanner, Printer, ComboDevice
    ├── aula04_comparable/          ordenação com Comparable
    ├── aula05_default_methods/     InterestService com método default
    └── aula06_exercicio/           contratos e parcelas (Paypal)
```

## Conceitos

- **Interface** é um tipo que define um conjunto de operações que uma classe deve implementar. Ela estabelece um **contrato** que a classe deve cumprir.

  ```java
  interface Shape {
      double area();
      double perimeter();
  }
  ```

- **Para quê?** Para criar sistemas com **baixo acoplamento** e flexíveis.
- **Acoplamento forte**: a classe conhece a dependência concreta (`private BrazilTaxService taxService;`). Se a classe concreta mudar, ela também precisa mudar.
- **Acoplamento fraco**: a classe conhece só a interface (`private TaxService taxService;`). A implementação concreta pode mudar sem afetá-la.
- **Inversão de controle**: tirar da classe a responsabilidade de instanciar suas dependências.
- **Injeção de dependência**: um componente externo instancia a dependência e a injeta no objeto. Pode ser feita por construtor, por classe de instanciação (builder/factory) ou por container/framework.

  ```java
  RentalService rentalService = new RentalService(pricePerHour, pricePerDay, new BrazilTaxService());
  ```

- **Herança vs. interface**: ambas têm relação *é-um*, generalização/especialização e polimorfismo. A diferença fundamental é: **herança ⇒ reuso**; **interface ⇒ contrato**.
- **Problema do diamante**: ambiguidade quando o mesmo método existe em mais de uma superclasse. Por isso Java não permite herança múltipla de classes, mas uma classe **pode implementar várias interfaces**.
- **Default methods** (Java 8+): interfaces podem ter métodos concretos, para evitar repetição e a necessidade de classes abstratas só para reuso.

## Exemplos

### 1. `aula01_locadora` – Locadora de carros
Cobra por hora até 12 horas e por dia acima disso (arredondando para cima). Imposto Brasil: 20% até 100.00, 15% acima.

`RentalService` depende da interface `TaxService`; o `Program` injeta `BrazilTaxService` pelo construtor.

| Retirada | Retorno | Básico | Imposto | Total |
|---|---|---|---|---|
| 25/06/2018 10:30 | 25/06/2018 14:40 | 50.00 (5 h × 10) | 10.00 | 60.00 |
| 25/06/2018 10:30 | 27/06/2018 11:40 | 390.00 (3 dias × 130) | 58.50 | 448.50 |

Preço por hora: 10.00 · Preço por dia: 130.00

### 2. `aula02_heranca_vs_interface` – Herdar vs. cumprir contrato
`Shape` é a interface (contrato). `AbstractShape` implementa `Shape` e guarda a estrutura comum (`color`). `Rectangle` e `Circle` herdam de `AbstractShape`.

```
Shape (interface)  ←  AbstractShape (abstrata, color)  ←  Rectangle / Circle
```

### 3. `aula03_diamante` – Herança múltipla e o problema do diamante
`ComboDevice` herda de `Device` e implementa as interfaces `Scanner` e `Printer`. Isso **não** é herança múltipla, porque não há reuso na relação com as interfaces: a classe apenas cumpre os contratos.

### 4. `aula04_comparable` – Interface Comparable

```java
public interface Comparable<T> {
    int compareTo(T o);
}
```

`compareTo` retorna negativo (vem antes), zero (igual) ou positivo (vem depois):

```
"maria".compareTo("alex")  ->  12
"alex".compareTo("maria")  -> -12
"maria".compareTo("maria") ->  0
```

- `ProgramNomes`: lê `dados/nomes.txt`, ordena com `Collections.sort` e imprime.
- `ProgramFuncionarios`: lê `dados/funcionarios.csv`, ordena `Employee` por nome (`Employee implements Comparable<Employee>`) e imprime.

### 5. `aula05_default_methods` – Default methods
Valor a pagar de um empréstimo com juro composto:

```
Payment = amount * (1 + interestRate / 100) ^ N
```

`InterestService` tem `getInterestRate()` abstrato e `payment()` como **default**, reaproveitado por `BrazilInterestService` (2%) e `UsaInterestService` (1%).

```
Quantia: 200.00
Meses: 3
Pagamento apos 3 meses:
212.24            (Brasil, 2%)
206.06            (EUA, 1%)
```

### 6. `aula06_exercicio` – Exercício de fixação (contratos)
Gera as parcelas de um contrato usando um serviço de pagamento online. O Paypal cobra **1% de juros simples ao mês** por parcela e **2% de taxa** por pagamento.

`ContractService` depende da interface `OnlinePaymentService`; o `Program` injeta `PaypalService`.

```
Entre os dados do contrato:
Numero: 8028
Data (dd/MM/yyyy): 25/06/2018
Valor do contrato: 600.00
Entre com o numero de parcelas: 3
Parcelas:
25/07/2018 - 206.04
25/08/2018 - 208.08
25/09/2018 - 210.12
```

Cálculo da parcela 1: 200 + 1% × 1 = 202 → 202 + 2% = 206.04

## Considerações sobre default methods

- Sim: agora as interfaces podem prover reuso.
- Sim: agora temos uma forma de herança múltipla.
- Mas o compilador reclama se houver mais de um método com a mesma assinatura, obrigando a sobrescrevê-lo.
- Interfaces ainda são bem diferentes de classes abstratas: não têm construtores nem atributos (de instância).

## Observações

- Datas usam `java.time` (`LocalDate`, `LocalDateTime`, `Duration`) em vez de `Date`/`SimpleDateFormat`.
- Repositórios originais do curso:
  - https://github.com/acenelio/interfaces1-java (locadora)
  - https://github.com/acenelio/interfaces2-java (Shape)
  - https://github.com/acenelio/interfaces3-java (diamante)
  - https://github.com/acenelio/interfaces4-java (exercício)
  - https://github.com/acenelio/interfaces5-java (default methods)
