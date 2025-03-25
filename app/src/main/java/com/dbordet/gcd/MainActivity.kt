package com.dbordet.gcd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dbordet.gcd.ui.theme.GCDTestTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModel()

    private var state = MutableStateFlow(GCDState())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GCDTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GcdScreen(
                        state = state.collectAsState().value,
                        event = { handleEvent(it) },
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }

    private fun handleEvent(event: GCDEvent) {
        when (event) {
            is GCDEvent.Number1Changed -> {
                state.update { it.copy(number1 = event.newNumber, gcdResult = null) }
            }

            is GCDEvent.Number2Changed -> {
                state.update { it.copy(number2 = event.newNumber, gcdResult = null) }
            }

            is GCDEvent.CalculateGCD -> {
                val a = state.value.number1.toIntOrNull() ?: return
                val b = state.value.number2.toIntOrNull() ?: return
                val result = calculateGcd(a, b)
                state.update { it.copy(gcdResult = result, isCoPrime = result == 1) }
            }
        }
    }

    private fun calculateGcd(
        a: Int,
        b: Int,
    ): Int = if (b == 0) a else calculateGcd(b, a % b)
}

data class GCDState(
    val number1: String = "",
    val number2: String = "",
    val gcdResult: Int? = null,
    val isCoPrime: Boolean = false,
)

sealed class GCDEvent {
    data class Number1Changed(
        val newNumber: String,
    ) : GCDEvent()

    data class Number2Changed(
        val newNumber: String,
    ) : GCDEvent()

    data object CalculateGCD : GCDEvent()
}

@Composable
fun GcdScreen(
    state: GCDState,
    event: (GCDEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .padding(16.dp)
                .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        OutlinedTextField(
            value = state.number1,
            onValueChange = { event(GCDEvent.Number1Changed(it)) },
            label = { Text("Enter first number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = state.number2,
            onValueChange = { event(GCDEvent.Number2Changed(it)) },
            label = { Text("Enter second number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            onClick = { event(GCDEvent.CalculateGCD) },
            modifier =
                Modifier
                    .fillMaxWidth()
                    .maestroTag("calculate_gcd_button"),
        ) {
            Text("Calculate GCD")
        }
        state.gcdResult?.let { result ->
            Text("GCD is: $result")
        }
        if (state.isCoPrime) {
            Text("Numbers are co-prime")
        }
    }
}

@OptIn(ExperimentalComposeUiApi::class)
private fun Modifier.maestroTag(tag: String): Modifier =
    this then
        Modifier
            .semantics { testTagsAsResourceId = true }
            .testTag(tag)

@Preview(showBackground = true)
@Composable
fun PreviewGcdScreenWithNumbers() {
    GCDTestTheme {
        GcdScreen(state = GCDState(number1 = "12", number2 = "8"), event = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGcdScreenWithResult() {
    GCDTestTheme {
        GcdScreen(state = GCDState(number1 = "12", number2 = "8", gcdResult = 4), event = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGcdScreenCoPrime() {
    GCDTestTheme {
        GcdScreen(
            state = GCDState(number1 = "5", number2 = "9", gcdResult = 1, isCoPrime = true),
            event = {},
        )
    }
}
