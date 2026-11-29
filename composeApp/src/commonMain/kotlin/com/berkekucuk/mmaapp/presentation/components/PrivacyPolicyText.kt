package com.berkekucuk.mmaapp.presentation.components

import com.berkekucuk.mmaapp.core.presentation.AppTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp

@Composable
fun PrivacyPolicyText(modifier: Modifier = Modifier) {

    val termsText = AppTheme.strings.menu.signInTerms
    val links = listOf(
        AppTheme.strings.menu.signInTermsOfService to AppTheme.strings.termsOfServiceUrl,
        AppTheme.strings.menu.signInPrivacyPolicy to AppTheme.strings.privacyPolicyUrl
    )
        .map { (label, url) -> Triple(termsText.indexOf(label), label, url) }
        .filter { (startIndex, _, _) -> startIndex >= 0 }
        .sortedBy { (startIndex, _, _) -> startIndex }

    val annotatedString = buildAnnotatedString {
        var cursor = 0

        links.forEach { (startIndex, label, url) ->
            append(termsText.substring(cursor, startIndex))

            pushLink(LinkAnnotation.Url(url = url))
            withStyle(
                style = SpanStyle(
                    color = AppTheme.colors.textPrimary,
                    textDecoration = TextDecoration.Underline
                )
            ) {
                append(label)
            }
            pop()

            cursor = startIndex + label.length
        }

        append(termsText.substring(cursor))
    }

    Text(
        text = annotatedString,
        color = AppTheme.colors.textSecondary,
        fontSize = 13.sp,
        textAlign = TextAlign.Center,
        modifier = modifier.fillMaxWidth()
    )
}
