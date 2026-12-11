package com.operationpotato.hypixeltabcompletions.commands

import net.minecraft.commands.arguments.StringArgument
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.builder.RequiredArgumentBuilder
import com.mojang.brigadier.tree.LiteralCommandNode
import com.operationpotato.hypixeltabcompletions.utils.Utils
import net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument
import net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.commands.suggestions.SuggestionContext

object Status {
    private val options = listOf("online", "away", "busy", "offline")

    private val statusSuggestions: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("status", StringArgument.string()).suggests { _, builder ->
            SuggestionContext.suggest(options, builder)
        }

    private val rawCommandNode: LiteralArgumentBuilder<FabricClientCommandSource> =
        literal("status")
            .requires(Utils.onHypixel)
            .then(statusSuggestions)

    @JvmStatic
    val commandNode: LiteralCommandNode<FabricClientCommandSource> = rawCommandNode.build()
}
