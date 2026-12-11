package com.operationpotato.hypixeltabcompletions.commands

import com.mojang.brigadier.CommandDispatcher
import net.minecraft.commands.arguments.IntegerArgument
import net.minecraft.commands.arguments.StringArgument
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.builder.RequiredArgumentBuilder
import com.mojang.brigadier.tree.LiteralCommandNode
import com.operationpotato.hypixeltabcompletions.utils.Utils
import net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument
import net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.commands.arguments.selector.EntitySelector
import net.minecraft.commands.arguments.EntityArgument

object Friend {
    private val playerArgument: RequiredArgumentBuilder<FabricClientCommandSource, EntitySelector> =
        argument("player", EntityArgument.player())

    private val friendArgument: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("friend", StringArgument.string())

    private val friendNickArguments: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("friend", StringArgument.string()).then(
            argument("nickname", StringArgument.string())
        )

    private val pageArgument: RequiredArgumentBuilder<FabricClientCommandSource, Int> =
        argument("page", IntegerArgument.integer(1))

    private val unknownArgument: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("arg", StringArgument.greedyString())

    private val rawCommandNode: LiteralArgumentBuilder<FabricClientCommandSource> =
        literal("friend")
            .requires(Utils.onHypixel)
            .then(literal("accept").then(playerArgument))
            .then(literal("add").then(playerArgument))
            .then(literal("deny").then(playerArgument))

            .then(literal("best").then(friendArgument))
            .then(literal("remove").then(friendArgument))

            .then(literal("nickname").then(friendNickArguments))

            .then(literal("list")
                .then(pageArgument)
                .then(literal("best").then(pageArgument))
            )
            .then(literal("requests").then(pageArgument))

            .then(literal("removeall").then(unknownArgument))

            .then(literal("help"))
            .then(literal("notifications"))

    @JvmStatic
    val commandNode: LiteralCommandNode<FabricClientCommandSource> = rawCommandNode.build()

    fun registerAliases(dispatcher: CommandDispatcher<FabricClientCommandSource>) {
        dispatcher.register(rawCommandNode)
        dispatcher.register(literal("f").redirect(commandNode))
        dispatcher.register(literal("friends").redirect(commandNode))
    }
}
