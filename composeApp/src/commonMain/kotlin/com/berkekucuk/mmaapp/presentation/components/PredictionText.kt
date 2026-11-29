package com.berkekucuk.mmaapp.presentation.components

import androidx.compose.runtime.Composable
import com.berkekucuk.mmaapp.core.presentation.AppTheme
import com.berkekucuk.mmaapp.domain.model.OddsMethod

@Composable
fun OddsMethod.label(): String = when (this) {
    OddsMethod.ANY -> AppTheme.strings.prediction.anyOption
    OddsMethod.KO_TKO -> AppTheme.strings.fight.oddsKoTko
    OddsMethod.SUBMISSION -> AppTheme.strings.fight.oddsSubmission
    OddsMethod.DECISION -> AppTheme.strings.fight.oddsDecision
}

@Composable
fun pickDetailText(method: OddsMethod?, round: Int?): String? {
    if (method == null) return null
    return listOfNotNull(method.label(), round?.let { AppTheme.strings.fight.oddsRound(it) }).joinToString(" · ")
}

@Composable
fun pickShortText(method: OddsMethod?, round: Int?): String {
    if (method == null) return AppTheme.strings.prediction.matchResult
    return listOfNotNull(method.label(), round?.let { "R$it" }).joinToString(" · ")
}