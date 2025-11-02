package com.damnnnnsam.cobblemonexpall.mod.common.events
import com.cobblemon.mod.common.Cobblemon
import com.cobblemon.mod.common.api.battles.model.actor.ActorType
import com.cobblemon.mod.common.api.Priority
import com.damnnnnsam.cobblemonexpall.mod.common.config.CobblemonConfigManager.config
import com.cobblemon.mod.common.api.events.CobblemonEvents
import com.cobblemon.mod.common.api.events.battles.BattleVictoryEvent
import com.cobblemon.mod.common.battles.pokemon.BattlePokemon
import com.damnnnnsam.cobblemonexpall.mod.common.utils.getActorPokemon

class BattleHandler: EventHandler {

    val PARTICIPATION_MULTIPLIER = 0.5
    override fun registerListeners() {
        CobblemonEvents.BATTLE_VICTORY.subscribe(Priority.LOW) { battleVictoryEvent ->
            onBattleVictory(
                battleVictoryEvent
            )
        }
    }

    fun onBattleVictory(event: BattleVictoryEvent) {

        if(!config.allowExperienceFromPvP && event.battle.isPvP) {
           return
        }

        val defeatedPokemon: List<BattlePokemon> = getActorPokemon(event.losers)
        event.winners.forEach { winner ->
            if(winner.type != ActorType.PLAYER) return@forEach
            winner.pokemonList.forEach { winnerPokemon ->
                if(winnerPokemon.health <= 0) return@forEach
                var winnerPokemonExpTotal = 0
                defeatedPokemon.forEach { defeatedPokemon->
                    if(winnerPokemon.facedOpponents.contains(defeatedPokemon)) return@forEach
                    // Prevent multiple notifications for experience gain by accumulating experience
                    winnerPokemonExpTotal += Cobblemon.experienceCalculator.calculate(winnerPokemon, defeatedPokemon, PARTICIPATION_MULTIPLIER)

                    Cobblemon.evYieldCalculator.calculate(winnerPokemon, defeatedPokemon).forEach { (stat, amount) ->
                        winnerPokemon.effectedPokemon.evs.add(stat, amount)
                    }
                }
                winner.awardExperience(winnerPokemon, winnerPokemonExpTotal)
            }
        }
    }
}