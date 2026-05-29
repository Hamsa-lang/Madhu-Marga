package com.example.madhumarga.utils

fun getHiveAlert(activity: String, queenPresent: Boolean): String {
    return when {
        activity == "Low" && !queenPresent ->
            "🚨 Critical: Queen Missing & Low Activity"

        activity == "Low" ->
            "⚠️ Low Activity – Check Hive Health"

        !queenPresent ->
            "⚠️ Queen Missing – Risk of Colony Failure"

        activity == "High" ->
            "✅ Healthy Hive – Good for Harvest"

        else ->
            "🟡 Normal Condition"
    }
}