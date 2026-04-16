# Exercícios Propostos — Curso de Java POO (Curso em Vídeo)

Exercícios referentes ao curso de Java com ênfase em Programação Orientada a Objetos ministrado pelo Prof. Gustavo Guanabara na plataforma **Curso em Vídeo**.

---

## Aula 02 — Classes, Atributos e Métodos

### Exercício 1 — Caneta
Crie uma classe `Caneta` com os seguintes **atributos**:
- `cor` (String)
- `ponta` (float)
- `carga` (int)
- `tampada` (boolean)

E os seguintes **métodos**:
- `rabiscar()` — exibe mensagem de erro se estiver tampada, caso contrário rabisca
- `tampar()` — tampa a caneta
- `destampar()` — destampa a caneta
- `status()` — exibe todos os atributos da caneta
- `toString()` — retorna uma descrição formatada da caneta

No programa principal, instancie duas canetas, configure seus atributos, execute os métodos de estado e exiba o resultado.

---

### Exercício 2 — MarcaTexto
Crie uma classe `MarcaTexto` com os seguintes **atributos**:
- `formato` (String)
- `corTinta` (String)
- `tampado` (boolean)
- `cheiro` (String)
- `carga` (int)
- `tamanhoPonta` (double)
- `estado` (String)
- `validade` (String)

E os seguintes **métodos**:
- `tampar()` — tampa o marcador
- `destampar()` — destampa o marcador
- `destacar(String texto)` — destaca o texto recebido se não estiver tampado, diminui a carga em 1
- `trocarCarga()` — recarrega a carga para 100

No programa principal, instancie um MarcaTexto, configure seus atributos e execute os métodos.

---

### Exercício 3 — Treino
Crie uma classe `Treino` com os seguintes **atributos**:
- `duracao` (double)
- `tempoDescanso` (double)
- `tipoTreino` (String)
- `instrutor` (String)
- `dificuldade` (String)
- `exercicios` (String[])
- `musculosUsados` (String[])
- `equipamentos` (String[])

E os seguintes **métodos**:
- `iniciarTreino(...)` — inicializa todos os atributos
- `finalizarTreino()` — finaliza o treino
- `pausarTreino()` — pausa o treino
- `fazerExercicio(String exercicio, double duracaoMinutos)` — exibe o exercício sendo feito e desconta o tempo da duração total
- `encurtarTreino(double tempo)` — reduz a duração do treino
- `alongarTreino(double tempo)` — aumenta a duração do treino
- `beberBebida(String bebida)` — registra a bebida consumida
- `irBanheiro()` — registra a pausa no banheiro
- `chamarInstrutor()` — exibe o nome do instrutor

No programa principal, instancie um Treino, inicie-o, faça um exercício e chame o instrutor.

---

## Aula 03 — Modificadores de Acesso (Visibilidade)

### Exercício — Caneta com Encapsulamento
Refatore a classe `Caneta` da Aula 02 aplicando os modificadores de acesso corretos:
- `modelo` — `public`
- `cor` — `public`
- `ponta` — `protected`
- `carga` — `protected`
- `tampada` — `private`

Atualize os métodos para respeitar a visibilidade dos atributos. No programa principal, crie uma caneta, configure seus atributos acessíveis e chame o método `status()`.

---

## Aula 04 — Construtores e Métodos Especiais

### Exercício — Caneta com Construtor
Refatore a classe `Caneta` para utilizar um **método construtor** (e getters/setters) em vez de atribuir os atributos diretamente. A classe deve ter:

**Atributos (todos privados):**
- `nome` (String)
- `ponta` (float)
- `modelo` (String)
- `tampada` (boolean)

**Métodos:**
- `Caneta(String nome, float ponta, String modelo)` — método construtor que inicializa os atributos e define `tampada = true`
- Getters e setters para todos os atributos
- `status()` — exibe todos os atributos

No programa principal, crie duas canetas utilizando o construtor e exiba o status de cada uma.

---

## Aula 06 — Interfaces

### Exercício — Controle Remoto
Crie uma **interface** chamada `Controlador` com os seguintes métodos abstratos:
- `ligar()`
- `desligar()`
- `abrirMenu()`
- `fecharMenu()`
- `maisVolume()`
- `menosVolume()`
- `ligarMudo()`
- `desligarMudo()`
- `play()`
- `pause()`

Crie a classe `ControleRemoto` que **implementa** a interface `Controlador` com os atributos:
- `volume` (int) — iniciado em 50
- `ligado` (boolean) — iniciado em `false`
- `tocando` (boolean) — iniciado em `false`

Implemente todos os métodos da interface com as seguintes regras:
- `maisVolume()` / `menosVolume()` — só funcionam se o aparelho estiver ligado e dentro dos limites (0–100), incrementando/decrementando 5 unidades
- `ligarMudo()` — zera o volume (apenas se ligado)
- `desligarMudo()` — restaura o volume para 50 (apenas se volume estiver em 0)
- `play()` — inicia a reprodução (apenas se ligado e não estiver tocando)
- `pause()` — pausa a reprodução (apenas se estiver tocando)
- `abrirMenu()` — exibe o estado atual (ligado, tocando e barra de volume)

No programa principal, instancie o controle, ligue-o, dê play, aumente o volume 4 vezes, abra e feche o menu, diminua o volume e desligue.

---

## Aula 07 — Arrays e Objetos Complexos

### Exercício — Sistema de Lutas
Crie a classe `Lutador` com os atributos:
- `nome` (String)
- `nacionalidade` (String)
- `idade` (int)
- `altura` (float)
- `peso` (float)
- `categoria` (String) — definida automaticamente com base no peso:
  - Até 70,3 kg → "Leve"
  - Até 83,9 kg → "Médio"
  - Até 120,2 kg → "Pesado"
  - Fora dos limites → "Inválido"
- `vitorias` (int)
- `derrotas` (int)
- `empates` (int)

**Métodos:**
- Construtor recebendo todos os atributos (exceto `categoria`, que é definida internamente)
- `apresentar()` — exibe todos os dados do lutador
- `status()` — exibe nome, categoria, vitórias, derrotas e empates
- `ganharLuta()` — incrementa vitórias
- `perderLuta()` — incrementa derrotas
- `empatarLuta()` — incrementa empates
- Getters e setters

Crie a classe `Luta` com os atributos:
- `desafiado` (Lutador)
- `desafiante` (Lutador)
- `rounds` (int)
- `aprovada` (boolean)

**Métodos:**
- `marcarLuta(Lutador desafiado, Lutador desafiante, int rounds)` — marca a luta se os dois lutadores forem da mesma categoria e os rounds forem válidos (> 0)
- `lutar()` — simula a luta por rounds com resultado aleatório; ao final atualiza o placar dos lutadores

No programa principal, crie um vetor com 6 lutadores e 3 lutas. Marque cada luta e simule os combates.

---

## Aula 09 — Interfaces com Herança

### Exercício — Livro e Publicação
Crie a **interface** `Publicacao` com os métodos:
- `abrir()`
- `fechar()`
- `folhear(int pag)`
- `avancarPag()`
- `voltarPag()`

Crie a classe `Pessoa` com os atributos `nome`, `idade` e `sexo`, e o método `fazerAniversario()` que incrementa a idade e exibe uma mensagem de parabéns.

Crie a classe `Livro` que **implementa** `Publicacao` com os atributos:
- `titulo` (String)
- `autor` (String)
- `totalPaginas` (int)
- `pagAtual` (int)
- `aberto` (boolean)
- `leitor` (Pessoa)

Implemente todos os métodos da interface com as seguintes regras:
- `abrir()` — abre o livro na página atual; se na página 0 ou 1, vai para a primeira página; exibe erro se já estiver aberto
- `fechar()` — fecha o livro; exibe erro se já estiver fechado
- `folhear(int pag)` — navega diretamente para a página indicada; abre o livro se necessário
- `avancarPag()` — avança uma página; se na última, fecha o livro e volta para a página 1; exibe erro se estiver fechado
- `voltarPag()` — volta uma página; se na primeira, fecha o livro; exibe erro se estiver fechado
- `detalhes()` — exibe título, autor, total de páginas, leitor atual, página atual e estado (aberto/fechado)

No programa principal, crie uma `Pessoa`, instancie o livro "The Lord of the Rings" e execute uma sequência de operações de leitura.

---

## Aula 10 — Herança

### Exercício — Hierarquia Pessoa
Crie a classe base `Pessoa` com os atributos `nome`, `idade` e `sexo`, e o método `fazerAniversario()`.

A partir de `Pessoa`, crie as seguintes subclasses por **herança**:

**Aluno** (extends Pessoa):
- Atributos extras: `matricula` (int), `curso` (String)
- Método extra: `cancelarMatricula()`

**Professor** (extends Pessoa):
- Atributos extras: `especialidade` (String), `salario` (float)
- Método extra: `receberAumento(int porcentagem)` — aplica o percentual de aumento sobre o salário

**Funcionario** (extends Pessoa):
- Atributos extras: `setor` (String), `trabalhando` (boolean)
- Método extra: `mudarTrabalho()` — inverte o estado de `trabalhando`

Todas as classes devem sobrescrever `toString()` exibindo seus atributos.

No programa principal, instancie um objeto de cada tipo, chame seus métodos específicos e exiba os dados com `toString()`.

---

## Aula 11 — Classes Abstratas

### Exercício — Pessoa Abstrata
Refatore o exercício da Aula 10 tornando a classe `Pessoa` **abstrata** (`abstract`). Isso impedirá a instanciação direta de `Pessoa`, obrigando o uso das subclasses concretas (`Aluno`, `Professor`, `Funcionario`).

Mantenha os mesmos atributos e métodos definidos no exercício anterior.

---

## Aula 12 — Herança com Polimorfismo e Classes Abstratas

### Exercício — Hierarquia de Animais
Crie a classe abstrata `Animal` com os atributos `peso`, `idade` e `membros`, e os **métodos abstratos**:
- `locomover()`
- `alimentar()`
- `emitirSom()`

A partir de `Animal`, crie quatro subclasses intermediárias:

**Mamifero** (extends Animal):
- `locomover()` → "Correndo"
- `alimentar()` → "Mamando"
- `emitirSom()` → "Som de mamífero"

**Ave** (extends Animal):
- Atributo extra: `corPena` (String)
- `locomover()` → "Voando"
- `alimentar()` → "Comendo frutas"
- `emitirSom()` → "Som de ave"
- Método extra: `fazerNinho()`

**Reptil** (extends Animal):
- `locomover()` → "Rastejando"
- `alimentar()` → "Comendo vegetais"
- `emitirSom()` → "Som de réptil"

**Peixe** (extends Animal):
- Atributo extra: `corEscama` (String)
- `locomover()` → "Nadando"
- `alimentar()` → "Comendo substâncias"
- `emitirSom()` → "Peixe não faz som"
- Método extra: `soltarBolha()`

E as seguintes subclasses especializadas:
- `Cachorro` (extends Mamifero) — sobrescreve `locomover()` e `emitirSom()`
- `Canguru` (extends Mamifero) — sobrescreve `locomover()`
- `Arara` (extends Ave)
- `Goldfish` (extends Peixe)
- `Cobra` (extends Reptil)

No programa principal, instancie um `Cachorro` e um `Canguru`, chame `emitirSom()` e `locomover()` de cada um.

---

## Aula 13 — Polimorfismo e Sobrecarga de Métodos

### Exercício — Cachorro com Sobrecarga
Mantenha a hierarquia: `Animal` → `Mamifero` → `Lobo` → `Cachorro`.

- `Animal` — classe abstrata com método abstrato `emitirSom()`
- `Mamifero` — sobrescreve `emitirSom()` com "Som de mamífero"
- `Lobo` — sobrescreve `emitirSom()` com "Auuuuuuu!"
- `Cachorro` — sobrescreve `emitirSom()` com "Au! Au! Au!"

Na classe `Cachorro`, crie **quatro versões sobrecarregadas** do método `reagir()`:
1. `reagir(String frase)` — abana se a frase for "Olá" ou "que bonito"; rosna caso contrário
2. `reagir(boolean dono)` — abana o rabo se for o dono; rosna e late caso contrário
3. `reagir(int hora, int min)` — reage conforme o horário (implemente a lógica)
4. `reagir(int idade, float peso)` — reage conforme a combinação de idade e peso do visitante:
   - idade < 5 e peso < 10 → "Abanar"
   - idade < 5 e peso ≥ 10 → "Latir"
   - idade ≥ 5 e peso < 10 → "Rosnar"
   - idade ≥ 5 e peso ≥ 10 → "Ignorar"

No programa principal, instancie `Mamifero`, `Lobo` e `Cachorro`, chame `emitirSom()` de cada um e teste diferentes versões de `reagir()` no `Cachorro`.

---

## Aula 14 — Interfaces, Herança e Polimorfismo Combinados

### Exercício — Plataforma de Vídeo
Crie a **interface** `AcoesVideo` com os métodos:
- `play()`
- `pause()`
- `like()`

Crie a classe `Video` que **implementa** `AcoesVideo` com os atributos:
- `titulo` (String)
- `avaliacao` (int)
- `views` (int)
- `curtidas` (int)
- `reproduzindo` (boolean)

Implemente os métodos e adicione:
- `setAvaliacao(int nota)` — calcula a nova avaliação média entre a atual e a nova nota, dividida pelo total de views
- `toString()` — retorna descrição completa

Crie a classe abstrata `Pessoa` com os atributos `nome`, `idade`, `sexo` e `experiencia`.

Crie a classe `Gafanhoto` (extends Pessoa) com os atributos:
- `login` (String)
- `totAssistido` (int)

Crie a classe `Visualizacao` que associa um `Gafanhoto` a um `Video`, com as seguintes regras no construtor:
- Incrementa o total assistido do gafanhoto
- Incrementa os views do vídeo

Adicione três versões sobrecarregadas do método `avaliar()`:
1. `avaliar()` — avalia com nota máxima (5)
2. `avaliar(int nota)` — avalia com nota específica
3. `avaliar(float porc)` — avalia com base no percentual assistido:
   - ≤ 20% → nota 3
   - ≤ 50% → nota 5
   - ≤ 90% → nota 8
   - > 90% → nota 10

No programa principal, crie 3 vídeos e 2 gafanhotos, realize visualizações e avaliações, e exiba os resultados com `toString()`.

---

## Atividade Extra — Conta Bancária

### Exercício — ContaBanco
Crie a classe `ContaBanco` com os atributos:
- `numConta` (int) — `public`
- `tipo` (String) — `protected` — "CC" para Conta Corrente ou "CP" para Conta Poupança
- `dono` (String) — `private`
- `saldo` (double) — `private`
- `status` (boolean) — `private`

**Métodos:**
- `ContaBanco(int numConta, String tipo, String dono)` — inicializa a conta com saldo 0 e status fechado
- `abrirConta()` — abre a conta se ainda não foi aberta; concede bônus ao abrir:
  - Conta Corrente (CC): R$ 50,00
  - Conta Poupança (CP): R$ 150,00
- `fecharConta()` — fecha a conta apenas se o saldo for zero; exibe erro se estiver em dívida ou com saldo positivo
- `depositar(double valor)` — deposita o valor se a conta estiver ativa
- `sacar(double valor)` — saca o valor se a conta estiver ativa e houver saldo suficiente
- `pagarMensal()` — cobra a mensalidade mensal:
  - Conta Corrente (CC): R$ 12,00
  - Conta Poupança (CP): R$ 20,00
- `extrato()` — exibe os dados da conta (dono, número, tipo e saldo)
- Getters e setters para todos os atributos

No programa principal, crie uma conta poupança, abra-a, realize saques e depósitos, exiba o extrato, pague a mensalidade e feche a conta.
