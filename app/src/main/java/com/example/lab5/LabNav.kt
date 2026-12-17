package com.example.lab5

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/** Нижняя навигация между тремя активностями лабораторной. */
@Composable
fun LabNav(current: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    fun goTo(target: Class<*>) {
        context.startActivity(
            Intent(context, target).addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
        )
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val items = listOf(
            Triple("dice", "Кубик", MainActivity::class.java),
            Triple("tip", "Чаевые", TipTimeActivity::class.java),
            Triple("art", "Картины", ArtSpaceActivity::class.java)
        )
        items.forEach { (id, title, activity) ->
            if (current == id) {
                Button(
                    onClick = {},
                    enabled = false,
                    modifier = Modifier.weight(1f)
                ) { Text(title) }
            } else {
                OutlinedButton(
                    onClick = { goTo(activity) },
                    modifier = Modifier.weight(1f)
                ) { Text(title) }
            }
        }
    }
}
