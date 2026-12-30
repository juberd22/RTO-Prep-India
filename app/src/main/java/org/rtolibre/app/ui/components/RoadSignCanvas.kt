package org.rtolibre.app.ui.components

import android.graphics.Paint
import android.graphics.Typeface
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import org.rtolibre.app.data.RoadSignId

private val SignRed = Color(0xFFD32F2F)
private val SignBlue = Color(0xFF1565C0)
private val SignGreen = Color(0xFF2E7D32)
private val SignYellow = Color(0xFFFBC02D)
private val SignBlack = Color(0xFF111111)
private val SignWhite = Color(0xFFFFFFFF)

private val sharedSignTextPaint: Paint = Paint().apply {
    textAlign = Paint.Align.CENTER
    typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    isAntiAlias = true
}

@Composable
fun RoadSignCanvas(
    signId: RoadSignId,
    modifier: Modifier = Modifier,
    size: Dp = 72.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val s = minOf(w, h)
        val cx = w / 2f
        val cy = h / 2f

        when (signId) {
            // ==================== MANDATORY (24) ====================
            RoadSignId.STOP -> drawStopSign(cx, cy, s)
            RoadSignId.GIVE_WAY -> drawGiveWaySign(cx, cy, s)
            RoadSignId.NO_ENTRY -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawRect(
                    color = SignRed,
                    topLeft = Offset(cx - s * 0.34f, cy - s * 0.08f),
                    size = Size(s * 0.68f, s * 0.16f)
                )
            }
            RoadSignId.ONE_WAY -> {
                drawBlueCircle(cx, cy, s)
                drawArrowUp(cx, cy, s * 0.56f, SignWhite, s * 0.08f)
            }
            RoadSignId.NO_PARKING -> {
                drawCircle(color = SignBlue, radius = s * 0.44f, center = Offset(cx, cy))
                drawCircle(color = SignRed, radius = s * 0.44f, center = Offset(cx, cy), style = Stroke(s * 0.09f))
                drawCenteredText("P", cx, cy + s * 0.15f, s * 0.44f, android.graphics.Color.WHITE)
                drawSlash(cx, cy, s * 0.31f, SignRed, s * 0.08f)
            }
            RoadSignId.NO_STOPPING -> {
                drawCircle(color = SignBlue, radius = s * 0.44f, center = Offset(cx, cy))
                drawCircle(color = SignRed, radius = s * 0.44f, center = Offset(cx, cy), style = Stroke(s * 0.09f))
                drawSlash(cx, cy, s * 0.31f, SignRed, s * 0.08f)
                drawBackSlash(cx, cy, s * 0.31f, SignRed, s * 0.08f)
            }
            RoadSignId.NO_LEFT_TURN -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawTurnArrow(cx, cy, s, left = true, SignBlack)
                drawSlash(cx, cy, s * 0.32f, SignRed, s * 0.075f)
            }
            RoadSignId.NO_RIGHT_TURN -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawTurnArrow(cx, cy, s, left = false, SignBlack)
                drawSlash(cx, cy, s * 0.32f, SignRed, s * 0.075f)
            }
            RoadSignId.NO_U_TURN -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawUTurnArrow(cx, cy, s, SignBlack)
                drawSlash(cx, cy, s * 0.32f, SignRed, s * 0.075f)
            }
            RoadSignId.NO_OVERTAKING -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawRoundRect(
                    color = SignBlack,
                    topLeft = Offset(cx + s * 0.04f, cy - s * 0.14f),
                    size = Size(s * 0.18f, s * 0.28f),
                    cornerRadius = CornerRadius(s * 0.04f)
                )
                drawRoundRect(
                    color = SignRed,
                    topLeft = Offset(cx - s * 0.22f, cy - s * 0.14f),
                    size = Size(s * 0.18f, s * 0.28f),
                    cornerRadius = CornerRadius(s * 0.04f)
                )
                drawSlash(cx, cy, s * 0.32f, SignRed, s * 0.075f)
            }
            RoadSignId.NO_HORN -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawHornIcon(cx, cy, s, SignBlack)
                drawSlash(cx, cy, s * 0.32f, SignRed, s * 0.075f)
            }
            RoadSignId.SPEED_LIMIT_30 -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawCenteredText("30", cx, cy + s * 0.13f, s * 0.38f, android.graphics.Color.BLACK)
            }
            RoadSignId.SPEED_LIMIT_50 -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawCenteredText("50", cx, cy + s * 0.13f, s * 0.38f, android.graphics.Color.BLACK)
            }
            RoadSignId.SPEED_LIMIT_60 -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawCenteredText("60", cx, cy + s * 0.13f, s * 0.38f, android.graphics.Color.BLACK)
            }
            RoadSignId.COMPULSORY_STRAIGHT -> {
                drawBlueCircle(cx, cy, s)
                drawArrowUp(cx, cy, s * 0.56f, SignWhite, s * 0.08f)
            }
            RoadSignId.COMPULSORY_LEFT -> {
                drawBlueCircle(cx, cy, s)
                drawTurnArrow(cx, cy, s, left = true, SignWhite)
            }
            RoadSignId.COMPULSORY_RIGHT -> {
                drawBlueCircle(cx, cy, s)
                drawTurnArrow(cx, cy, s, left = false, SignWhite)
            }
            RoadSignId.COMPULSORY_KEEP_LEFT -> {
                drawBlueCircle(cx, cy, s)
                drawDiagonalArrowDown(cx, cy, s, left = true, SignWhite)
            }
            RoadSignId.COMPULSORY_KEEP_RIGHT -> {
                drawBlueCircle(cx, cy, s)
                drawDiagonalArrowDown(cx, cy, s, left = false, SignWhite)
            }
            RoadSignId.COMPULSORY_AHEAD_OR_LEFT -> {
                drawBlueCircle(cx, cy, s)
                drawArrowUp(cx + s * 0.08f, cy, s * 0.52f, SignWhite, s * 0.07f)
                drawLine(SignWhite, Offset(cx + s * 0.08f, cy + s * 0.06f), Offset(cx - s * 0.18f, cy + s * 0.06f), strokeWidth = s * 0.07f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx - s * 0.18f, cy + s * 0.06f), Offset(cx - s * 0.09f, cy - s * 0.03f), strokeWidth = s * 0.065f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx - s * 0.18f, cy + s * 0.06f), Offset(cx - s * 0.09f, cy + s * 0.15f), strokeWidth = s * 0.065f, cap = StrokeCap.Round)
            }
            RoadSignId.COMPULSORY_AHEAD_OR_RIGHT -> {
                drawBlueCircle(cx, cy, s)
                drawArrowUp(cx - s * 0.08f, cy, s * 0.52f, SignWhite, s * 0.07f)
                drawLine(SignWhite, Offset(cx - s * 0.08f, cy + s * 0.06f), Offset(cx + s * 0.18f, cy + s * 0.06f), strokeWidth = s * 0.07f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx + s * 0.18f, cy + s * 0.06f), Offset(cx + s * 0.09f, cy - s * 0.03f), strokeWidth = s * 0.065f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx + s * 0.18f, cy + s * 0.06f), Offset(cx + s * 0.09f, cy + s * 0.15f), strokeWidth = s * 0.065f, cap = StrokeCap.Round)
            }
            RoadSignId.COMPULSORY_HORN -> {
                drawBlueCircle(cx, cy, s)
                drawHornIcon(cx, cy, s, SignWhite)
            }
            RoadSignId.RESTRICTION_ENDS -> {
                drawCircle(color = SignWhite, radius = s * 0.44f, center = Offset(cx, cy))
                drawCircle(color = SignBlack, radius = s * 0.44f, center = Offset(cx, cy), style = Stroke(s * 0.05f))
                drawBackSlash(cx, cy, s * 0.30f, SignBlack, s * 0.11f)
            }
            RoadSignId.PEDESTRIANS_PROHIBITED -> {
                drawMandatoryRedCircle(cx, cy, s)
                drawPersonIcon(cx, cy - s * 0.02f, s * 0.9f, SignBlack)
                drawSlash(cx, cy, s * 0.32f, SignRed, s * 0.075f)
            }

            // ==================== CAUTIONARY (25) ====================
            RoadSignId.LEFT_HAND_CURVE -> {
                drawWarningTriangle(cx, cy, s)
                drawCurveArrow(cx, cy, s, left = true)
            }
            RoadSignId.RIGHT_HAND_CURVE -> {
                drawWarningTriangle(cx, cy, s)
                drawCurveArrow(cx, cy, s, left = false)
            }
            RoadSignId.LEFT_HAIRPIN_BEND -> {
                drawWarningTriangle(cx, cy, s)
                drawHairpinArrow(cx, cy, s, left = true)
            }
            RoadSignId.RIGHT_HAIRPIN_BEND -> {
                drawWarningTriangle(cx, cy, s)
                drawHairpinArrow(cx, cy, s, left = false)
            }
            RoadSignId.LEFT_REVERSE_BEND -> {
                drawWarningTriangle(cx, cy, s)
                drawReverseBendArrow(cx, cy, s, leftFirst = true)
            }
            RoadSignId.RIGHT_REVERSE_BEND -> {
                drawWarningTriangle(cx, cy, s)
                drawReverseBendArrow(cx, cy, s, leftFirst = false)
            }
            RoadSignId.STEEP_ASCENT -> {
                drawWarningTriangle(cx, cy, s)
                val slope = Path().apply {
                    moveTo(cx - s * 0.24f, cy + s * 0.24f)
                    lineTo(cx + s * 0.24f, cy + s * 0.24f)
                    lineTo(cx + s * 0.24f, cy + s * 0.00f)
                    close()
                }
                drawPath(slope, SignBlack)
            }
            RoadSignId.STEEP_DESCENT -> {
                drawWarningTriangle(cx, cy, s)
                val slope = Path().apply {
                    moveTo(cx - s * 0.24f, cy + s * 0.24f)
                    lineTo(cx + s * 0.24f, cy + s * 0.24f)
                    lineTo(cx - s * 0.24f, cy + s * 0.00f)
                    close()
                }
                drawPath(slope, SignBlack)
            }
            RoadSignId.NARROW_ROAD -> {
                drawWarningTriangle(cx, cy, s)
                val p = Path().apply {
                    moveTo(cx - s * 0.14f, cy + s * 0.28f)
                    lineTo(cx - s * 0.14f, cy + s * 0.09f)
                    lineTo(cx - s * 0.07f, cy - s * 0.02f)
                    lineTo(cx - s * 0.07f, cy - s * 0.14f)
                }
                val p2 = Path().apply {
                    moveTo(cx + s * 0.14f, cy + s * 0.28f)
                    lineTo(cx + s * 0.14f, cy + s * 0.09f)
                    lineTo(cx + s * 0.07f, cy - s * 0.02f)
                    lineTo(cx + s * 0.07f, cy - s * 0.14f)
                }
                drawPath(p, SignBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round))
                drawPath(p2, SignBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round))
            }
            RoadSignId.ROAD_WIDENS -> {
                drawWarningTriangle(cx, cy, s)
                val p = Path().apply {
                    moveTo(cx - s * 0.07f, cy + s * 0.28f)
                    lineTo(cx - s * 0.07f, cy + s * 0.09f)
                    lineTo(cx - s * 0.15f, cy - s * 0.02f)
                    lineTo(cx - s * 0.15f, cy - s * 0.14f)
                }
                val p2 = Path().apply {
                    moveTo(cx + s * 0.07f, cy + s * 0.28f)
                    lineTo(cx + s * 0.07f, cy + s * 0.09f)
                    lineTo(cx + s * 0.15f, cy - s * 0.02f)
                    lineTo(cx + s * 0.15f, cy - s * 0.14f)
                }
                drawPath(p, SignBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round))
                drawPath(p2, SignBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round))
            }
            RoadSignId.NARROW_BRIDGE -> {
                drawWarningTriangle(cx, cy, s)
                val p = Path().apply {
                    moveTo(cx - s * 0.16f, cy + s * 0.27f)
                    lineTo(cx - s * 0.08f, cy + s * 0.14f)
                    lineTo(cx - s * 0.08f, cy - s * 0.02f)
                    lineTo(cx - s * 0.16f, cy - s * 0.13f)
                }
                val p2 = Path().apply {
                    moveTo(cx + s * 0.16f, cy + s * 0.27f)
                    lineTo(cx + s * 0.08f, cy + s * 0.14f)
                    lineTo(cx + s * 0.08f, cy - s * 0.02f)
                    lineTo(cx + s * 0.16f, cy - s * 0.13f)
                }
                drawPath(p, SignBlack, style = Stroke(s * 0.05f, cap = StrokeCap.Round))
                drawPath(p2, SignBlack, style = Stroke(s * 0.05f, cap = StrokeCap.Round))
            }
            RoadSignId.CROSS_ROAD -> {
                drawWarningTriangle(cx, cy, s)
                drawLine(SignBlack, Offset(cx, cy - s * 0.12f), Offset(cx, cy + s * 0.26f), strokeWidth = s * 0.07f)
                drawLine(SignBlack, Offset(cx - s * 0.19f, cy + s * 0.07f), Offset(cx + s * 0.19f, cy + s * 0.07f), strokeWidth = s * 0.07f)
            }
            RoadSignId.T_INTERSECTION -> {
                drawWarningTriangle(cx, cy, s)
                drawLine(SignBlack, Offset(cx, cy + s * 0.06f), Offset(cx, cy + s * 0.26f), strokeWidth = s * 0.07f)
                drawLine(SignBlack, Offset(cx - s * 0.20f, cy + s * 0.06f), Offset(cx + s * 0.20f, cy + s * 0.06f), strokeWidth = s * 0.07f)
            }
            RoadSignId.Y_INTERSECTION -> {
                drawWarningTriangle(cx, cy, s)
                drawLine(SignBlack, Offset(cx, cy + s * 0.08f), Offset(cx, cy + s * 0.27f), strokeWidth = s * 0.065f)
                drawLine(SignBlack, Offset(cx, cy + s * 0.08f), Offset(cx - s * 0.15f, cy - s * 0.08f), strokeWidth = s * 0.065f, cap = StrokeCap.Round)
                drawLine(SignBlack, Offset(cx, cy + s * 0.08f), Offset(cx + s * 0.15f, cy - s * 0.08f), strokeWidth = s * 0.065f, cap = StrokeCap.Round)
            }
            RoadSignId.SIDE_ROAD_LEFT -> {
                drawWarningTriangle(cx, cy, s)
                drawLine(SignBlack, Offset(cx + s * 0.06f, cy - s * 0.12f), Offset(cx + s * 0.06f, cy + s * 0.27f), strokeWidth = s * 0.065f)
                drawLine(SignBlack, Offset(cx + s * 0.06f, cy + s * 0.09f), Offset(cx - s * 0.14f, cy + s * 0.09f), strokeWidth = s * 0.065f)
            }
            RoadSignId.SIDE_ROAD_RIGHT -> {
                drawWarningTriangle(cx, cy, s)
                drawLine(SignBlack, Offset(cx - s * 0.06f, cy - s * 0.12f), Offset(cx - s * 0.06f, cy + s * 0.27f), strokeWidth = s * 0.065f)
                drawLine(SignBlack, Offset(cx - s * 0.06f, cy + s * 0.09f), Offset(cx + s * 0.14f, cy + s * 0.09f), strokeWidth = s * 0.065f)
            }
            RoadSignId.PEDESTRIAN_CROSSING -> {
                drawWarningTriangle(cx, cy, s)
                for (i in -2..2) {
                    val x = cx + i * s * 0.09f
                    drawLine(
                        color = SignBlack,
                        start = Offset(x, cy + s * 0.22f),
                        end = Offset(x, cy + s * 0.31f),
                        strokeWidth = s * 0.045f,
                        cap = StrokeCap.Round
                    )
                }
                drawCircle(SignBlack, radius = s * 0.045f, center = Offset(cx, cy - s * 0.05f))
                drawLine(SignBlack, Offset(cx, cy), Offset(cx, cy + s * 0.12f), strokeWidth = s * 0.045f, cap = StrokeCap.Round)
                drawLine(SignBlack, Offset(cx, cy + s * 0.12f), Offset(cx - s * 0.07f, cy + s * 0.20f), strokeWidth = s * 0.04f, cap = StrokeCap.Round)
                drawLine(SignBlack, Offset(cx, cy + s * 0.12f), Offset(cx + s * 0.07f, cy + s * 0.20f), strokeWidth = s * 0.04f, cap = StrokeCap.Round)
            }
            RoadSignId.SCHOOL_AHEAD -> {
                drawWarningTriangle(cx, cy, s)
                drawCircle(SignBlack, radius = s * 0.04f, center = Offset(cx - s * 0.07f, cy - s * 0.02f))
                drawLine(SignBlack, Offset(cx - s * 0.07f, cy + s * 0.02f), Offset(cx - s * 0.07f, cy + s * 0.22f), strokeWidth = s * 0.045f, cap = StrokeCap.Round)
                drawCircle(SignBlack, radius = s * 0.032f, center = Offset(cx + s * 0.08f, cy + s * 0.05f))
                drawLine(SignBlack, Offset(cx + s * 0.08f, cy + s * 0.08f), Offset(cx + s * 0.08f, cy + s * 0.22f), strokeWidth = s * 0.04f, cap = StrokeCap.Round)
                drawLine(SignBlack, Offset(cx - s * 0.07f, cy + s * 0.10f), Offset(cx + s * 0.08f, cy + s * 0.13f), strokeWidth = s * 0.03f, cap = StrokeCap.Round)
            }
            RoadSignId.MEN_AT_WORK -> {
                drawWarningTriangle(cx, cy, s)
                drawCircle(SignBlack, radius = s * 0.045f, center = Offset(cx - s * 0.04f, cy - s * 0.02f))
                drawLine(SignBlack, Offset(cx - s * 0.04f, cy + s * 0.03f), Offset(cx - s * 0.04f, cy + s * 0.20f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
                drawLine(SignBlack, Offset(cx - s * 0.02f, cy + s * 0.06f), Offset(cx + s * 0.14f, cy + s * 0.22f), strokeWidth = s * 0.035f, cap = StrokeCap.Round)
                val mound = Path().apply {
                    moveTo(cx + s * 0.02f, cy + s * 0.28f)
                    lineTo(cx + s * 0.14f, cy + s * 0.16f)
                    lineTo(cx + s * 0.24f, cy + s * 0.28f)
                    close()
                }
                drawPath(mound, SignBlack)
            }
            RoadSignId.SPEED_BREAKER -> {
                drawWarningTriangle(cx, cy, s)
                val hump = Path().apply {
                    moveTo(cx - s * 0.24f, cy + s * 0.24f)
                    lineTo(cx - s * 0.12f, cy + s * 0.24f)
                    cubicTo(cx - s * 0.05f, cy + s * 0.06f, cx + s * 0.05f, cy + s * 0.06f, cx + s * 0.12f, cy + s * 0.24f)
                    lineTo(cx + s * 0.24f, cy + s * 0.24f)
                }
                drawPath(hump, SignBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round, join = StrokeJoin.Round))
            }
            RoadSignId.ROUNDABOUT -> {
                drawWarningTriangle(cx, cy, s)
                drawCircle(
                    color = SignBlack,
                    radius = s * 0.13f,
                    center = Offset(cx, cy + s * 0.11f),
                    style = Stroke(s * 0.05f)
                )
            }
            RoadSignId.SLIPPERY_ROAD -> {
                drawWarningTriangle(cx, cy, s)
                val skid1 = Path().apply {
                    moveTo(cx - s * 0.08f, cy - s * 0.04f)
                    cubicTo(cx - s * 0.16f, cy + s * 0.06f, cx + s * 0.02f, cy + s * 0.14f, cx - s * 0.10f, cy + s * 0.26f)
                }
                val skid2 = Path().apply {
                    moveTo(cx + s * 0.08f, cy - s * 0.04f)
                    cubicTo(cx, cy + s * 0.06f, cx + s * 0.18f, cy + s * 0.14f, cx + s * 0.06f, cy + s * 0.26f)
                }
                drawPath(skid1, SignBlack, style = Stroke(s * 0.045f, cap = StrokeCap.Round))
                drawPath(skid2, SignBlack, style = Stroke(s * 0.045f, cap = StrokeCap.Round))
            }
            RoadSignId.TRAFFIC_SIGNALS_AHEAD -> {
                drawWarningTriangle(cx, cy, s)
                drawRoundRect(
                    color = SignBlack,
                    topLeft = Offset(cx - s * 0.09f, cy - s * 0.12f),
                    size = Size(s * 0.18f, s * 0.39f),
                    cornerRadius = CornerRadius(s * 0.04f)
                )
                drawCircle(SignRed, radius = s * 0.042f, center = Offset(cx, cy - s * 0.03f))
                drawCircle(SignYellow, radius = s * 0.042f, center = Offset(cx, cy + s * 0.075f))
                drawCircle(SignGreen, radius = s * 0.042f, center = Offset(cx, cy + s * 0.18f))
            }
            RoadSignId.FALLING_ROCKS -> {
                drawWarningTriangle(cx, cy, s)
                val cliff = Path().apply {
                    moveTo(cx - s * 0.24f, cy + s * 0.26f)
                    lineTo(cx - s * 0.06f, cy - s * 0.08f)
                    lineTo(cx - s * 0.06f, cy + s * 0.26f)
                    close()
                }
                drawPath(cliff, SignBlack)
                drawCircle(SignBlack, radius = s * 0.04f, center = Offset(cx + s * 0.06f, cy + s * 0.05f))
                drawCircle(SignBlack, radius = s * 0.035f, center = Offset(cx + s * 0.14f, cy + s * 0.17f))
                drawCircle(SignBlack, radius = s * 0.028f, center = Offset(cx + s * 0.04f, cy + s * 0.21f))
            }
            RoadSignId.CATTLE_CROSSING -> {
                drawWarningTriangle(cx, cy, s)
                // Simplified cattle silhouette
                drawRoundRect(
                    color = SignBlack,
                    topLeft = Offset(cx - s * 0.16f, cy + s * 0.05f),
                    size = Size(s * 0.28f, s * 0.12f),
                    cornerRadius = CornerRadius(s * 0.04f)
                )
                drawCircle(SignBlack, radius = s * 0.05f, center = Offset(cx + s * 0.15f, cy + s * 0.05f))
                drawLine(SignBlack, Offset(cx - s * 0.12f, cy + s * 0.16f), Offset(cx - s * 0.12f, cy + s * 0.26f), strokeWidth = s * 0.04f)
                drawLine(SignBlack, Offset(cx + s * 0.08f, cy + s * 0.16f), Offset(cx + s * 0.08f, cy + s * 0.26f), strokeWidth = s * 0.04f)
            }

            // ==================== INFORMATORY (11) ====================
            RoadSignId.HOSPITAL -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                drawCenteredText("H", cx, cy + s * 0.16f, s * 0.42f, android.graphics.Color.WHITE)
                drawRect(color = SignRed, topLeft = Offset(cx + s * 0.15f, cy - s * 0.30f), size = Size(s * 0.18f, s * 0.06f))
                drawRect(color = SignRed, topLeft = Offset(cx + s * 0.21f, cy - s * 0.36f), size = Size(s * 0.06f, s * 0.18f))
            }
            RoadSignId.PETROL_PUMP -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                drawRoundRect(
                    color = SignWhite,
                    topLeft = Offset(cx - s * 0.20f, cy - s * 0.22f),
                    size = Size(s * 0.32f, s * 0.48f),
                    cornerRadius = CornerRadius(s * 0.04f)
                )
                drawRect(
                    color = SignBlue,
                    topLeft = Offset(cx - s * 0.14f, cy - s * 0.15f),
                    size = Size(s * 0.20f, s * 0.14f)
                )
                drawLine(SignWhite, Offset(cx + s * 0.12f, cy - s * 0.06f), Offset(cx + s * 0.22f, cy + s * 0.04f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx + s * 0.22f, cy + s * 0.04f), Offset(cx + s * 0.22f, cy + s * 0.22f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
            }
            RoadSignId.PARKING -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                drawCenteredText("P", cx, cy + s * 0.18f, s * 0.50f, android.graphics.Color.WHITE)
            }
            RoadSignId.FIRST_AID -> {
                drawInfoBoard(cx, cy, s, SignGreen)
                drawRect(color = SignWhite, topLeft = Offset(cx - s * 0.24f, cy - s * 0.08f), size = Size(s * 0.48f, s * 0.16f))
                drawRect(color = SignWhite, topLeft = Offset(cx - s * 0.08f, cy - s * 0.24f), size = Size(s * 0.16f, s * 0.48f))
            }
            RoadSignId.NO_THROUGH_ROAD -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                drawRect(color = SignWhite, topLeft = Offset(cx - s * 0.07f, cy - s * 0.06f), size = Size(s * 0.14f, s * 0.36f))
                drawRect(color = SignRed, topLeft = Offset(cx - s * 0.22f, cy - s * 0.22f), size = Size(s * 0.44f, s * 0.16f))
            }
            RoadSignId.EATING_PLACE -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                // Fork
                drawLine(SignWhite, Offset(cx - s * 0.14f, cy - s * 0.22f), Offset(cx - s * 0.14f, cy + s * 0.26f), strokeWidth = s * 0.055f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx - s * 0.20f, cy - s * 0.22f), Offset(cx - s * 0.20f, cy - s * 0.04f), strokeWidth = s * 0.035f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx - s * 0.08f, cy - s * 0.22f), Offset(cx - s * 0.08f, cy - s * 0.04f), strokeWidth = s * 0.035f, cap = StrokeCap.Round)
                // Spoon
                drawLine(SignWhite, Offset(cx + s * 0.14f, cy - s * 0.02f), Offset(cx + s * 0.14f, cy + s * 0.26f), strokeWidth = s * 0.055f, cap = StrokeCap.Round)
                drawOval(SignWhite, topLeft = Offset(cx + s * 0.06f, cy - s * 0.24f), size = Size(s * 0.16f, s * 0.22f))
            }
            RoadSignId.LIGHT_REFRESHMENT -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                drawRoundRect(
                    color = SignWhite,
                    topLeft = Offset(cx - s * 0.18f, cy - s * 0.06f),
                    size = Size(s * 0.30f, s * 0.24f),
                    cornerRadius = CornerRadius(s * 0.06f)
                )
                drawCircle(SignWhite, radius = s * 0.08f, center = Offset(cx + s * 0.14f, cy + s * 0.06f), style = Stroke(s * 0.04f))
                drawLine(SignWhite, Offset(cx - s * 0.22f, cy + s * 0.22f), Offset(cx + s * 0.16f, cy + s * 0.22f), strokeWidth = s * 0.045f, cap = StrokeCap.Round)
            }
            RoadSignId.RESTING_PLACE -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                drawLine(SignWhite, Offset(cx - s * 0.24f, cy - s * 0.06f), Offset(cx - s * 0.24f, cy + s * 0.22f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx - s * 0.24f, cy + s * 0.12f), Offset(cx + s * 0.24f, cy + s * 0.12f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
                drawLine(SignWhite, Offset(cx + s * 0.24f, cy + s * 0.04f), Offset(cx + s * 0.24f, cy + s * 0.22f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
                drawCircle(SignWhite, radius = s * 0.065f, center = Offset(cx - s * 0.13f, cy - s * 0.01f))
                drawRoundRect(color = SignWhite, topLeft = Offset(cx - s * 0.03f, cy - s * 0.02f), size = Size(s * 0.24f, s * 0.10f), cornerRadius = CornerRadius(s * 0.03f))
            }
            RoadSignId.TELEPHONE -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                val handset = Path().apply {
                    moveTo(cx - s * 0.18f, cy + s * 0.18f)
                    cubicTo(cx - s * 0.26f, cy - s * 0.08f, cx - s * 0.02f, cy - s * 0.26f, cx + s * 0.20f, cy - s * 0.18f)
                }
                drawPath(handset, SignWhite, style = Stroke(s * 0.11f, cap = StrokeCap.Round))
            }
            RoadSignId.PARKING_SCOOTER -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                drawCenteredText("P", cx, cy + s * 0.04f, s * 0.34f, android.graphics.Color.WHITE)
                drawCenteredText("2W", cx, cy + s * 0.30f, s * 0.20f, android.graphics.Color.WHITE)
            }
            RoadSignId.PARKING_CYCLE -> {
                drawInfoBoard(cx, cy, s, SignBlue)
                drawCenteredText("P", cx, cy - s * 0.02f, s * 0.30f, android.graphics.Color.WHITE)
                drawCircle(SignWhite, radius = s * 0.08f, center = Offset(cx - s * 0.13f, cy + s * 0.20f), style = Stroke(s * 0.035f))
                drawCircle(SignWhite, radius = s * 0.08f, center = Offset(cx + s * 0.13f, cy + s * 0.20f), style = Stroke(s * 0.035f))
                drawLine(SignWhite, Offset(cx - s * 0.13f, cy + s * 0.20f), Offset(cx, cy + s * 0.08f), strokeWidth = s * 0.03f)
                drawLine(SignWhite, Offset(cx, cy + s * 0.08f), Offset(cx + s * 0.13f, cy + s * 0.20f), strokeWidth = s * 0.03f)
            }
            else -> drawExtraRoadSign(signId, cx, cy, s)
        }
    }
}

private fun DrawScope.drawStopSign(cx: Float, cy: Float, s: Float) {
    val r = s * 0.46f
    val path = Path()
    for (i in 0 until 8) {
        val angle = (i * 45.0 + 22.5) * PI / 180.0
        val x = cx + (r * cos(angle)).toFloat()
        val y = cy + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path, SignRed)
    drawPath(path, SignWhite, style = Stroke(s * 0.035f))
    drawCenteredText("STOP", cx, cy + s * 0.09f, s * 0.25f, android.graphics.Color.WHITE)
}

private fun DrawScope.drawGiveWaySign(cx: Float, cy: Float, s: Float) {
    val path = Path().apply {
        moveTo(cx - s * 0.44f, cy - s * 0.34f)
        lineTo(cx + s * 0.44f, cy - s * 0.34f)
        lineTo(cx, cy + s * 0.42f)
        close()
    }
    drawPath(path, SignWhite)
    drawPath(path, SignRed, style = Stroke(s * 0.09f, join = StrokeJoin.Round))
}

private fun DrawScope.drawMandatoryRedCircle(cx: Float, cy: Float, s: Float) {
    drawCircle(color = SignWhite, radius = s * 0.44f, center = Offset(cx, cy))
    drawCircle(color = SignRed, radius = s * 0.44f, center = Offset(cx, cy), style = Stroke(s * 0.09f))
}

private fun DrawScope.drawBlueCircle(cx: Float, cy: Float, s: Float) {
    drawCircle(color = SignBlue, radius = s * 0.45f, center = Offset(cx, cy))
    drawCircle(color = SignWhite, radius = s * 0.45f, center = Offset(cx, cy), style = Stroke(s * 0.025f))
}

private fun DrawScope.drawWarningTriangle(cx: Float, cy: Float, s: Float) {
    val path = Path().apply {
        moveTo(cx, cy - s * 0.42f)
        lineTo(cx + s * 0.44f, cy + s * 0.36f)
        lineTo(cx - s * 0.44f, cy + s * 0.36f)
        close()
    }
    drawPath(path, SignWhite)
    drawPath(path, SignRed, style = Stroke(s * 0.085f, join = StrokeJoin.Round))
}

private fun DrawScope.drawInfoBoard(cx: Float, cy: Float, s: Float, bg: Color) {
    drawRoundRect(
        color = bg,
        topLeft = Offset(cx - s * 0.42f, cy - s * 0.44f),
        size = Size(s * 0.84f, s * 0.88f),
        cornerRadius = CornerRadius(s * 0.08f)
    )
    drawRoundRect(
        color = SignWhite,
        topLeft = Offset(cx - s * 0.38f, cy - s * 0.40f),
        size = Size(s * 0.76f, s * 0.80f),
        cornerRadius = CornerRadius(s * 0.06f),
        style = Stroke(s * 0.025f)
    )
}

private fun DrawScope.drawSlash(cx: Float, cy: Float, r: Float, color: Color, stroke: Float) {
    drawLine(color, Offset(cx - r, cy - r), Offset(cx + r, cy + r), strokeWidth = stroke)
}

private fun DrawScope.drawBackSlash(cx: Float, cy: Float, r: Float, color: Color, stroke: Float) {
    drawLine(color, Offset(cx + r, cy - r), Offset(cx - r, cy + r), strokeWidth = stroke)
}

private fun DrawScope.drawArrowUp(cx: Float, cy: Float, length: Float, color: Color, stroke: Float) {
    val top = cy - length / 2f
    val bottom = cy + length / 2f
    drawLine(color, Offset(cx, bottom), Offset(cx, top), strokeWidth = stroke, cap = StrokeCap.Round)
    drawLine(color, Offset(cx, top), Offset(cx - length * 0.25f, top + length * 0.28f), strokeWidth = stroke, cap = StrokeCap.Round)
    drawLine(color, Offset(cx, top), Offset(cx + length * 0.25f, top + length * 0.28f), strokeWidth = stroke, cap = StrokeCap.Round)
}

private fun DrawScope.drawDiagonalArrowDown(cx: Float, cy: Float, s: Float, left: Boolean, color: Color) {
    val dir = if (left) -1f else 1f
    val start = Offset(cx - dir * s * 0.16f, cy - s * 0.18f)
    val end = Offset(cx + dir * s * 0.18f, cy + s * 0.18f)
    drawLine(color, start, end, strokeWidth = s * 0.08f, cap = StrokeCap.Round)
    drawLine(color, end, Offset(end.x - dir * s * 0.16f, end.y), strokeWidth = s * 0.075f, cap = StrokeCap.Round)
    drawLine(color, end, Offset(end.x, end.y - s * 0.16f), strokeWidth = s * 0.075f, cap = StrokeCap.Round)
}

private fun DrawScope.drawTurnArrow(cx: Float, cy: Float, s: Float, left: Boolean, color: Color) {
    val dir = if (left) -1f else 1f
    val path = Path().apply {
        moveTo(cx - dir * s * 0.08f, cy + s * 0.24f)
        lineTo(cx - dir * s * 0.08f, cy - s * 0.08f)
        lineTo(cx + dir * s * 0.18f, cy - s * 0.08f)
    }
    drawPath(path, color, style = Stroke(s * 0.075f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawLine(color, Offset(cx + dir * s * 0.18f, cy - s * 0.08f), Offset(cx + dir * s * 0.08f, cy - s * 0.20f), strokeWidth = s * 0.075f, cap = StrokeCap.Round)
    drawLine(color, Offset(cx + dir * s * 0.18f, cy - s * 0.08f), Offset(cx + dir * s * 0.08f, cy + s * 0.04f), strokeWidth = s * 0.075f, cap = StrokeCap.Round)
}

private fun DrawScope.drawUTurnArrow(cx: Float, cy: Float, s: Float, color: Color) {
    val path = Path().apply {
        moveTo(cx + s * 0.12f, cy + s * 0.24f)
        lineTo(cx + s * 0.12f, cy - s * 0.08f)
        cubicTo(cx + s * 0.12f, cy - s * 0.26f, cx - s * 0.12f, cy - s * 0.26f, cx - s * 0.12f, cy - s * 0.08f)
        lineTo(cx - s * 0.12f, cy + s * 0.16f)
    }
    drawPath(path, color, style = Stroke(s * 0.07f, cap = StrokeCap.Round))
    drawLine(color, Offset(cx - s * 0.12f, cy + s * 0.16f), Offset(cx - s * 0.22f, cy + s * 0.04f), strokeWidth = s * 0.07f, cap = StrokeCap.Round)
    drawLine(color, Offset(cx - s * 0.12f, cy + s * 0.16f), Offset(cx - s * 0.02f, cy + s * 0.04f), strokeWidth = s * 0.07f, cap = StrokeCap.Round)
}

private fun DrawScope.drawCurveArrow(cx: Float, cy: Float, s: Float, left: Boolean) {
    val dir = if (left) -1f else 1f
    val path = Path().apply {
        moveTo(cx - dir * s * 0.06f, cy + s * 0.26f)
        lineTo(cx - dir * s * 0.06f, cy + s * 0.08f)
        quadraticTo(cx - dir * s * 0.06f, cy - s * 0.04f, cx + dir * s * 0.12f, cy - s * 0.04f)
    }
    drawPath(path, SignBlack, style = Stroke(s * 0.065f, cap = StrokeCap.Round))
    drawLine(SignBlack, Offset(cx + dir * s * 0.12f, cy - s * 0.04f), Offset(cx + dir * s * 0.03f, cy - s * 0.13f), strokeWidth = s * 0.06f, cap = StrokeCap.Round)
    drawLine(SignBlack, Offset(cx + dir * s * 0.12f, cy - s * 0.04f), Offset(cx + dir * s * 0.03f, cy + s * 0.05f), strokeWidth = s * 0.06f, cap = StrokeCap.Round)
}

private fun DrawScope.drawHairpinArrow(cx: Float, cy: Float, s: Float, left: Boolean) {
    val dir = if (left) -1f else 1f
    val path = Path().apply {
        moveTo(cx - dir * s * 0.10f, cy + s * 0.26f)
        lineTo(cx - dir * s * 0.10f, cy - s * 0.01f)
        cubicTo(cx - dir * s * 0.10f, cy - s * 0.15f, cx + dir * s * 0.10f, cy - s * 0.15f, cx + dir * s * 0.10f, cy - s * 0.01f)
        lineTo(cx + dir * s * 0.10f, cy + s * 0.20f)
    }
    drawPath(path, SignBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round))
    drawLine(SignBlack, Offset(cx + dir * s * 0.10f, cy + s * 0.20f), Offset(cx + dir * s * 0.02f, cy + s * 0.11f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
    drawLine(SignBlack, Offset(cx + dir * s * 0.10f, cy + s * 0.20f), Offset(cx + dir * s * 0.18f, cy + s * 0.11f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
}

private fun DrawScope.drawReverseBendArrow(cx: Float, cy: Float, s: Float, leftFirst: Boolean) {
    val dir = if (leftFirst) -1f else 1f
    val path = Path().apply {
        moveTo(cx - dir * s * 0.08f, cy + s * 0.26f)
        lineTo(cx - dir * s * 0.08f, cy + s * 0.14f)
        lineTo(cx + dir * s * 0.08f, cy + s * 0.02f)
        lineTo(cx + dir * s * 0.08f, cy - s * 0.11f)
    }
    drawPath(path, SignBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawLine(SignBlack, Offset(cx + dir * s * 0.08f, cy - s * 0.11f), Offset(cx + dir * s * 0.00f, cy - s * 0.03f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
    drawLine(SignBlack, Offset(cx + dir * s * 0.08f, cy - s * 0.11f), Offset(cx + dir * s * 0.16f, cy - s * 0.03f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
}

private fun DrawScope.drawHornIcon(cx: Float, cy: Float, s: Float, color: Color) {
    val bell = Path().apply {
        moveTo(cx - s * 0.16f, cy + s * 0.04f)
        lineTo(cx + s * 0.06f, cy - s * 0.08f)
        lineTo(cx + s * 0.20f, cy - s * 0.16f)
        lineTo(cx + s * 0.20f, cy + s * 0.12f)
        lineTo(cx + s * 0.06f, cy + s * 0.04f)
        lineTo(cx - s * 0.16f, cy + s * 0.04f)
        close()
    }
    drawPath(bell, color)
    drawCircle(color, radius = s * 0.07f, center = Offset(cx - s * 0.17f, cy + s * 0.05f))
}

private fun DrawScope.drawPersonIcon(cx: Float, cy: Float, s: Float, color: Color) {
    drawCircle(color, radius = s * 0.055f, center = Offset(cx, cy - s * 0.16f))
    drawLine(color, Offset(cx, cy - s * 0.09f), Offset(cx, cy + s * 0.08f), strokeWidth = s * 0.055f, cap = StrokeCap.Round)
    drawLine(color, Offset(cx - s * 0.10f, cy + s * 0.02f), Offset(cx + s * 0.10f, cy - s * 0.04f), strokeWidth = s * 0.045f, cap = StrokeCap.Round)
    drawLine(color, Offset(cx, cy + s * 0.08f), Offset(cx - s * 0.09f, cy + s * 0.23f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
    drawLine(color, Offset(cx, cy + s * 0.08f), Offset(cx + s * 0.09f, cy + s * 0.23f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
}

private fun DrawScope.drawCenteredText(
    text: String,
    cx: Float,
    baselineY: Float,
    textSizePx: Float,
    color: Int
) {
    val paint = sharedSignTextPaint
    paint.color = color
    paint.textSize = textSizePx
    drawContext.canvas.nativeCanvas.drawText(text, cx, baselineY, paint)
}
