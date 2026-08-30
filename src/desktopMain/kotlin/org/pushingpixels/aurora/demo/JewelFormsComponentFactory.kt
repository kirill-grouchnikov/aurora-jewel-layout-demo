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

import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.jetbrains.jewel.foundation.theme.JewelTheme
import org.jetbrains.jewel.ui.Orientation
import org.jetbrains.jewel.ui.component.ActionButton
import org.jetbrains.jewel.ui.component.Divider
import org.jetbrains.jewel.ui.component.Icon
import org.jetbrains.jewel.ui.component.Text
import org.jetbrains.jewel.ui.theme.checkboxStyle
import org.pushingpixels.aurora.layout.ComponentLambda
import org.pushingpixels.aurora.layout.Sizes
import org.pushingpixels.aurora.layout.factories.ComponentFactory

class JewelFormsComponentFactory : ComponentFactory {
    override fun createLabel(text: String): ComponentLambda {
        return { builderModifier ->
            Text(modifier = builderModifier, text = text, style = JewelTheme.defaultTextStyle)
        }
    }

    override fun createButton(
        text: String,
        icon: Painter?,
        action: () -> Unit,
        isEnabled: Boolean
    ): ComponentLambda {
        return { builderModifier ->
            ActionButton(modifier = builderModifier, onClick = action) {
                if (icon != null) {
                    Icon(painter = icon, contentDescription = text, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                }
                Text(text = text, style = JewelTheme.defaultTextStyle)
            }
        }
    }

    override fun createReadOnlyLabel(text: String): ComponentLambda {
        return { builderModifier ->
            Text(
                modifier = builderModifier,
                text = text,
                color = JewelTheme.checkboxStyle.colors.contentDisabled,
                style = JewelTheme.defaultTextStyle
            )
        }
    }

    override fun createTitle(text: String): ComponentLambda {
        return { builderModifier ->
            Text(
                modifier = builderModifier,
                text = text,
                style = JewelTheme.defaultTextStyle.copy(fontWeight = FontWeight.Bold)
            )
        }
    }

    override fun createHeaderLabel(text: String): ComponentLambda {
        return { builderModifier ->
            Text(
                modifier = builderModifier,
                text = text,
                style = JewelTheme.defaultTextStyle.copy(fontWeight = FontWeight.Bold)
            )
        }
    }

    override fun createSeparator(text: String, arrangement: Arrangement.Horizontal): ComponentLambda {
        return { builderModifier ->
            when (arrangement) {
                Arrangement.Start ->
                    Row(modifier = builderModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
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

                Arrangement.End ->
                    Row(modifier = builderModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Divider(
                            orientation = Orientation.Horizontal,
                            modifier = Modifier.weight(1.0f, fill = true).padding(top = 2.dp)
                        )

                        Spacer(modifier = Modifier.width(Sizes.DluX1.toDp()))

                        Text(
                            modifier = Modifier,
                            text = text,
                            style = JewelTheme.defaultTextStyle.copy(fontWeight = FontWeight.Bold)
                        )
                    }

                Arrangement.Center ->
                    Row(modifier = builderModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Divider(
                            orientation = Orientation.Horizontal,
                            modifier = Modifier.weight(1.0f, fill = true).padding(top = 2.dp)
                        )

                        Spacer(modifier = Modifier.width(Sizes.DluX3.toDp()))

                        Text(
                            modifier = Modifier,
                            text = text,
                            style = JewelTheme.defaultTextStyle.copy(fontWeight = FontWeight.Bold)
                        )

                        Spacer(modifier = Modifier.width(Sizes.DluX3.toDp()))

                        Divider(
                            orientation = Orientation.Horizontal,
                            modifier = Modifier.weight(1.0f, fill = true).padding(top = 2.dp)
                        )
                    }
            }
        }
    }
}