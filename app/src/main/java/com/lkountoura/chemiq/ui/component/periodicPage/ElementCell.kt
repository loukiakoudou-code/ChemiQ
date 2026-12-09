package com.lkountoura.chemiq.ui.component.periodicPage

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ElementCell(
    state: ElementCellState,
    modifier: Modifier = Modifier,
    onPressed: ((tag: String) -> Unit)? = null,
) {

    var backgroundColor = state.category.color
    if (state.status == ElementCellStatus.CORRECT) {
        backgroundColor = Color(0xFF12A150)
    }
    if (state.status == ElementCellStatus.WRONG) {
        backgroundColor = Color(0xFFE5484D)
    }


    var numberColor = Color(0xFF5E5A78)
    var symbolColor = Color(0xFF16132B)
    if (state.status == ElementCellStatus.CORRECT || state.status == ElementCellStatus.WRONG) {
        numberColor = Color.White
        symbolColor = Color.White
    }


    var alpha = 1f
    if (state.status == ElementCellStatus.DIMMED) {
        alpha = 0.3f
    }

    Column(
        modifier = modifier
            .height(36.dp)
            .alpha(alpha)
            .clip(RoundedCornerShape(5.dp))
            .background(backgroundColor)
            .clickable(enabled = onPressed != null) { onPressed?.invoke(state.tag) },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = state.number,
            color = numberColor,
            fontSize = 6.5.sp,
            lineHeight = 8.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = state.symbol,
            color = symbolColor,
            fontSize = 10.sp,
            lineHeight = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

data class ElementCellState(
    val tag: String,
    val number: String = "",
    val symbol: String = "",
    val category: ElementCategory = ElementCategory.NONMETAL,
    val status: ElementCellStatus = ElementCellStatus.DEFAULT,
)

enum class ElementCellStatus {
    DEFAULT,
    CORRECT,
    WRONG,
    DIMMED,
}

enum class ElementCategory(
    val label: String,
    val color: Color,
) {
    ALKALI(label = "Αλκάλια", color = Color(0xFFFFE1E1)),
    ALKALINE(label = "Αλκ. γαίες", color = Color(0xFFFFE9D2)),
    TRANSITION(label = "Μεταπτωτικά", color = Color(0xFFFFF3C4)),
    POST_TRANSITION(label = "Μέταλλα", color = Color(0xFFDFF1DB)),
    METALLOID(label = "Μεταλλοειδή", color = Color(0xFFD6F2EC)),
    NONMETAL(label = "Αμέταλλα", color = Color(0xFFDCE9FF)),
    HALOGEN(label = "Αλογόνα", color = Color(0xFFECE6FF)),
    NOBLE_GAS(label = "Ευγενή αέρια", color = Color(0xFFFCE1EE)),
}