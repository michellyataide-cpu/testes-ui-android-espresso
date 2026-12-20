package com.michelly.tarefas

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isChecked
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Testes de UI com Espresso para o app de tarefas.
 *
 * Cenários cobertos:
 * 1. Adicionar uma nova tarefa e verificar sua exibição na lista.
 * 2. Marcar uma tarefa como concluída pelo checkbox.
 * 3. Tentar adicionar tarefa sem título e ver a mensagem de erro.
 */
@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @Before
    fun abrirApp() {
        ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun adicionarTarefa_deveExibirTarefaNaLista() {
        onView(withId(R.id.editTitulo))
            .perform(typeText("Estudar Espresso"), closeSoftKeyboard())

        onView(withId(R.id.btnAdicionar))
            .perform(click())

        onView(withText("Estudar Espresso"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun marcarTarefaComoConcluida_deveMarcarCheckbox() {
        onView(withId(R.id.editTitulo))
            .perform(typeText("Revisar testes de UI"), closeSoftKeyboard())

        onView(withId(R.id.btnAdicionar))
            .perform(click())

        onView(withText("Revisar testes de UI"))
            .perform(click())
            .check(matches(isChecked()))
    }

    @Test
    fun adicionarTarefaSemTitulo_deveExibirMensagemDeErro() {
        onView(withId(R.id.btnAdicionar))
            .perform(click())

        onView(withId(R.id.txtErro))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.erro_titulo_vazio)))
    }
}
