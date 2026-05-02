# 📦 Trabalho Prático – Pilhas e Filas

## 📚 Disciplina

Estrutura de Dados e Análise de Algoritmos (EDAA)

## 👨‍💻 Descrição

Este projeto implementa duas soluções utilizando estruturas de dados fundamentais:

* **Pilhas (Stack)** → Simulação dos botões *Voltar* e *Avançar* de um navegador
* **Filas (Queue)** → Sistema de geração e atendimento de senhas hospitalares

O objetivo é aplicar na prática os conceitos de **LIFO (Last In, First Out)** e **FIFO (First In, First Out)**.

---

## 🧠 Funcionalidades

### 🔹 Navegador (Pilhas)

* Acessar novas páginas
* Voltar para páginas anteriores
* Avançar páginas
* Controle automático das pilhas
* Limpeza da pilha de avanço ao acessar nova página

### 🔹 Sistema de Senhas (Fila)

* Gerar senha sequencial
* Chamar próximo paciente
* Manter histórico de atendimentos
* Garantir ordem FIFO

---

## 🏗️ Estrutura do Projeto

```
/src
 ├── Navegador.java
 ├── SistemaSenhas.java
 └── Main.java
```

---

## ⚙️ Tecnologias Utilizadas

* Java
* Estruturas de Dados:

  * Stack
  * Queue
  * List

---

## ▶️ Como Executar

1. Clone o repositório:

```bash
git clone https://github.com/seu-usuario/seu-repo.git
```

2. Acesse a pasta:

```bash
cd seu-repo
```

3. Compile os arquivos:

```bash
javac *.java
```

4. Execute:

```bash
java Main
```

---

## 🧪 Casos de Teste

### 📌 Navegador

* Acessar múltiplas páginas
* Testar voltar e avançar
* Validar limpeza da pilha de avanço

### 📌 Sistema de Senhas

* Gerar múltiplas senhas
* Chamar pacientes em ordem
* Validar histórico
* Testar comportamento com fila vazia

---

## 📊 Conceitos Aplicados

| Estrutura     | Aplicação              |
| ------------- | ---------------------- |
| Pilha (Stack) | Histórico de navegação |
| Fila (Queue)  | Ordem de atendimento   |
| Lista (List)  | Histórico de chamadas  |

---

## 📌 Considerações

O projeto demonstra como estruturas de dados são utilizadas em cenários reais do dia a dia, como navegação web e sistemas de atendimento.

---

## 👨‍🏫 Autor

Aluno: Jhuan Conrado Nohl
Professor: Fabrício Valadares

---

## 📄 Licença

Projeto acadêmico para fins educacionais.
