package com.dbordet.gcd.ui.gcd

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dbordet.gcd.ui.gcd.GCDEvent
import com.dbordet.gcd.ui.theme.GCDTestTheme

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
        GcdScreen(
            state = GCDState(number1 = "12", number2 = "8"),
            event = {},
            Modifier.background(
                Color.Cyan,
            ),
        )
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
