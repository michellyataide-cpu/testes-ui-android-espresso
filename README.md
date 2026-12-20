# Testes Automatizados de UI em Android com Kotlin e Espresso

Projeto desenvolvido para o desafio **Criando Testes Automatizados de UI em Android com Kotlin e Espresso**, da Formação Quality Assurance (QA) Experience da DIO.

A proposta é escrever testes de UI para Android utilizando **Kotlin** e **Espresso**, a biblioteca de testes da Google, criando cenários de teste sobre um aplicativo de tarefas (to-do).

## O aplicativo

App simples de lista de tarefas (`MainActivity`):

- Campo de texto para o título da tarefa
- Botão **Adicionar**, que inclui a tarefa na lista como um item com checkbox
- Marcar o checkbox indica a tarefa como concluída
- Adicionar sem título exibe a mensagem de erro "Informe o título da tarefa"

## Os testes de UI (Espresso)

Os testes ficam em `app/src/androidTest/java/com/michelly/tarefas/MainActivityTest.kt` e usam as principais funcionalidades do Espresso: `onView` com matchers (`withId`, `withText`), ações (`typeText`, `click`, `closeSoftKeyboard`) e asserções (`matches(isDisplayed())`, `matches(isChecked())`).

Cenários cobertos:

1. **Adicionar tarefa** — digita o título, clica em Adicionar e verifica que a tarefa é exibida na lista.
2. **Marcar como concluída** — adiciona a tarefa, clica no item e verifica que o checkbox ficou marcado.
3. **Título vazio** — clica em Adicionar sem digitar e verifica a exibição da mensagem de erro.

## Como rodar

Pré-requisitos: Android Studio (ou SDK do Android) e um emulador ou dispositivo.

Compilar o app e os testes:

```bash
gradle :app:assembleDebug :app:compileDebugAndroidTestKotlin
```

Executar os testes instrumentados em um emulador/dispositivo conectado:

```bash
gradle :app:connectedDebugAndroidTest
```

## Estrutura

```
app/src/main/        Código do app de tarefas (Kotlin)
app/src/androidTest/ Testes de UI instrumentados com Espresso
```
