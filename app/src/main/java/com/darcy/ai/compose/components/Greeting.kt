package com.darcy.ai.compose.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.darcy.ai.compose.ui.theme.DarcyAIComposeTheme


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}
@Preview(showBackground = true,
    backgroundColor = 0xFFFFFFFF)
@Composable
fun GreetingPreview() {
    DarcyAIComposeTheme {
        Greeting("Android")
    }
}