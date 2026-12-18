package com.example.tictactoe.ui.preview

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview

// One annotation that shows a composable in 7 setups at once.
// Put @ThemePreviews on a preview function instead of repeating @Preview 7 times.
@Preview(name = "Light")
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Hebrew RTL", locale = "iw")
@Preview(name = "Font 200%", fontScale = 2f)
@Preview(name = "Small phone", widthDp = 320, heightDp = 568)
@Preview(name = "Landscape", widthDp = 800, heightDp = 360)
@Preview(name = "Tablet", device = Devices.TABLET)
annotation class ThemePreviews
