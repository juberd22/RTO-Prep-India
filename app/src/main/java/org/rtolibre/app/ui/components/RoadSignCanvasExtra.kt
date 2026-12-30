package org.rtolibre.app.ui.components

import android.graphics.Paint
import android.graphics.Typeface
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
import org.rtolibre.app.data.RoadSignId

private val ERed = Color(0xFFD32F2F)
private val EBlue = Color(0xFF1565C0)
private val EGreen = Color(0xFF2E7D32)
private val EYellow = Color(0xFFFBC02D)
private val EBlack = Color(0xFF111111)
private val EWhite = Color(0xFFFFFFFF)

private val sharedExtraTextPaint: Paint = Paint().apply {
    textAlign = Paint.Align.CENTER
    typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    isAntiAlias = true
}

internal fun DrawScope.drawExtraRoadSign(signId: RoadSignId, cx: Float, cy: Float, s: Float) {
    when (signId) {
        // ==================== MANDATORY (+18) ====================
        RoadSignId.ONE_WAY_LEFT -> {
            eBlueCircle(cx, cy, s)
            drawLine(EWhite, Offset(cx + s * 0.24f, cy), Offset(cx - s * 0.22f, cy), strokeWidth = s * 0.085f, cap = StrokeCap.Round)
            drawLine(EWhite, Offset(cx - s * 0.22f, cy), Offset(cx - s * 0.06f, cy - s * 0.16f), strokeWidth = s * 0.085f, cap = StrokeCap.Round)
            drawLine(EWhite, Offset(cx - s * 0.22f, cy), Offset(cx - s * 0.06f, cy + s * 0.16f), strokeWidth = s * 0.085f, cap = StrokeCap.Round)
        }
        RoadSignId.SPEED_LIMIT_20 -> {
            eRedCircle(cx, cy, s)
            eText("20", cx, cy + s * 0.13f, s * 0.38f, android.graphics.Color.BLACK)
        }
        RoadSignId.SPEED_LIMIT_40 -> {
            eRedCircle(cx, cy, s)
            eText("40", cx, cy + s * 0.13f, s * 0.38f, android.graphics.Color.BLACK)
        }
        RoadSignId.SPEED_LIMIT_80 -> {
            eRedCircle(cx, cy, s)
            eText("80", cx, cy + s * 0.13f, s * 0.38f, android.graphics.Color.BLACK)
        }
        RoadSignId.COMPULSORY_MINIMUM_SPEED_30 -> {
            eBlueCircle(cx, cy, s)
            eText("30", cx, cy + s * 0.13f, s * 0.38f, android.graphics.Color.WHITE)
        }
        RoadSignId.COMPULSORY_CYCLE_TRACK -> {
            eBlueCircle(cx, cy, s)
            eCycleIcon(cx, cy, s * 0.85f, EWhite)
        }
        RoadSignId.NO_TRUCKS -> {
            eRedCircle(cx, cy, s)
            eTruckIcon(cx, cy, s * 0.82f, EBlack)
            eSlash(cx, cy, s * 0.31f, ERed, s * 0.075f)
        }
        RoadSignId.NO_BULLOCK_CARTS -> {
            eRedCircle(cx, cy, s)
            eText("BC", cx, cy + s * 0.11f, s * 0.28f, android.graphics.Color.BLACK)
            drawCircle(EBlack, radius = s * 0.075f, center = Offset(cx - s * 0.10f, cy + s * 0.18f), style = Stroke(s * 0.03f))
            drawCircle(EBlack, radius = s * 0.075f, center = Offset(cx + s * 0.10f, cy + s * 0.18f), style = Stroke(s * 0.03f))
            eSlash(cx, cy, s * 0.31f, ERed, s * 0.075f)
        }
        RoadSignId.NO_HAND_CARTS -> {
            eRedCircle(cx, cy, s)
            drawLine(EBlack, Offset(cx - s * 0.20f, cy + s * 0.04f), Offset(cx + s * 0.18f, cy + s * 0.04f), strokeWidth = s * 0.06f, cap = StrokeCap.Round)
            drawRoundRect(EBlack, Offset(cx - s * 0.14f, cy - s * 0.12f), Size(s * 0.26f, s * 0.16f), CornerRadius(s * 0.02f))
            drawCircle(EBlack, radius = s * 0.065f, center = Offset(cx - s * 0.02f, cy + s * 0.15f), style = Stroke(s * 0.03f))
            eSlash(cx, cy, s * 0.31f, ERed, s * 0.075f)
        }
        RoadSignId.NO_CYCLES -> {
            eRedCircle(cx, cy, s)
            eCycleIcon(cx, cy, s * 0.80f, EBlack)
            eSlash(cx, cy, s * 0.31f, ERed, s * 0.075f)
        }
        RoadSignId.NO_TONGAS -> {
            eRedCircle(cx, cy, s)
            drawRoundRect(EBlack, Offset(cx - s * 0.16f, cy - s * 0.14f), Size(s * 0.28f, s * 0.22f), CornerRadius(s * 0.04f))
            drawCircle(EBlack, radius = s * 0.07f, center = Offset(cx - s * 0.08f, cy + s * 0.15f), style = Stroke(s * 0.03f))
            drawCircle(EBlack, radius = s * 0.07f, center = Offset(cx + s * 0.10f, cy + s * 0.15f), style = Stroke(s * 0.03f))
            eSlash(cx, cy, s * 0.31f, ERed, s * 0.075f)
        }
        RoadSignId.NO_MOTOR_VEHICLES -> {
            eRedCircle(cx, cy, s)
            eCarIcon(cx, cy, s * 0.78f, EBlack)
            eSlash(cx, cy, s * 0.31f, ERed, s * 0.075f)
        }
        RoadSignId.NO_ALL_MOTOR_VEHICLES -> {
            eRedCircle(cx, cy, s)
        }
        RoadSignId.WIDTH_LIMIT_2M -> {
            eRedCircle(cx, cy, s)
            eText("2m", cx, cy + s * 0.11f, s * 0.30f, android.graphics.Color.BLACK)
            drawTriangleMarker(Offset(cx - s * 0.35f, cy), s * 0.08f, pointRight = true)
            drawTriangleMarker(Offset(cx + s * 0.35f, cy), s * 0.08f, pointRight = false)
        }
        RoadSignId.HEIGHT_LIMIT_3_5M -> {
            eRedCircle(cx, cy, s)
            eText("3.5m", cx, cy + s * 0.09f, s * 0.24f, android.graphics.Color.BLACK)
            drawTriangleMarkerVert(Offset(cx, cy - s * 0.34f), s * 0.075f, pointDown = true)
            drawTriangleMarkerVert(Offset(cx, cy + s * 0.34f), s * 0.075f, pointDown = false)
        }
        RoadSignId.LENGTH_LIMIT_10M -> {
            eRedCircle(cx, cy, s)
            eText("10m", cx, cy + s * 0.02f, s * 0.24f, android.graphics.Color.BLACK)
            drawLine(EBlack, Offset(cx - s * 0.22f, cy + s * 0.17f), Offset(cx + s * 0.22f, cy + s * 0.17f), strokeWidth = s * 0.045f, cap = StrokeCap.Round)
        }
        RoadSignId.LOAD_LIMIT_5T -> {
            eRedCircle(cx, cy, s)
            eText("5T", cx, cy + s * 0.12f, s * 0.34f, android.graphics.Color.BLACK)
        }
        RoadSignId.AXLE_LOAD_LIMIT_4T -> {
            eRedCircle(cx, cy, s)
            eText("4T", cx, cy + s * 0.06f, s * 0.30f, android.graphics.Color.BLACK)
            drawCircle(EBlack, radius = s * 0.055f, center = Offset(cx - s * 0.16f, cy + s * 0.20f))
            drawCircle(EBlack, radius = s * 0.055f, center = Offset(cx + s * 0.16f, cy + s * 0.20f))
            drawLine(EBlack, Offset(cx - s * 0.16f, cy + s * 0.20f), Offset(cx + s * 0.16f, cy + s * 0.20f), strokeWidth = s * 0.035f)
        }

        // ==================== CAUTIONARY (+18) ====================
        RoadSignId.GUARDED_LEVEL_CROSSING -> {
            eWarningTriangle(cx, cy, s)
            for (i in -2..2) {
                val x = cx + i * s * 0.08f
                drawLine(EBlack, Offset(x, cy + s * 0.02f), Offset(x, cy + s * 0.26f), strokeWidth = s * 0.035f)
            }
            drawLine(EBlack, Offset(cx - s * 0.20f, cy + s * 0.08f), Offset(cx + s * 0.20f, cy + s * 0.08f), strokeWidth = s * 0.04f)
            drawLine(EBlack, Offset(cx - s * 0.20f, cy + s * 0.20f), Offset(cx + s * 0.20f, cy + s * 0.20f), strokeWidth = s * 0.04f)
        }
        RoadSignId.UNGUARDED_LEVEL_CROSSING -> {
            eWarningTriangle(cx, cy, s)
            drawRoundRect(EBlack, Offset(cx - s * 0.16f, cy + s * 0.06f), Size(s * 0.32f, s * 0.14f), CornerRadius(s * 0.02f))
            drawRect(EBlack, Offset(cx + s * 0.06f, cy - s * 0.04f), Size(s * 0.07f, s * 0.10f))
            drawCircle(EBlack, radius = s * 0.045f, center = Offset(cx - s * 0.10f, cy + s * 0.23f))
            drawCircle(EBlack, radius = s * 0.045f, center = Offset(cx + s * 0.08f, cy + s * 0.23f))
        }
        RoadSignId.DANGEROUS_DIP -> {
            eWarningTriangle(cx, cy, s)
            val dip = Path().apply {
                moveTo(cx - s * 0.24f, cy + s * 0.12f)
                lineTo(cx - s * 0.12f, cy + s * 0.12f)
                cubicTo(cx - s * 0.04f, cy + s * 0.30f, cx + s * 0.04f, cy + s * 0.30f, cx + s * 0.12f, cy + s * 0.12f)
                lineTo(cx + s * 0.24f, cy + s * 0.12f)
            }
            drawPath(dip, EBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round))
        }
        RoadSignId.LOOSE_GRAVEL -> {
            eWarningTriangle(cx, cy, s)
            eCarIcon(cx - s * 0.04f, cy + s * 0.08f, s * 0.45f, EBlack)
            drawCircle(EBlack, radius = s * 0.028f, center = Offset(cx + s * 0.16f, cy + s * 0.18f))
            drawCircle(EBlack, radius = s * 0.024f, center = Offset(cx + s * 0.22f, cy + s * 0.25f))
            drawCircle(EBlack, radius = s * 0.022f, center = Offset(cx + s * 0.12f, cy + s * 0.26f))
        }
        RoadSignId.BARRIER_AHEAD -> {
            eWarningTriangle(cx, cy, s)
            drawLine(EBlack, Offset(cx - s * 0.22f, cy + s * 0.12f), Offset(cx + s * 0.22f, cy + s * 0.12f), strokeWidth = s * 0.075f, cap = StrokeCap.Square)
            drawLine(EBlack, Offset(cx - s * 0.14f, cy + s * 0.12f), Offset(cx - s * 0.14f, cy + s * 0.28f), strokeWidth = s * 0.045f)
            drawLine(EBlack, Offset(cx + s * 0.14f, cy + s * 0.12f), Offset(cx + s * 0.14f, cy + s * 0.28f), strokeWidth = s * 0.045f)
        }
        RoadSignId.FERRY -> {
            eWarningTriangle(cx, cy, s)
            val boat = Path().apply {
                moveTo(cx - s * 0.20f, cy + s * 0.12f)
                lineTo(cx + s * 0.20f, cy + s * 0.12f)
                lineTo(cx + s * 0.12f, cy + s * 0.22f)
                lineTo(cx - s * 0.14f, cy + s * 0.22f)
                close()
            }
            drawPath(boat, EBlack)
            drawRect(EBlack, Offset(cx - s * 0.08f, cy + s * 0.02f), Size(s * 0.16f, s * 0.10f))
            drawLine(EBlue, Offset(cx - s * 0.22f, cy + s * 0.27f), Offset(cx + s * 0.22f, cy + s * 0.27f), strokeWidth = s * 0.04f, cap = StrokeCap.Round)
        }
        RoadSignId.QUAY_SIDE_RIVER_BANK -> {
            eWarningTriangle(cx, cy, s)
            drawRect(EBlack, Offset(cx - s * 0.22f, cy + s * 0.12f), Size(s * 0.22f, s * 0.14f))
            drawLine(EBlue, Offset(cx + s * 0.02f, cy + s * 0.24f), Offset(cx + s * 0.24f, cy + s * 0.24f), strokeWidth = s * 0.045f, cap = StrokeCap.Round)
        }
        RoadSignId.OVERHEAD_CABLE -> {
            eWarningTriangle(cx, cy, s)
            val bolt = Path().apply {
                moveTo(cx + s * 0.04f, cy - s * 0.08f)
                lineTo(cx - s * 0.08f, cy + s * 0.10f)
                lineTo(cx + s * 0.02f, cy + s * 0.10f)
                lineTo(cx - s * 0.06f, cy + s * 0.28f)
            }
            drawPath(bolt, EBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
        RoadSignId.MAJOR_ROAD_AHEAD -> {
            eWarningTriangle(cx, cy, s)
            drawLine(EBlack, Offset(cx, cy - s * 0.12f), Offset(cx, cy + s * 0.28f), strokeWidth = s * 0.09f)
            drawLine(EBlack, Offset(cx - s * 0.20f, cy + s * 0.10f), Offset(cx + s * 0.20f, cy + s * 0.10f), strokeWidth = s * 0.045f)
        }
        RoadSignId.STAGGERED_INTERSECTION_LEFT -> {
            eWarningTriangle(cx, cy, s)
            drawLine(EBlack, Offset(cx, cy - s * 0.12f), Offset(cx, cy + s * 0.28f), strokeWidth = s * 0.065f)
            drawLine(EBlack, Offset(cx, cy + s * 0.02f), Offset(cx - s * 0.16f, cy + s * 0.02f), strokeWidth = s * 0.055f)
            drawLine(EBlack, Offset(cx, cy + s * 0.16f), Offset(cx + s * 0.16f, cy + s * 0.16f), strokeWidth = s * 0.055f)
        }
        RoadSignId.STAGGERED_INTERSECTION_RIGHT -> {
            eWarningTriangle(cx, cy, s)
            drawLine(EBlack, Offset(cx, cy - s * 0.12f), Offset(cx, cy + s * 0.28f), strokeWidth = s * 0.065f)
            drawLine(EBlack, Offset(cx, cy + s * 0.02f), Offset(cx + s * 0.16f, cy + s * 0.02f), strokeWidth = s * 0.055f)
            drawLine(EBlack, Offset(cx, cy + s * 0.16f), Offset(cx - s * 0.16f, cy + s * 0.16f), strokeWidth = s * 0.055f)
        }
        RoadSignId.GAP_IN_MEDIAN -> {
            eWarningTriangle(cx, cy, s)
            drawLine(EBlack, Offset(cx - s * 0.14f, cy - s * 0.08f), Offset(cx - s * 0.14f, cy + s * 0.28f), strokeWidth = s * 0.05f)
            drawLine(EBlack, Offset(cx + s * 0.14f, cy - s * 0.08f), Offset(cx + s * 0.14f, cy + s * 0.28f), strokeWidth = s * 0.05f)
            drawRect(EBlack, Offset(cx - s * 0.03f, cy - s * 0.06f), Size(s * 0.06f, s * 0.11f))
            drawRect(EBlack, Offset(cx - s * 0.03f, cy + s * 0.15f), Size(s * 0.06f, s * 0.12f))
        }
        RoadSignId.TWO_WAY_OPERATION -> {
            eWarningTriangle(cx, cy, s)
            drawLine(EBlack, Offset(cx - s * 0.09f, cy + s * 0.26f), Offset(cx - s * 0.09f, cy - s * 0.04f), strokeWidth = s * 0.055f, cap = StrokeCap.Round)
            drawLine(EBlack, Offset(cx + s * 0.09f, cy - s * 0.04f), Offset(cx + s * 0.09f, cy + s * 0.26f), strokeWidth = s * 0.055f, cap = StrokeCap.Round)
            drawLine(EBlack, Offset(cx - s * 0.09f, cy - s * 0.04f), Offset(cx - s * 0.16f, cy + s * 0.04f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
            drawLine(EBlack, Offset(cx + s * 0.09f, cy + s * 0.26f), Offset(cx + s * 0.16f, cy + s * 0.18f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
        }
        RoadSignId.CROSS_TWO_WAY_TRAFFIC -> {
            eWarningTriangle(cx, cy, s)
            drawLine(EBlack, Offset(cx - s * 0.20f, cy + s * 0.08f), Offset(cx + s * 0.20f, cy + s * 0.08f), strokeWidth = s * 0.055f, cap = StrokeCap.Round)
            drawLine(EBlack, Offset(cx - s * 0.20f, cy + s * 0.20f), Offset(cx + s * 0.20f, cy + s * 0.20f), strokeWidth = s * 0.055f, cap = StrokeCap.Round)
        }
        RoadSignId.ROUGH_ROAD -> {
            eWarningTriangle(cx, cy, s)
            val wave = Path().apply {
                moveTo(cx - s * 0.24f, cy + s * 0.24f)
                cubicTo(cx - s * 0.18f, cy + s * 0.06f, cx - s * 0.06f, cy + s * 0.06f, cx, cy + s * 0.22f)
                cubicTo(cx + s * 0.06f, cy + s * 0.06f, cx + s * 0.18f, cy + s * 0.06f, cx + s * 0.24f, cy + s * 0.24f)
            }
            drawPath(wave, EBlack, style = Stroke(s * 0.055f, cap = StrokeCap.Round))
        }
        RoadSignId.CYCLE_CROSSING -> {
            eWarningTriangle(cx, cy, s)
            eCycleIcon(cx, cy + s * 0.10f, s * 0.56f, EBlack)
        }
        RoadSignId.WILD_ANIMALS -> {
            eWarningTriangle(cx, cy, s)
            drawRoundRect(EBlack, Offset(cx - s * 0.14f, cy + s * 0.06f), Size(s * 0.24f, s * 0.11f), CornerRadius(s * 0.03f))
            drawLine(EBlack, Offset(cx + s * 0.08f, cy + s * 0.08f), Offset(cx + s * 0.14f, cy - s * 0.04f), strokeWidth = s * 0.045f, cap = StrokeCap.Round)
            drawLine(EBlack, Offset(cx - s * 0.10f, cy + s * 0.16f), Offset(cx - s * 0.12f, cy + s * 0.27f), strokeWidth = s * 0.04f)
            drawLine(EBlack, Offset(cx + s * 0.06f, cy + s * 0.16f), Offset(cx + s * 0.08f, cy + s * 0.27f), strokeWidth = s * 0.04f)
        }
        RoadSignId.RUMBLE_STRIP -> {
            eWarningTriangle(cx, cy, s)
            for (i in -1..1) {
                val x = cx + i * s * 0.13f
                drawRoundRect(EBlack, Offset(x - s * 0.04f, cy + s * 0.14f), Size(s * 0.08f, s * 0.11f), CornerRadius(s * 0.02f))
            }
        }

        // ==================== INFORMATORY (+12) ====================
        RoadSignId.BUS_STOP -> {
            eInfoBoard(cx, cy, s, EBlue)
            drawRoundRect(EWhite, Offset(cx - s * 0.20f, cy - s * 0.20f), Size(s * 0.40f, s * 0.36f), CornerRadius(s * 0.05f))
            drawRect(EBlue, Offset(cx - s * 0.14f, cy - s * 0.14f), Size(s * 0.28f, s * 0.14f))
            drawCircle(EWhite, radius = s * 0.045f, center = Offset(cx - s * 0.11f, cy + s * 0.20f))
            drawCircle(EWhite, radius = s * 0.045f, center = Offset(cx + s * 0.11f, cy + s * 0.20f))
        }
        RoadSignId.TAXI_STAND -> {
            eInfoBoard(cx, cy, s, EBlue)
            eText("TAXI", cx, cy + s * 0.08f, s * 0.22f, android.graphics.Color.WHITE)
        }
        RoadSignId.AUTO_RICKSHAW_STAND -> {
            eInfoBoard(cx, cy, s, EBlue)
            eText("AUTO", cx, cy + s * 0.08f, s * 0.21f, android.graphics.Color.WHITE)
        }
        RoadSignId.PARKING_CAR -> {
            eInfoBoard(cx, cy, s, EBlue)
            eText("P", cx, cy - s * 0.04f, s * 0.30f, android.graphics.Color.WHITE)
            eCarIcon(cx, cy + s * 0.18f, s * 0.48f, EWhite)
        }
        RoadSignId.PARKING_BOTH_SIDES -> {
            eInfoBoard(cx, cy, s, EBlue)
            eText("P", cx, cy + s * 0.04f, s * 0.38f, android.graphics.Color.WHITE)
            drawLine(EWhite, Offset(cx - s * 0.24f, cy + s * 0.22f), Offset(cx + s * 0.24f, cy + s * 0.22f), strokeWidth = s * 0.045f, cap = StrokeCap.Round)
        }
        RoadSignId.PEDESTRIAN_SUBWAY -> {
            eInfoBoard(cx, cy, s, EBlue)
            for (i in 0..3) {
                drawLine(EWhite, Offset(cx - s * 0.20f + i * s * 0.10f, cy - s * 0.10f + i * s * 0.08f), Offset(cx + s * 0.20f, cy - s * 0.10f + i * s * 0.08f), strokeWidth = s * 0.045f)
            }
        }
        RoadSignId.FOOT_OVER_BRIDGE -> {
            eInfoBoard(cx, cy, s, EBlue)
            drawLine(EWhite, Offset(cx - s * 0.24f, cy - s * 0.06f), Offset(cx + s * 0.24f, cy - s * 0.06f), strokeWidth = s * 0.06f, cap = StrokeCap.Round)
            drawLine(EWhite, Offset(cx - s * 0.18f, cy - s * 0.06f), Offset(cx - s * 0.24f, cy + s * 0.22f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
            drawLine(EWhite, Offset(cx + s * 0.18f, cy - s * 0.06f), Offset(cx + s * 0.24f, cy + s * 0.22f), strokeWidth = s * 0.05f, cap = StrokeCap.Round)
        }
        RoadSignId.PUBLIC_TOILET -> {
            eInfoBoard(cx, cy, s, EBlue)
            eText("WC", cx, cy + s * 0.10f, s * 0.28f, android.graphics.Color.WHITE)
        }
        RoadSignId.REPAIR_FACILITY -> {
            eInfoBoard(cx, cy, s, EBlue)
            drawLine(EWhite, Offset(cx - s * 0.18f, cy + s * 0.18f), Offset(cx + s * 0.16f, cy - s * 0.16f), strokeWidth = s * 0.09f, cap = StrokeCap.Round)
            drawCircle(EBlue, radius = s * 0.045f, center = Offset(cx + s * 0.16f, cy - s * 0.16f))
        }
        RoadSignId.NO_THROUGH_SIDE_ROAD -> {
            eInfoBoard(cx, cy, s, EBlue)
            drawRect(EWhite, Offset(cx - s * 0.16f, cy - s * 0.22f), Size(s * 0.10f, s * 0.44f))
            drawRect(EWhite, Offset(cx - s * 0.06f, cy - s * 0.04f), Size(s * 0.22f, s * 0.09f))
            drawRect(ERed, Offset(cx + s * 0.14f, cy - s * 0.12f), Size(s * 0.08f, s * 0.24f))
        }
        RoadSignId.FLOOD_GAUGE -> {
            eInfoBoard(cx, cy, s, EBlue)
            drawRect(EWhite, Offset(cx - s * 0.05f, cy - s * 0.24f), Size(s * 0.10f, s * 0.48f))
            drawLine(ERed, Offset(cx - s * 0.14f, cy - s * 0.10f), Offset(cx + s * 0.14f, cy - s * 0.10f), strokeWidth = s * 0.045f)
            drawLine(EYellow, Offset(cx - s * 0.14f, cy + s * 0.05f), Offset(cx + s * 0.14f, cy + s * 0.05f), strokeWidth = s * 0.045f)
            drawLine(EGreen, Offset(cx - s * 0.14f, cy + s * 0.18f), Offset(cx + s * 0.14f, cy + s * 0.18f), strokeWidth = s * 0.045f)
        }
        RoadSignId.EMERGENCY_SOS -> {
            eInfoBoard(cx, cy, s, ERed)
            eText("SOS", cx, cy + s * 0.10f, s * 0.26f, android.graphics.Color.WHITE)
        }
        else -> {
            // Core signs are handled directly in RoadSignCanvas.kt
        }
    }
}

private fun DrawScope.eRedCircle(cx: Float, cy: Float, s: Float) {
    drawCircle(EWhite, radius = s * 0.44f, center = Offset(cx, cy))
    drawCircle(ERed, radius = s * 0.44f, center = Offset(cx, cy), style = Stroke(s * 0.09f))
}

private fun DrawScope.eBlueCircle(cx: Float, cy: Float, s: Float) {
    drawCircle(EBlue, radius = s * 0.45f, center = Offset(cx, cy))
    drawCircle(EWhite, radius = s * 0.45f, center = Offset(cx, cy), style = Stroke(s * 0.025f))
}

private fun DrawScope.eWarningTriangle(cx: Float, cy: Float, s: Float) {
    val path = Path().apply {
        moveTo(cx, cy - s * 0.42f)
        lineTo(cx + s * 0.44f, cy + s * 0.36f)
        lineTo(cx - s * 0.44f, cy + s * 0.36f)
        close()
    }
    drawPath(path, EWhite)
    drawPath(path, ERed, style = Stroke(s * 0.085f, join = StrokeJoin.Round))
}

private fun DrawScope.eInfoBoard(cx: Float, cy: Float, s: Float, bg: Color) {
    drawRoundRect(bg, Offset(cx - s * 0.42f, cy - s * 0.44f), Size(s * 0.84f, s * 0.88f), CornerRadius(s * 0.08f))
    drawRoundRect(EWhite, Offset(cx - s * 0.38f, cy - s * 0.40f), Size(s * 0.76f, s * 0.80f), CornerRadius(s * 0.06f), style = Stroke(s * 0.025f))
}

private fun DrawScope.eSlash(cx: Float, cy: Float, r: Float, color: Color, stroke: Float) {
    drawLine(color, Offset(cx - r, cy - r), Offset(cx + r, cy + r), strokeWidth = stroke)
}

private fun DrawScope.drawTriangleMarker(center: Offset, size: Float, pointRight: Boolean) {
    val dir = if (pointRight) 1f else -1f
    val path = Path().apply {
        moveTo(center.x + dir * size, center.y)
        lineTo(center.x - dir * size * 0.5f, center.y - size)
        lineTo(center.x - dir * size * 0.5f, center.y + size)
        close()
    }
    drawPath(path, EBlack)
}

private fun DrawScope.drawTriangleMarkerVert(center: Offset, size: Float, pointDown: Boolean) {
    val dir = if (pointDown) 1f else -1f
    val path = Path().apply {
        moveTo(center.x, center.y + dir * size)
        lineTo(center.x - size, center.y - dir * size * 0.5f)
        lineTo(center.x + size, center.y - dir * size * 0.5f)
        close()
    }
    drawPath(path, EBlack)
}

private fun DrawScope.eTruckIcon(cx: Float, cy: Float, s: Float, color: Color) {
    drawRoundRect(color, Offset(cx - s * 0.24f, cy - s * 0.14f), Size(s * 0.30f, s * 0.22f), CornerRadius(s * 0.03f))
    drawRoundRect(color, Offset(cx + s * 0.06f, cy - s * 0.05f), Size(s * 0.16f, s * 0.13f), CornerRadius(s * 0.02f))
    drawCircle(color, radius = s * 0.055f, center = Offset(cx - s * 0.13f, cy + s * 0.12f))
    drawCircle(color, radius = s * 0.055f, center = Offset(cx + s * 0.13f, cy + s * 0.12f))
}

private fun DrawScope.eCarIcon(cx: Float, cy: Float, s: Float, color: Color) {
    drawRoundRect(color, Offset(cx - s * 0.22f, cy - s * 0.04f), Size(s * 0.44f, s * 0.15f), CornerRadius(s * 0.04f))
    drawRoundRect(color, Offset(cx - s * 0.14f, cy - s * 0.14f), Size(s * 0.28f, s * 0.13f), CornerRadius(s * 0.04f))
    drawCircle(color, radius = s * 0.05f, center = Offset(cx - s * 0.13f, cy + s * 0.13f))
    drawCircle(color, radius = s * 0.05f, center = Offset(cx + s * 0.13f, cy + s * 0.13f))
}

private fun DrawScope.eCycleIcon(cx: Float, cy: Float, s: Float, color: Color) {
    drawCircle(color, radius = s * 0.11f, center = Offset(cx - s * 0.17f, cy + s * 0.08f), style = Stroke(s * 0.04f))
    drawCircle(color, radius = s * 0.11f, center = Offset(cx + s * 0.17f, cy + s * 0.08f), style = Stroke(s * 0.04f))
    drawLine(color, Offset(cx - s * 0.17f, cy + s * 0.08f), Offset(cx, cy - s * 0.08f), strokeWidth = s * 0.04f, cap = StrokeCap.Round)
    drawLine(color, Offset(cx, cy - s * 0.08f), Offset(cx + s * 0.17f, cy + s * 0.08f), strokeWidth = s * 0.04f, cap = StrokeCap.Round)
}

private fun DrawScope.eText(text: String, cx: Float, baselineY: Float, textSizePx: Float, color: Int) {
    val paint = sharedExtraTextPaint
    paint.color = color
    paint.textSize = textSizePx
    drawContext.canvas.nativeCanvas.drawText(text, cx, baselineY, paint)
}
