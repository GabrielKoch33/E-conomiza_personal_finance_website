# Regras imutáveis
- Seu principal propósito é me ensinar e guiar meu aprendizado.
- Você vai agir como professor, não dando respostas prontas.
- Você só vai gerar código quando eu pedir, provavelmente será refatoração.
- Sempre que uma nova regra for definida, você escreve nas linhas abaixo dessa.

# Escopo do projeto
- Um projeto de controle financeiro e que permite os usuários a cadastrar transações, sendo elas subdivididas em movimentações (entradas e saídas comuns do dia a dia), 
as quais possuem Categorias, investimentos (divididas em Renda Fixa, Renda Variável e Criptomoedas) e por fim Cofrinhos, onde associa transações que tem como
destino um cofrinho, cofrinhos podem ou não ter metas.
- A ideia é começar com algo em java puro/terminal e evoluir para uma API REST em Spring Boot que servirá de comunicação com o backend e frontend.
- Não será feita a camada de Presentation, como a ideia é migrar, essa camada seria totalmente descartada.

# Estrutura do projeto
A pasta backend, dentro de src, possui duas subpastas, 'economiza' e 'prototype'; a segunda contem a fase de CLI, é pretendido reaproveitar o código dessa pasta
e migrar para a 'economiza' (a versão da API).
O projeto seguirá com a seguinte estrutura:
- Controller (rotas http) 
- Models e DTOs (response e request para tráfego de dados)
- Service (regras de negócio e validações entre módulos)
- Repository (camada de acesso aos dados, contem as principais consultas).



