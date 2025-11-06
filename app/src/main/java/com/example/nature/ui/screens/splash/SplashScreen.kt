package com.example.nature.ui.screens.splash

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.nature.R


@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    nextOnClick: () -> Unit
){
    val cornerRadius = 20.dp
    val rotationAngle = 10f
    val cardSize = 125.dp
    val density = LocalDensity.current
    val adjustedDp = with(density) {
        val px = cardSize.toPx()
        val resultPx = px + (px * 0.35f)
        resultPx.toDp()
    }

    // REMOVED the LaunchedEffect that was auto-navigating
    // Let the user manually click to proceed

    Box(
        modifier = modifier.fillMaxSize(),
    ){
        Banner(
            modifier = Modifier
                .height(400.dp)
                .align(Alignment.TopStart)
                .fillMaxWidth()
        )
        Column(
            modifier = Modifier
                .fillMaxHeight(0.65f)
                .align(Alignment.BottomEnd)
                .background(
                    MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(cornerRadius)
                )
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                SplashCard(
                    image = R.drawable.splash1,
                    angle = rotationAngle,
                    size = cardSize,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .zIndex(0f)
                        .graphicsLayer(
                            rotationX = 20f
                        )
                )
                SplashCard(
                    image= R.drawable.splash2,
                    size = adjustedDp,
                    modifier = Modifier
                        .zIndex(1f)
                        .graphicsLayer(
                            rotationX = 0f,
                            scaleY = 1.02f,
                            transformOrigin = TransformOrigin(0f, 4f)
                        )
                )
                SplashCard(
                    image = R.drawable.splash3,
                    angle = (-rotationAngle),
                    size = cardSize,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .zIndex(0f)
                        .graphicsLayer(
                            rotationX = 20f
                        )
                )
            }
            Text(
                text = stringResource(R.string.splashtitle),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(R.string.splashdescription),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            TextButton (
                onClick = { nextOnClick() },
                modifier = Modifier.align(Alignment.End).padding(20.dp)
            ) {
                BouncingArrowIcon()
                Spacer(Modifier.width(10.dp))
                Text(
                    text = stringResource(R.string.explorebtntext),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}
@Composable
fun BouncingArrowIcon() {
    val infiniteTransition = rememberInfiniteTransition(label = "arrow_bounce")
    val offsetX by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 10f, // pixels to nudge right
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse // move back and forth
        ),
        label = "offset_animation"
    )

    Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
        contentDescription = null,
        modifier = Modifier
            .offset(x = offsetX.dp)
            .size(32.dp),
        tint = MaterialTheme.colorScheme.onBackground
    )
}

@Composable
fun Banner(modifier: Modifier = Modifier){
    Box(
        modifier = modifier
    ){
        Image(
            painter = painterResource(R.drawable.amphibiansplash),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun SplashCard(
    modifier: Modifier = Modifier,
    @DrawableRes image : Int,
    angle : Float = 0f,
    size : Dp,
){
    val cardShape = RoundedCornerShape(30.dp)

    Card(
        shape = cardShape,
        modifier = modifier
            .width(size)
            .height(size + 100.dp)
            .rotate(angle)
            .border(width = 5.dp, color = MaterialTheme.colorScheme.onBackground, shape = cardShape)
    ) {
        Image(
            painter = painterResource(image), contentDescription = null,
            contentScale = ContentScale.Crop
        )
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun SplashPreview(){
    SplashScreen(nextOnClick = {})
}