package com.example.clothesapp.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clothesapp.R
import kotlinx.coroutines.delay

/**
 * Splash screen – shows the brand background image with an animated logo overlay
 * and auto-navigates to the Store after 2.8 seconds.
 */
@Composable
fun SplashScreen(onNavigateToStore: () -> Unit) {
    var visible by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue    = if (visible) 1f else 0f,
        animationSpec  = tween(durationMillis = 1000),
        label          = "splash_alpha"
    )

    LaunchedEffect(Unit) {
        delay(400)
        visible = true
        delay(2400)
        onNavigateToStore()
    }

    Box(modifier = Modifier.fillMaxSize()) {

        // ── Background ────────────────────────────────────────────────────────
        Image(
            painter            = painterResource(R.drawable.splash),
            contentDescription = null,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxSize()
        )

        // ── Brand overlay (fade-in) ───────────────────────────────────────────
        Column(
            modifier              = Modifier
                .fillMaxSize()
                .alpha(alpha),
            horizontalAlignment   = Alignment.CenterHorizontally,
            verticalArrangement   = Arrangement.Center
        ) {
            Icon(
                imageVector        = Icons.Outlined.ShoppingBag,
                contentDescription = null,
                tint               = Color(0xFF1A1A1A),
                modifier           = Modifier.size(34.dp)
            )

            Spacer(Modifier.height(18.dp))

            Text(
                text        = stringResource(R.string.brand_name),
                fontFamily  = FontFamily.Serif,
                fontWeight  = FontWeight.Bold,
                fontSize    = 38.sp,
                letterSpacing = 9.sp,
                color       = Color(0xFF1A1A1A),
                textAlign   = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text          = stringResource(R.string.brand_subtitle),
                fontFamily    = FontFamily.Default,
                fontWeight    = FontWeight.Normal,
                fontSize      = 11.sp,
                letterSpacing = 6.sp,
                color         = Color(0xFF6B6B6B),
                textAlign     = TextAlign.Center
            )
        }
    }
}
