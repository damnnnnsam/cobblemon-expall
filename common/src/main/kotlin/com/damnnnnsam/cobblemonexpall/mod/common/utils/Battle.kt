package com.damnnnnsam.cobblemonexpall.mod.common.utils

import com.cobblemon.mod.common.api.battles.model.actor.BattleActor
import com.cobblemon.mod.common.battles.pokemon.BattlePokemon

fun getActorPokemon(actors: List<BattleActor> ): List<BattlePokemon> {
   val actorPokemon: MutableList<BattlePokemon> = mutableListOf()
   actors.forEach { actor->
       actorPokemon += actor.pokemonList
   }
   return actorPokemon
}