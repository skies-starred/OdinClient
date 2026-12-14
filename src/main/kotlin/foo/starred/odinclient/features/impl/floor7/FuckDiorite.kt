/**
 * Taken from OdinClient 1.8.9
 * odtheking's BSD-3 Clause License applies to this file.
 *
 * BSD 3-Clause License
 *
 * Copyright (c) 2023-2025, odtheking
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 *
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * 3. Neither the name of the copyright holder nor the names of its
 *    contributors may be used to endorse or promote products derived from
 *    this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package foo.starred.odinclient.features.impl.floor7

import com.odtheking.odin.clickgui.settings.RenderableSetting.Companion.withDependency
import com.odtheking.odin.clickgui.settings.impl.BooleanSetting
import com.odtheking.odin.clickgui.settings.impl.SelectorSetting
import com.odtheking.odin.events.TickEvent
import com.odtheking.odin.events.core.on
import com.odtheking.odin.features.Module
import com.odtheking.odin.utils.equalsOneOf
import com.odtheking.odin.utils.skyblock.dungeon.DungeonUtils
import com.odtheking.odin.utils.skyblock.dungeon.M7Phases
import foo.starred.kontext.abstraction.client.extension.client
import foo.starred.odinclient.api.category.OdinClientCategory
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.Blocks

object FuckDiorite : Module(
    name = "Fuck Diorite",
    description = "Replaces the pillars in the storm fight with glass.",
    category = OdinClientCategory.CHEATS
) {
    private val GLASS_STATE = Blocks.GLASS.defaultBlockState()
    private val STAINED_GLASS_BLOCKS = arrayOf(
        Blocks.STAINED_GLASS.white(),
        Blocks.STAINED_GLASS.orange(),
        Blocks.STAINED_GLASS.magenta(),
        Blocks.STAINED_GLASS.lightBlue(),
        Blocks.STAINED_GLASS.yellow(),
        Blocks.STAINED_GLASS.lime(),
        Blocks.STAINED_GLASS.pink(),
        Blocks.STAINED_GLASS.gray(),
        Blocks.STAINED_GLASS.lightGray(),
        Blocks.STAINED_GLASS.cyan(),
        Blocks.STAINED_GLASS.purple(),
        Blocks.STAINED_GLASS.blue(),
        Blocks.STAINED_GLASS.brown(),
        Blocks.STAINED_GLASS.green(),
        Blocks.STAINED_GLASS.red(),
        Blocks.STAINED_GLASS.black()
    )

    private val pillarBasedColor by BooleanSetting("Pillar Based", true, desc = "Swaps the diorite in the pillar to a corresponding color.").withDependency { !schitzo }
    private val colorIndex by SelectorSetting("Color", GlassColor.NONE, desc = "Color for the stained glass.").withDependency { !pillarBasedColor && !schitzo }

    private val schitzo by BooleanSetting("Schitzo mode", false, desc = "Schtizoing.")

    private val pillars = arrayOf(BlockPos(46, 169, 41), BlockPos(46, 169, 65), BlockPos(100, 169, 65), BlockPos(100, 169, 41))
    private val pillarColors = intArrayOf(5, 4, 10, 14)

    private val coordinates: Array<Set<BlockPos>> = Array(4) { pillarIndex ->
        val pillar = pillars[pillarIndex]
        buildSet {
            for (dx in (pillar.x - 3)..(pillar.x + 3))
                for (dy in pillar.y..(pillar.y + 37))
                    for (dz in (pillar.z - 3)..(pillar.z + 3))
                        add(BlockPos(dx, dy, dz))
        }
    }

    init {
        on<TickEvent.End> {
            if (DungeonUtils.getF7Phase() == M7Phases.P2) replaceDiorite()
        }
    }

    private fun replaceDiorite() {
        val level = client.level ?: return

        for ((index, coordinateSet) in coordinates.withIndex()) {
            for (pos in coordinateSet) {
                val state = level.getBlockState(pos)

                if (state.block.equalsOneOf(Blocks.DIORITE, Blocks.POLISHED_DIORITE)) {
                    setGlass(pos, index)
                }
            }
        }
    }

    private fun setGlass(pos: BlockPos, pillarIndex: Int) {
        val newState = when {
            schitzo -> STAINED_GLASS_BLOCKS.random().defaultBlockState()
            pillarBasedColor -> STAINED_GLASS_BLOCKS[pillarColors[pillarIndex]].defaultBlockState()
            colorIndex != GlassColor.NONE -> STAINED_GLASS_BLOCKS[colorIndex.ordinal - 1].defaultBlockState()
            else -> GLASS_STATE
        }

        client.level?.setBlock(pos, newState, 3)
    }

    @Suppress("Unused")
    private enum class GlassColor {
        NONE, WHITE, ORANGE, MAGENTA, LIGHT_BLUE, YELLOW, LIME, PINK,
        GRAY, LIGHT_GRAY, CYAN, PURPLE, BLUE, BROWN, GREEN, RED, BLACK
    }
}
