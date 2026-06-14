package thisissadeghi.kickoff.groups.presentation.ui

fun formatGoalDifference(value: Int): String = if (value > 0) "+$value" else value.toString()
