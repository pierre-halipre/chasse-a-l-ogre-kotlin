/*
 * Copyright 2026 Pierre Halipré
 *
 * This file is part of Chasse à l’ogre.
 *
 * Chasse à l’ogre is free software: you can redistribute it and/or modify it
 * under the terms of the GNU General Public License as published by the Free
 * Software Foundation, either version 3 of the License, or (at your option)
 * any later version.
 *
 * Chasse à l’ogre is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU General Public License for
 * more details.
 *
 * You should have received a copy of the GNU General Public License along with
 * Chasse à l’ogre. If not, see <https://www.gnu.org/licenses/>.
 */

package com.chassealogre

import android.content.Context

class Device(
    wWindow: Int,
    hWindow: Int,
    frameRateInit: Int,
    context: Context,
) {
    val event: Event = Event()
    val clock: Clock = Clock(frameRateInit)
    val design: Design = Design()
    val text: Text = Text()
    var graphic: Graphic = Graphic(wWindow, hWindow)
    val music: Music = Music()
    val background: Background = Background()

    init {
        graphic.fill(R.raw.greyed_out, context)

        addMode0(context)
        addMode1(context)
        addMode2(context)
        addMode3(context)

        music.changeVolume(design)
    }

    fun addMode0(context: Context) {
        design.add()

        text.fill(R.raw.texts_0, context)

        graphic.font.fill(R.raw.font_0, 41, context)
        graphic.pen.fill(R.raw.pen_0, 6, context)

        graphic.border.fill(R.raw.frame_0, 1, context)

        graphic.panel.fill(R.raw.panel_0, 1, context)
        graphic.buttons.fill(R.raw.buttons_0, 1, context)

        graphic.board.fill(R.raw.kingdom_0, 4, context)
        graphic.logger.fill(R.raw.wizard_0, 4, context)
        graphic.zombie.fill(R.raw.monster_0_0, 4, context)
        graphic.vampire.fill(R.raw.monster_0_1, 4, context)
        graphic.skeleton.fill(R.raw.monster_0_2, 4, context)
        graphic.ghost.fill(R.raw.monster_0_3, 4, context)
        graphic.deer.fill(R.raw.human_0_0, 4, context)
        graphic.rabbit.fill(R.raw.human_0_1, 4, context)
        graphic.cherry.fill(R.raw.spell_0, 4, context)
        graphic.fence.fill(R.raw.barricade_0, 3, context)

        music.theme.fill(R.raw.theme_0, 1.0, context)
        music.buttonPause.fill(R.raw.buttons_pause_0, 0.5, context)
        music.buttonResume.fill(R.raw.buttons_resume_0, 0.5, context)

        music.loggerCome.fill(R.raw.wizard_come_0, 0.5, context)
        music.loggerLeave.fill(R.raw.wizard_leave_0, 0.5, context)
        music.friendFall.fill(R.raw.human_fall_0, 0.25, context)
        music.enemyFall.fill(R.raw.monster_fall_0, 0.25, context)
        music.friendCome.fill(R.raw.human_come_0, 0.25, context)
        music.enemyCome.fill(R.raw.monster_come_0, 0.25, context)

        background.fill(255, 241, 210)
    }

    fun addMode1(context: Context) {
        design.add()

        text.fill(R.raw.texts_1, context)

        graphic.font.fill(R.raw.font_1, 41, context)
        graphic.pen.fill(R.raw.pen_1, 6, context)

        graphic.border.fill(R.raw.frame_1, 1, context)

        graphic.panel.fill(R.raw.panel_1, 1, context)
        graphic.buttons.fill(R.raw.buttons_1, 1, context)

        graphic.board.fill(R.raw.kingdom_1, 1, context)
        graphic.logger.fill(R.raw.wizard_1, 3, context)
        graphic.zombie.fill(R.raw.monster_1_0, 3, context)
        graphic.vampire.fill(R.raw.monster_1_1, 3, context)
        graphic.skeleton.fill(R.raw.monster_1_2, 3, context)
        graphic.ghost.fill(R.raw.monster_1_3, 3, context)
        graphic.deer.fill(R.raw.human_1_0, 3, context)
        graphic.rabbit.fill(R.raw.human_1_1, 3, context)
        graphic.cherry.fill(R.raw.spell_1, 5, context)
        graphic.fence.fill(R.raw.barricade_1, 3, context)

        music.theme.fill(R.raw.theme_1, 0.75, context)
        music.buttonPause.fill(R.raw.buttons_pause_1, 0.75, context)
        music.buttonResume.fill(R.raw.buttons_resume_1, 0.75, context)

        music.loggerCome.fill(R.raw.wizard_come_1, 0.75, context)
        music.loggerLeave.fill(R.raw.wizard_leave_1, 0.75, context)
        music.friendFall.fill(R.raw.human_fall_1, 0.25, context)
        music.enemyFall.fill(R.raw.monster_fall_1, 0.25, context)
        music.friendCome.fill(R.raw.human_come_1, 0.25, context)
        music.enemyCome.fill(R.raw.monster_come_1, 0.25, context)

        background.fill(192, 232, 148)
    }

    fun addMode2(context: Context) {
        design.add()

        text.fill(R.raw.texts_2, context)

        graphic.font.fill(R.raw.font_2, 41, context)
        graphic.pen.fill(R.raw.pen_2, 6, context)

        graphic.border.fill(R.raw.frame_2, 1, context)

        graphic.panel.fill(R.raw.panel_2, 1, context)
        graphic.buttons.fill(R.raw.buttons_2, 1, context)

        graphic.board.fill(R.raw.kingdom_2, 1, context)
        graphic.logger.fill(R.raw.wizard_2, 4, context)
        graphic.zombie.fill(R.raw.monster_2_0, 4, context)
        graphic.vampire.fill(R.raw.monster_2_1, 4, context)
        graphic.skeleton.fill(R.raw.monster_2_2, 4, context)
        graphic.ghost.fill(R.raw.monster_2_3, 4, context)
        graphic.deer.fill(R.raw.human_2_0, 4, context)
        graphic.rabbit.fill(R.raw.human_2_1, 4, context)
        graphic.cherry.fill(R.raw.spell_2, 2, context)
        graphic.fence.fill(R.raw.barricade_2, 3, context)

        music.theme.fill(R.raw.theme_2, 0.75, context)
        music.buttonPause.fill(R.raw.buttons_pause_2, 1.0, context)
        music.buttonResume.fill(R.raw.buttons_resume_2, 1.0, context)

        music.loggerCome.fill(R.raw.wizard_come_2, 0.5, context)
        music.loggerLeave.fill(R.raw.wizard_leave_2, 0.5, context)
        music.friendFall.fill(R.raw.human_fall_2, 0.5, context)
        music.enemyFall.fill(R.raw.monster_fall_2, 0.5, context)
        music.friendCome.fill(R.raw.human_come_2, 0.5, context)
        music.enemyCome.fill(R.raw.monster_come_2, 0.5, context)

        background.fill(255, 155, 201)
    }

    fun addMode3(context: Context) {
        design.add()

        text.fill(R.raw.texts_3, context)

        graphic.font.fill(R.raw.font_3, 41, context)
        graphic.pen.fill(R.raw.pen_3, 6, context)

        graphic.border.fill(R.raw.frame_3, 1, context)

        graphic.panel.fill(R.raw.panel_3, 1, context)
        graphic.buttons.fill(R.raw.buttons_3, 1, context)

        graphic.board.fill(R.raw.kingdom_3, 3, context)
        graphic.logger.fill(R.raw.wizard_3, 3, context)
        graphic.zombie.fill(R.raw.monster_3_0, 3, context)
        graphic.vampire.fill(R.raw.monster_3_1, 3, context)
        graphic.skeleton.fill(R.raw.monster_3_2, 3, context)
        graphic.ghost.fill(R.raw.monster_3_3, 3, context)
        graphic.deer.fill(R.raw.human_3_0, 3, context)
        graphic.rabbit.fill(R.raw.human_3_1, 3, context)
        graphic.cherry.fill(R.raw.spell_3, 3, context)
        graphic.fence.fill(R.raw.barricade_3, 3, context)

        music.theme.fill(R.raw.theme_3, 1.0, context)
        music.buttonPause.fill(R.raw.buttons_pause_3, 1.0, context)
        music.buttonResume.fill(R.raw.buttons_resume_3, 1.0, context)

        music.loggerCome.fill(R.raw.wizard_come_3, 1.0, context)
        music.loggerLeave.fill(R.raw.wizard_leave_3, 1.0, context)
        music.friendFall.fill(R.raw.human_fall_3, 1.0, context)
        music.enemyFall.fill(R.raw.monster_fall_3, 1.0, context)
        music.friendCome.fill(R.raw.human_come_3, 1.0, context)
        music.enemyCome.fill(R.raw.monster_come_3, 1.0, context)

        background.fill(255, 255, 204)
    }
}
