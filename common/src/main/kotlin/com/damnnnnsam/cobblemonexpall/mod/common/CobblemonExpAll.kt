package com.damnnnnsam.cobblemonexpall.mod.common

import com.mojang.logging.LogUtils.getLogger
import com.damnnnnsam.cobblemonexpall.mod.common.events.BattleHandler
import org.slf4j.Logger

object CobblemonExpAll {
    const val MOD_ID = "cobblemonexpall"
    const val VERSION = "1.0.0"

    val LOGGER: Logger = getLogger()
    val battleHandler: BattleHandler = BattleHandler()

    fun init() {
        LOGGER.info("REGISTERING EVENT HANDLERS")
        battleHandler.registerListeners()
    }
}