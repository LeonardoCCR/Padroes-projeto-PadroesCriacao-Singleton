# VersionManager 🚀

Projeto acadêmico desenvolvido para demonstrar a aplicação do **Padrão de Projeto Singleton** em Java. O `VersionManager` é um gerenciador de estados globais que controla a versão de um software seguindo as diretrizes do Versionamento Semântico (SemVer).

## 💡 Sobre o Projeto
Este projeto foi concebido para o curso de Sistemas de Informação (IF Sudeste MG) com o objetivo de implementar uma instância única de gerenciamento de versão. O sistema garante que, independentemente de onde seja chamado, o estado da versão (`major`, `minor`, `patch`) seja consistente.

## 🛠 Tecnologias Utilizadas
* **Java 17**
* **Maven** (Gerenciamento de dependências)
* **JUnit 5 (Jupiter)** (Testes unitários)

## 📋Alguns Comandos do Maven que utilizei enquando realizava os testes

| Comando | Descrição |
| :--- | :--- |
| `mvn clean` | Limpa a pasta `target` (arquivos temporários). |
| `mvn test` | Executa a suíte de testes unitários. |
| `mvn surefire-report:report` | Gera relatório visual (HTML) dos testes. |

## 🧪 Lógica de Versionamento
A classe `VersionManager` aplica as regras estritas de incremento:

* **Incremento de Major:** Resseta `minor` e `patch` para 0.
* **Incremento de Minor:** Resseta apenas o `patch` para 0.
* **Incremento de Patch:** Apenas incrementa o valor atual.

## 📂 Organização
```text
src/
├── main/java/org/example/Singleton/  # Classe VersionManager (Singleton)
└── test/java/org/example/Singleton/  # Testes unitários (JUnit 5)
