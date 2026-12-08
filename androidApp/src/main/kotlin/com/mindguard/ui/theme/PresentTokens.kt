package com.mindguard.ui.theme

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.mindguard.R
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

object PresentPalette {
    val Canvas: Color = Color(0xFFFFFFFF)
    val Sand: Color = Color(0xFFF3EFEA)
    val Sand2: Color = Color(0xFFE8E1D8)
    val Hair: Color = Color(0xFFECECEC)
    val GhostBorder: Color = Color(0xFFDCDCDC)
    val Text2: Color = Color(0xFF4F4F4F)
    val Text3: Color = Color(0xFF6B6B6B)
    val Red: Color = Color(0xFFE5372B)
    val Green: Color = Color(0xFF0F9D58)
    val NightTop: Color = Canvas
    val NightBottom: Color = Canvas
    val NightCard: Color = Sand
    val OnNight: Color = Color(0xFF0E0E0E)
    val OnNightMuted: Color = Text2
    val Sunrise: Color = Color(0xFF0E0E0E)
    val SunriseSoft: Color = Sand
    val Mint: Color = Green
    val MintSoft: Color = Color(0xFFE3F4EA)
    val Coral: Color = Red
    val CoralSoft: Color = Color(0xFFFCE4E2)
    val Cream: Color = Canvas
    val Ink: Color = Color(0xFF0E0E0E)
    val InkMuted: Color = Text3
    val CardLight: Color = Sand
    val nightGradient: Brush = Brush.verticalGradient(listOf(Canvas, Canvas))
    val sunriseGradient: Brush = Brush.horizontalGradient(listOf(Sunrise, Color(0xFF2A2A2A)))
}

@OptIn(ExperimentalTextApi::class)
private fun interTight(weight: FontWeight): Font = Font(
    resId = R.font.inter_tight,
    weight = weight,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight))
)

val PresentDisplayFont: FontFamily = FontFamily(
    interTight(FontWeight.Normal),
    interTight(FontWeight.Medium),
    interTight(FontWeight.SemiBold),
    interTight(FontWeight.Bold),
    interTight(FontWeight.ExtraBold)
)

object PresentType {
    val Display: TextStyle = TextStyle(
        fontFamily = PresentDisplayFont,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 56.sp,
        lineHeight = 58.sp,
        letterSpacing = (-2).sp
    )
    val Headline: TextStyle = TextStyle(
        fontFamily = PresentDisplayFont,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 28.sp,
        lineHeight = 31.sp,
        letterSpacing = (-0.9).sp
    )
    val Title: TextStyle = TextStyle(
        fontFamily = PresentDisplayFont,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
        letterSpacing = (-0.4).sp
    )
    val Body: TextStyle = TextStyle(
        fontFamily = PresentDisplayFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp
    )
    val Label: TextStyle = TextStyle(
        fontFamily = PresentDisplayFont,
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.sp
    )
}

object PresentShapes {
    val Card: Shape = RoundedCornerShape(28.dp)
    val Pill: Shape = RoundedCornerShape(percent = 50)
    val Chip: Shape = RoundedCornerShape(14.dp)
}

object PresentMotion {
    fun <T> gentleSpring(): SpringSpec<T> =
        spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)

    const val StaggerMs: Int = 60
    const val EnterMs: Int = 350
}
