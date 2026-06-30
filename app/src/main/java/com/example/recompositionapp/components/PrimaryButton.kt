package com.example.recompositionapp.components
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PrimaryButton(
    text: String,
    modifier: Modifier =Modifier,
    onClick: () -> Unit

) {
    Button(
        onClick = onClick,
        modifier = modifier
    ) {
        Text(text)
    }
}

@Preview(showBackground = true)
@Composable
fun PrimaryButtonPreview() {

    PrimaryButton(
        text = "Comprar",
        onClick = {},
        modifier = Modifier.Companion.wrapContentWidth()
    )
}