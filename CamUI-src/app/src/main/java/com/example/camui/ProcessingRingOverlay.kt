package com.example.camui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.coerceAtMost
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

/**
 * Full-preview processing screen modelled on the supplied X Half HTML reference:
 * dark vignette, 170 dp progress ring with a percentage, spaced stage caption,
 * stage chips and eight frame ticks for Luna Nova 1, or a purple star-sky with the
 * same ring for Night Shot. It does not intercept touches.
 */
@Composable
internal fun FujiProcessingRingOverlay(
    nightShot: Boolean,
    stage: MultiFrameStage,
    progressPercent: Int,
    capturedFrames: Int,
    targetFrames: Int,
    capturing: Boolean,
    reducedMotion: Boolean,
    modifier: Modifier = Modifier
) {
    val accent = if (nightShot) Color(0xFFFFD479) else Color(0xFF6FF2E0)
    val captionColor = if (nightShot) Color(0xFFFFD9A0) else Color(0xFFA9E9E2)
    val percent = progressPercent.coerceIn(0, 100)

    val transition = rememberInfiniteTransition(label = "processingOverlay")
    val scan by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1200, easing = LinearEasing), RepeatMode.Restart),
        label = "scan"
    )
    val twinkle by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(2860, easing = LinearEasing), RepeatMode.Restart),
        label = "twinkle"
    )
    val stars = remember {
        val random = Random(706)
        List(120) {
            floatArrayOf(
                random.nextFloat(),
                random.nextFloat(),
                random.nextFloat() * 1.5f + 0.3f,
                random.nextFloat() * 6f
            )
        }
    }

    BoxWithConstraints(modifier.fillMaxSize()) {
        val overlayMaxWidth = maxWidth
        val ringSize = 170.dp.coerceAtMost(maxHeight * 0.46f).coerceAtMost(overlayMaxWidth * 0.6f)
        Canvas(Modifier.fillMaxSize()) {
            if (nightShot) {
                drawRect(
                    Brush.radialGradient(
                        colors = listOf(Color(0xBF462278), Color(0xF002020A)),
                        center = Offset(size.width * 0.5f, size.height * 1.25f),
                        radius = size.maxDimension * 0.9f
                    )
                )
                stars.forEach { star ->
                    val alpha = if (reducedMotion) 0.7f
                    else (0.5f + 0.5f * sin(twinkle + star[3])).coerceIn(0.1f, 1f)
                    drawCircle(
                        color = (if (star[2] > 1.3f) Color(0xFFFFE9B8) else Color.White).copy(alpha = alpha),
                        radius = star[2].dp.toPx(),
                        center = Offset(star[0] * size.width, star[1] * size.height)
                    )
                }
            } else {
                drawRect(
                    Brush.radialGradient(
                        colors = listOf(Color(0x8003080C), Color(0xD1000000)),
                        center = Offset(size.width * 0.5f, size.height * 0.45f),
                        radius = size.maxDimension * 0.75f
                    )
                )
                if (!reducedMotion) {
                    val y = size.height * scan
                    drawRect(
                        Brush.horizontalGradient(
                            listOf(Color.Transparent, Color(0xFF6FF2E0), Color.Transparent)
                        ),
                        topLeft = Offset(0f, y),
                        size = Size(size.width, 3.dp.toPx())
                    )
                }
            }

            val stroke = 5.dp.toPx()
            val diameter = ringSize.toPx() - stroke
            val topLeft = Offset(
                (size.width - diameter) / 2f,
                size.height * 0.44f - diameter / 2f
            )
            drawArc(
                color = Color.White.copy(alpha = 0.14f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(stroke)
            )
            drawArc(
                color = accent,
                startAngle = -90f,
                sweepAngle = 360f * percent / 100f,
                useCenter = false,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(stroke, cap = StrokeCap.Round)
            )
        }

        val centerY = maxHeight * 0.44f
        Text(
            text = if (percent >= 100) "✓" else "$percent%",
            color = Color.White,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = centerY - 24.dp)
        )

        val stageIndex = when (stage) {
            MultiFrameStage.CAPTURE -> 0
            MultiFrameStage.ALIGN -> 1
            MultiFrameStage.MERGE -> 2
            MultiFrameStage.TONE -> 3
            MultiFrameStage.SAVE -> 4
        }
        val novaNames = listOf("GHI 8 KHUNG", "CĂN CHỈNH", "LOẠI BÓNG MA", "KHỬ NHIỄU", "PHỤC HỒI CHI TIẾT")
        val caption = if (nightShot) {
            if (capturing) "GIỮ YÊN MÁY · ĐANG GHI KHUNG" else "ĐANG GHÉP & GIẢM NHIỄU"
        } else {
            novaNames[stageIndex]
        }
        Text(
            text = caption,
            color = captionColor,
            fontSize = 10.5.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.7.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = centerY + ringSize / 2f + 8.dp)
        )

        if (!nightShot) {
            val chipShape = RoundedCornerShape(50)
            Row(
                Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = maxHeight * 0.69f),
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                novaNames.forEachIndexed { index, name ->
                    val done = index < stageIndex
                    val active = index == stageIndex
                    Box(
                        Modifier
                            .clip(chipShape)
                            .background(if (active) accent else Color.White.copy(alpha = 0.06f))
                            .border(
                                1.dp,
                                when {
                                    active -> accent
                                    done -> Color(0xFF2F8A85)
                                    else -> Color.White.copy(alpha = 0.2f)
                                },
                                chipShape
                            )
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = name,
                            color = when {
                                active -> Color(0xFF003333)
                                done -> accent
                                else -> Color.White.copy(alpha = 0.55f)
                            },
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }
            }
            val ticks = targetFrames.coerceIn(1, 8)
            val lit = if (stageIndex > 0) ticks else capturedFrames.coerceIn(0, ticks)
            Row(
                Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = maxHeight * 0.69f + 30.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                repeat(ticks) { index ->
                    val on = index < lit
                    Box(
                        Modifier
                            .width(34.dp.coerceAtMost(overlayMaxWidth / 12f))
                            .height(22.dp.coerceAtMost(overlayMaxWidth / 18f))
                            .offset(y = if (on) (-4).dp else 0.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(
                                if (on) Brush.verticalGradient(listOf(Color(0xFFBFFAF2), Color(0xFF4FD8CC)))
                                else Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.1f), Color.White.copy(alpha = 0.1f)))
                            )
                            .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(5.dp))
                    )
                }
            }
        }
    }
}