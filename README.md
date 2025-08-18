# Teste Prático - Iniflex - Projedata

Aplicação Java/Spring Boot para gerenciamento de funcionários, projeto tem como objetivo executar as ações determinadas:

- 1 – Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
- 2 – Remover o funcionário “João” da lista.
- 3 – Imprimir todos os funcionários com todas suas informações, sendo que:
• informação de data deve ser exibido no formato dd/mm/aaaa;
• informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
- 4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
- 5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
- 6 – Imprimir os funcionários, agrupados por função.
- 8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.
- 9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
- 10 – Imprimir a lista de funcionários por ordem alfabética.
- 11 – Imprimir o total dos salários dos funcionários.
- 12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.


---

## Tecnologias

- Java 17+
- Spring Boot
- Maven

---

## Como rodar

1. Clone o repositório:

```bash
git clone https://github.com/JamzMarks/Iniflex.git
```

2. Instalar pacotes com Maven:
```bash
mvn clean install
```

3. Rodar o projeto:
```bash
mvn spring-boot:run
```