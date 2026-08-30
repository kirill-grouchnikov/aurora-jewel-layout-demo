/*
 * Copyright (c) 2020-2026 Aurora, Kirill Grouchnikov. All Rights Reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *  o Redistributions of source code must retain the above copyright notice,
 *    this list of conditions and the following disclaimer.
 *
 *  o Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 *  o Neither the name of the copyright holder nor the names of
 *    its contributors may be used to endorse or promote products derived
 *    from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR
 * PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR
 * CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL,
 * EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
 * PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS;
 * OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY,
 * WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE
 * OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE,
 * EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.pushingpixels.aurora.demo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.jewel.foundation.theme.JewelTheme
import org.jetbrains.jewel.intui.standalone.theme.IntUiTheme
import org.jetbrains.jewel.intui.standalone.theme.darkThemeDefinition
import org.jetbrains.jewel.intui.standalone.theme.default
import org.jetbrains.jewel.intui.window.decoratedWindow
import org.jetbrains.jewel.intui.window.styling.dark
import org.jetbrains.jewel.ui.ComponentStyling
import org.jetbrains.jewel.ui.Orientation
import org.jetbrains.jewel.ui.component.Divider
import org.jetbrains.jewel.ui.component.Text
import org.jetbrains.jewel.ui.component.TextField
import org.jetbrains.jewel.window.DecoratedWindow
import org.jetbrains.jewel.window.TitleBar
import org.jetbrains.jewel.window.newFullscreenControls
import org.jetbrains.jewel.window.styling.DecoratedWindowStyle
import org.jetbrains.jewel.window.styling.TitleBarStyle
import org.pushingpixels.aurora.demo.resources.*
import org.pushingpixels.aurora.layout.FormLayout
import org.pushingpixels.aurora.layout.FormLayoutDebugConfiguration
import org.pushingpixels.aurora.layout.Sizes
import org.pushingpixels.aurora.layout.factories.Paddings

fun main() = application {
    val state = rememberWindowState(
        placement = WindowPlacement.Floating,
        position = WindowPosition.Aligned(Alignment.Center),
        size = DpSize(500.dp, 230.dp)
    )

    IntUiTheme(
        theme = JewelTheme.darkThemeDefinition(),
        styling = ComponentStyling.default().decoratedWindow(
            titleBarStyle = TitleBarStyle.dark(),
            windowStyle = DecoratedWindowStyle.dark()
        )) {
        DecoratedWindow(
            title = "Jewel FormLayout Demo",
            state = state,
            onCloseRequest = ::exitApplication
        ) {
            TitleBar(Modifier.newFullscreenControls()) {
                Text("Jewel FormLayout Demo")
            }
            JewelFormCortex {
                FormLayout(
                    modifier = Modifier.fillMaxSize().background(JewelTheme.globalColors.panelBackground).padding(Paddings.Dialog),
                    encodedColumnSpecs = "end:pref, 4dlu, pref:grow, 4dlu, end:pref, 4dlu, pref:grow",
                    encodedRowSpecs = "p, 2dlu, p, 2dlu, p, 2dlu, p, 2dlu, p, 2dlu, p",
                    colGroupIndices = arrayOf(intArrayOf(1, 5), intArrayOf(3, 7)),
                    debugConfiguration = FormLayoutDebugConfiguration(
                        gridColor = Color.Magenta,
                        paintUnderContent = false,
                        paintDiagonals = false
                    )
                ) {
                    Separator(
                        text = stringResource(Res.string.general),
                        modifier = Modifier.xyw(col = 1, row = 1, colSpan = 7),
                    )

                    Text(text = stringResource(Res.string.company), modifier = Modifier.xy(1, 3))
                    TextField(state = rememberTextFieldState(), modifier = Modifier.xyw(3, 3, 5))

                    Text(text = stringResource(Res.string.contact), modifier = Modifier.xy(1, 5))
                    TextField(state = rememberTextFieldState(), modifier = Modifier.xyw(3, 5, 5))

                    Separator(
                        text = stringResource(Res.string.propeller),
                        modifier = Modifier.xyw(col = 1, row = 7, colSpan = 7),
                    )

                    Text(text = stringResource(Res.string.powerTakeIn), modifier = Modifier.xy(1, 9))
                    TextField(state = rememberTextFieldState(), modifier = Modifier.xyw(3, 9))

                    Text(text = stringResource(Res.string.power), modifier = Modifier.xy(5, 9))
                    TextField(state = rememberTextFieldState(), modifier = Modifier.xyw(7, 9))

                    Text(text = stringResource(Res.string.radius), modifier = Modifier.xy(1, 11))
                    TextField(state = rememberTextFieldState(), modifier = Modifier.xyw(3, 11))

                    Text(text = stringResource(Res.string.diameter), modifier = Modifier.xy(5, 11))
                    TextField(state = rememberTextFieldState(), modifier = Modifier.xyw(7, 11))

                }
            }
        }
    }
}

@Composable
private fun Separator(modifier: Modifier, text: String) {
    Row(modifier = modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(
            modifier = Modifier,
            text = text,
            style = JewelTheme.defaultTextStyle.copy(fontWeight = FontWeight.Bold)
        )

        Spacer(modifier = Modifier.width(Sizes.DluX1.toDp()))

        Divider(
            orientation = Orientation.Horizontal,
            modifier = Modifier.weight(1.0f, fill = true).padding(top = 2.dp)
        )
    }
}
