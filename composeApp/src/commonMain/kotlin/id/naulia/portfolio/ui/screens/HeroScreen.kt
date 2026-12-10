package id.naulia.portfolio.ui.screens

import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import id.naulia.portfolio.image.rememberImageBitmap
import id.naulia.portfolio.navigation.NavSection
import id.naulia.portfolio.navigation.Navigator
import id.naulia.portfolio.platform.prefersReducedMotion
import id.naulia.portfolio.ui.components.CredentialChip
import id.naulia.portfolio.ui.components.LuminaPrimaryButton
import id.naulia.portfolio.ui.components.LuminaSecondaryButton
import id.naulia.portfolio.ui.icons.LuminaIcons
import id.naulia.portfolio.ui.theme.LuminaDimens
import id.naulia.portfolio.ui.theme.LocalLuminaColors
import id.naulia.portfolio.ui.theme.LocalLuminaTypeScale
import id.naulia.portfolio.ui.theme.LuminaTheme
import id.naulia.portfolio.ui.theme.rememberIsMobile
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun HeroScreen(
    navigator: Navigator,
    modifier: Modifier = Modifier,
) {
    HeroScreenContent(
        navigator = navigator,
        isMobile = rememberIsMobile(),
        reducedMotion = remember { prefersReducedMotion() },
        modifier = modifier,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun HeroScreenContent(
    navigator: Navigator,
    isMobile: Boolean,
    reducedMotion: Boolean,
    modifier: Modifier = Modifier,
) {
    val colors = LocalLuminaColors.current
    val transition = rememberInfiniteTransition()
    val animatedAlpha by transition.animateFloat(
        initialValue = HeroStrings.MIN_INDICATOR_ALPHA,
        targetValue = HeroStrings.MAX_INDICATOR_ALPHA,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = HeroStrings.INDICATOR_DURATION_MS,
                easing = EaseInOutSine,
            ),
            repeatMode = RepeatMode.Reverse,
        ),
    )
    val indicatorAlpha = if (reducedMotion) HeroStrings.MAX_INDICATOR_ALPHA else animatedAlpha
    val backgroundBrush = remember(colors) {
        Brush.linearGradient(listOf(colors.background, colors.surface))
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = if (isMobile) LuminaDimens.size.heroMinHeight else HERO_DESKTOP_MIN_HEIGHT.dp)
            .background(backgroundBrush),
        contentAlignment = Alignment.Center,
    ) {
        // Decorative ambient radial glows — coral, yellow, mint (soft atmospheric falloff, no hard edges)
        if (!reducedMotion) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = (-100).dp, y = (-80).dp)
                    .size(GLOW_BLOB_SIZE_LG.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                colors.primaryContainer.copy(alpha = GLOW_ALPHA_SOFT),
                                Color.Transparent,
                            ),
                        ),
                        shape = CircleShape,
                    )
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 40.dp, y = 100.dp)
                    .size(GLOW_BLOB_SIZE_MD.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                colors.secondaryFixed.copy(alpha = GLOW_ALPHA_YELLOW),
                                Color.Transparent,
                            ),
                        ),
                        shape = CircleShape,
                    )
            )
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(x = 0.dp, y = 140.dp)
                    .size(GLOW_BLOB_SIZE_SM.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                colors.tertiaryFixed.copy(alpha = GLOW_ALPHA_MINT),
                                Color.Transparent,
                            ),
                        ),
                        shape = CircleShape,
                    )
            )
        }

        if (isMobile) {
            Column(
                modifier = Modifier
                    .widthIn(max = LuminaDimens.maxContentWidth)
                    .fillMaxWidth()
                    .padding(
                        horizontal = LuminaDimens.margin.mobile,
                        vertical = LuminaDimens.spacing.lg,
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                HeroCopy(
                    navigator = navigator,
                    isMobile = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(LuminaDimens.spacing.lg))
                HeroPortrait(
                    isMobile = true,
                )
                Spacer(Modifier.height(LuminaDimens.spacing.xl))
            }
        } else {
            Row(
                modifier = Modifier
                    .widthIn(max = LuminaDimens.maxContentWidth)
                    .fillMaxWidth()
                    .padding(
                        horizontal = LuminaDimens.margin.desktop,
                        vertical = LuminaDimens.spacing.xl,
                    ),
                horizontalArrangement = Arrangement.spacedBy(LuminaDimens.spacing.lg),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // Reference: 7/12 columns for text, 5/12 for portrait
                HeroCopy(
                    navigator = navigator,
                    isMobile = false,
                    modifier = Modifier.weight(HERO_TEXT_WEIGHT),
                )
                HeroPortrait(
                    isMobile = false,
                    modifier = Modifier.weight(HERO_PORTRAIT_WEIGHT),
                )
            }
        }

        Icon(
            imageVector = LuminaIcons.ChevronDown,
            contentDescription = HeroStrings.SCROLL_INDICATOR_DESCRIPTION,
            tint = colors.primary,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = LuminaDimens.spacing.md)
                .size(LuminaDimens.spacing.lg)
                .graphicsLayer { alpha = indicatorAlpha },
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroCopy(
    navigator: Navigator,
    isMobile: Boolean,
    modifier: Modifier = Modifier,
) {
    val colors = LocalLuminaColors.current
    val type = LocalLuminaTypeScale.current
    val headline = remember(colors) {
        buildAnnotatedString {
            append(HeroStrings.HEADLINE_PREFIX)
            pushStyle(
                SpanStyle(
                    color = colors.primary,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Normal,
                ),
            )
            append(HeroStrings.HEADLINE_ACCENT)
            pop()
            append(HeroStrings.HEADLINE_SUFFIX)
        }
    }
    Column(modifier = modifier) {
        Text(
            text = headline,
            style = if (isMobile) type.displayHeroMobile else type.displayHero,
            color = colors.onSurface,
        )
        Spacer(Modifier.height(LuminaDimens.spacing.sm))
        Text(
            text = HeroStrings.SUBHEADLINE,
            style = type.bodyLg.copy(fontWeight = FontWeight.Medium),
            color = colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(LuminaDimens.spacing.xs))
        Text(
            text = HeroStrings.DESCRIPTION,
            style = type.bodyMd,
            color = colors.onSurfaceVariant,
        )
        Spacer(Modifier.height(LuminaDimens.spacing.md))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(LuminaDimens.spacing.sm),
            verticalArrangement = Arrangement.spacedBy(LuminaDimens.spacing.sm),
        ) {
            LuminaPrimaryButton(
                label = HeroStrings.PRIMARY_CTA,
                onClick = { navigator.navigateTo(NavSection.Contact) },
                icon = LuminaIcons.Chat,
            )
            LuminaSecondaryButton(
                label = HeroStrings.SECONDARY_CTA,
                onClick = { navigator.navigateTo(NavSection.Audio) },
                icon = LuminaIcons.Play,
                iconTint = colors.primary,
            )
        }
        Spacer(Modifier.height(LuminaDimens.spacing.sm))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(LuminaDimens.spacing.xs),
            verticalArrangement = Arrangement.spacedBy(LuminaDimens.spacing.xs),
        ) {
            CredentialChip(
                label = HeroStrings.TRUST_MC,
                icon = LuminaIcons.CheckCircle,
                iconTint = colors.secondary,
            )
            CredentialChip(
                label = HeroStrings.TRUST_BOOKS,
                icon = LuminaIcons.Book,
                iconTint = colors.primary,
            )
            CredentialChip(
                label = HeroStrings.TRUST_VO,
                icon = LuminaIcons.GraphicEq,
                iconTint = colors.tertiary,
            )
        }
    }
}

// TODO("CR4.1 — layered studio/voice-reel card deferred; documented in PRD §8")
@Composable
private fun HeroPortrait(
    isMobile: Boolean,
    modifier: Modifier = Modifier,
) {
    val colors = LocalLuminaColors.current
    val type = LocalLuminaTypeScale.current
    val portraitBrush = remember(colors) {
        Brush.linearGradient(listOf(colors.surfaceContainerHigh, colors.primaryContainer))
    }
    val scrimBrush = remember(colors) {
        Brush.verticalGradient(
            listOf(Color.Transparent, colors.inverseSurface.copy(alpha = SCRIM_ALPHA)),
        )
    }
    val portraitBitmap = rememberImageBitmap(HeroStrings.PORTRAIT_ASSET)
    val shape = RoundedCornerShape(LuminaDimens.cornerRadius.card)

    // On desktop use reference-proportioned portrait (4/5 aspect, up to 460dp);
    // on mobile keep smaller fixed size for compact layout
    val portraitWidth = if (isMobile) LuminaDimens.size.portraitWidth else PORTRAIT_DESKTOP_WIDTH.dp
    val portraitHeight = if (isMobile) LuminaDimens.size.portraitHeight else PORTRAIT_DESKTOP_HEIGHT.dp

    Box(
        modifier = modifier
            .size(
                width = portraitWidth,
                height = portraitHeight,
            )
            .shadow(
                elevation = LuminaDimens.elevation.level3,
                shape = shape,
                ambientColor = colors.shadowWarm,
                spotColor = colors.shadowWarm,
            )
            .clip(shape)
            .background(portraitBrush, shape)
            .semantics { contentDescription = HeroStrings.PORTRAIT_DESCRIPTION },
        contentAlignment = Alignment.Center,
    ) {
        if (portraitBitmap != null) {
            Image(
                bitmap = portraitBitmap,
                contentDescription = HeroStrings.PORTRAIT_DESCRIPTION,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        } else {
            Text(
                text = HeroStrings.PORTRAIT_PLACEHOLDER,
                style = type.headlineMedium,
                color = colors.onPrimaryContainer,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(LuminaDimens.spacing.lg),
            )
        }
        Box(modifier = Modifier.fillMaxSize().background(scrimBrush))
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(
                    horizontal = LuminaDimens.spacing.md,
                    vertical = LuminaDimens.spacing.md,
                ),
        ) {
            Text(
                text = HeroStrings.PORTRAIT_EYEBROW,
                style = type.labelSm,
                color = colors.secondaryFixed,
            )
            Text(
                text = HeroStrings.PORTRAIT_NAME,
                style = type.headlineSm.copy(fontWeight = FontWeight.SemiBold),
                color = colors.inverseOnSurface,
            )
            Text(
                text = HeroStrings.PORTRAIT_ROLE,
                style = type.bodySm,
                color = colors.inverseOnSurface.copy(alpha = CAPTION_ALPHA),
            )
        }
    }
}

@Preview
@Composable
private fun HeroScreenMobilePreview() {
    LuminaTheme {
        HeroScreenContent(
            navigator = Navigator(),
            isMobile = true,
            reducedMotion = false,
            modifier = Modifier.width(390.dp),
        )
    }
}

@Preview
@Composable
private fun HeroScreenMobileReducedMotionPreview() {
    LuminaTheme {
        HeroScreenContent(
            navigator = Navigator(),
            isMobile = true,
            reducedMotion = true,
            modifier = Modifier.width(390.dp),
        )
    }
}

@Preview
@Composable
private fun HeroScreenDesktopPreview() {
    LuminaTheme {
        HeroScreenContent(
            navigator = Navigator(),
            isMobile = false,
            reducedMotion = false,
            modifier = Modifier.width(1280.dp),
        )
    }
}

@Preview
@Composable
private fun HeroScreenDesktopReducedMotionPreview() {
    LuminaTheme {
        HeroScreenContent(
            navigator = Navigator(),
            isMobile = false,
            reducedMotion = true,
            modifier = Modifier.width(1280.dp),
        )
    }
}

// Layout weights: ~7/12 text to 5/12 portrait (reference HTML grid-cols-12)
private const val HERO_TEXT_WEIGHT = 1.4f
private const val HERO_PORTRAIT_WEIGHT = 1.0f
private const val HERO_DESKTOP_MIN_HEIGHT = 820
private const val SCRIM_ALPHA = 0.6f
private const val CAPTION_ALPHA = 0.9f

// Ambient radial glow dimensions (larger radius for smooth transparent falloff)
private const val GLOW_BLOB_SIZE_LG = 520
private const val GLOW_BLOB_SIZE_MD = 440
private const val GLOW_BLOB_SIZE_SM = 380
private const val GLOW_ALPHA_SOFT = 0.24f
private const val GLOW_ALPHA_YELLOW = 0.30f
private const val GLOW_ALPHA_MINT = 0.26f

// Desktop portrait: 4:5 aspect ratio, max 460dp tall (reference: aspect-[4/5] max-h-[460px])
private const val PORTRAIT_DESKTOP_WIDTH = 368
private const val PORTRAIT_DESKTOP_HEIGHT = 460

object HeroStrings {
    const val HEADLINE_PREFIX = "Menghidupkan Keajaiban Buku Anak & "
    const val HEADLINE_ACCENT = "Membawa Cerita"
    const val HEADLINE_SUFFIX = " Bernyawa di Panggung."
    const val SUBHEADLINE =
        "Editor Buku (Anak & Sains) • MC Acara & Moderator • Voice Over Karakter & Buku Suara."
    const val DESCRIPTION =
        "Memadukan ketelitian editorial dengan penceritaan vokal dinamis dan karisma panggung " +
            "penuh kehangatan bagi anak-anak dan keluarga."
    const val PRIMARY_CTA = "Undang untuk Acara / VO"
    const val SECONDARY_CTA = "Jelajahi Buku & Demo Audio"
    const val TRUST_MC = "MC Resmi Gramedia"
    const val TRUST_BOOKS = "15+ Judul Buku Diedit"
    const val TRUST_VO = "Narator VO Ekspresif"
    const val SCROLL_INDICATOR_DESCRIPTION = "Gulir ke bawah untuk menjelajahi portofolio"
    const val PORTRAIT_ASSET = "images/hero/naulia_hero.webp"
    const val PORTRAIT_PLACEHOLDER = "Naulia Zahra"
    const val PORTRAIT_DESCRIPTION = "Foto potret Naulia Zahra"
    const val PORTRAIT_EYEBROW = "PANGGUNG & STUDIO"
    const val PORTRAIT_NAME = "Naulia Zahra"
    const val PORTRAIT_ROLE = "Penata Kata, Pencerita & Moderator Muda"
    const val MIN_INDICATOR_ALPHA = 0.3f
    const val MAX_INDICATOR_ALPHA = 1f
    const val INDICATOR_DURATION_MS = 900
}
