package com.berkekucuk.mmaapp.core.presentation.strings.groups

data class PredictionStrings(
    val anyOption: String,
    val matchResult: String,
    val methodLabel: String,
    val roundLabel: String,
    val questionTitle: String,
    val confirmTitle: String,
    val confirmMessage: (String) -> String,
    val potentialPoints: (Int) -> String,
    val pointsFormula: (String) -> String,
    val noPointLoss: String,
)
