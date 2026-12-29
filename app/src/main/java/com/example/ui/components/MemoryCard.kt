package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.CardItem
import com.example.ui.theme.LocalGameColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun MemoryCard(
    card: CardItem,
    positionIndex: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val gameColors = LocalGameColors.current
    val isFaceUp = card.isFlipped || card.isMatched

    val rotation by animateFloatAsState(
        targetValue = if (isFaceUp) 180f else 0f,
        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
        label = "card_flip_rotation"
    )

    val matchScale by animateFloatAsState(
        targetValue = if (card.isMatched) 0.96f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "card_match_scale"
    )

    val cardDescription = when {
        card.isMatched -> stringResource(R.string.cd_card_matched, card.symbol)
        card.isFlipped -> stringResource(R.string.cd_card_face_up, card.symbol)
        else -> stringResource(R.string.cd_card_face_down, positionIndex + 1)
    }

    val shape = RoundedCornerShape(16.dp)
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .graphicsLayer {
                rotationY = rotation
                scaleX = matchScale
                scaleY = matchScale
                cameraDistance = 12f * density
            }
            .clip(shape)
            .semantics { contentDescription = cardDescription }
            .testTag("memory_card_${card.id}")
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = MaterialTheme.colorScheme.primary),
                enabled = !isFaceUp,
                role = Role.Button,
                onClick = onClick
            )
    ) {
        if (rotation <= 90f) {
            CardBackFace(
                shape = shape,
                topColor = gameColors.cardBackTop,
                bottomColor = gameColors.cardBackBottom,
                accentColor = gameColors.cardBackAccent
            )
        } else {
            CardFrontFace(
                symbol = card.symbol,
                isMatched = card.isMatched,
                shape = shape,
                modifier = Modifier.graphicsLayer { rotationY = 180f }
            )
        }
    }
}

@Composable
private fun CardBackFace(
    shape: RoundedCornerShape,
    topColor: Color,
    bottomColor: Color,
    accentColor: Color
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        shape = shape,
        shadowElevation = 3.dp,
        border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.22f)),
        color = Color.Transparent
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(topColor, bottomColor)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                val cornerInset = 4.dp.toPx()
                val innerStroke = Stroke(width = 1.2.dp.toPx())
                drawRoundRect(
                    color = Color.White.copy(alpha = 0.22f),
                    topLeft = Offset(cornerInset, cornerInset),
                    size = androidx.compose.ui.geometry.Size(
                        width = size.width - cornerInset * 2,
                        height = size.height - cornerInset * 2
                    ),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(10.dp.toPx(), 10.dp.toPx()),
                    style = innerStroke
                )

                val cx = size.width / 2f
                val cy = size.height / 2f
                val radius = (minOf(size.width, size.height) * 0.24f).coerceAtLeast(8f)

                drawCircle(
                    color = accentColor.copy(alpha = 0.20f),
                    radius = radius * 1.35f,
                    center = Offset(cx, cy)
                )

                // Draw crisp 4-point decorative star emblem
                val path = Path()
                val points = 8
                for (i in 0 until points) {
                    val angle = (i * PI / 4.0) - (PI / 2.0)
                    val r = if (i % 2 == 0) radius else radius * 0.42f
                    val x = cx + (r * cos(angle)).toFloat()
                    val y = cy + (r * sin(angle)).toFloat()
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                path.close()
                drawPath(path = path, color = accentColor.copy(alpha = 0.92f))

                // Subtle corner dots
                val dotR = 2.dp.toPx()
                val dotOffset = cornerInset + 7.dp.toPx()
                val dotColor = Color.White.copy(alpha = 0.30f)
                drawCircle(dotColor, dotR, Offset(dotOffset, dotOffset))
                drawCircle(dotColor, dotR, Offset(size.width - dotOffset, dotOffset))
                drawCircle(dotColor, dotR, Offset(dotOffset, size.height - dotOffset))
                drawCircle(dotColor, dotR, Offset(size.width - dotOffset, size.height - dotOffset))
            }
        }
    }
}

@Composable
private fun CardFrontFace(
    symbol: String,
    isMatched: Boolean,
    shape: RoundedCornerShape,
    modifier: Modifier = Modifier
) {
    val gameColors = LocalGameColors.current
    val backgroundColor = if (isMatched) gameColors.matchedSurface else gameColors.cardFace
    val borderColor = if (isMatched) gameColors.matchedAccent else gameColors.cardFaceBorder
    val borderWidth = if (isMatched) 2.2.dp else 1.5.dp

    Surface(
        modifier = modifier.fillMaxSize(),
        shape = shape,
        color = backgroundColor,
        shadowElevation = if (isMatched) 1.dp else 4.dp,
        border = BorderStroke(borderWidth, borderColor)
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            val shortestSide = min(maxWidth, maxHeight)
            val emojiSizeSp = (shortestSide.value * 0.50f).coerceIn(22f, 44f).sp

            Text(
                text = symbol,
                fontSize = emojiSizeSp,
                textAlign = TextAlign.Center
            )

            if (isMatched) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(5.dp)
                        .size(18.dp)
                        .clip(CircleShape)
                        .background(gameColors.matchedAccent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }
    }
}
