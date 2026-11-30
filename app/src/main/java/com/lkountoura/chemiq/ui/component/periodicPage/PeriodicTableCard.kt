package com.lkountoura.chemiq.ui.component.periodicPage

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PeriodicTableCard(
    state: PeriodicTableCardState,
    modifier: Modifier = Modifier,
    onElementPressed: ((tag: String) -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(horizontal = 10.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            state.rows.forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    row.forEach { cell ->
                        if (cell != null) {
                            ElementCell(
                                state = cell,
                                modifier = Modifier.weight(1f),
                                onPressed = if (state.isLocked) null else onElementPressed
                            )
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }


        val categories = ElementCategory.entries

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
        ) {
            categories.take(4).forEach { category ->
                LegendItem(category = category)
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
        ) {
            categories.drop(4).forEach { category ->
                LegendItem(category = category)
            }
        }
    }
}

@Composable
private fun LegendItem(category: ElementCategory) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(category.color)
                .border(0.5.dp, Color(0xFFCFCBE0), RoundedCornerShape(3.dp))
        )
        Text(
            text = category.label,
            color = Color(0xFF5E5A78),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

data class PeriodicTableCardState(
    val rows: List<List<ElementCellState?>> = emptyList(),
    val isLocked: Boolean = false,
)