package com.operationpotato.hypixeltabcompletions.commands

import com.mojang.brigadier.CommandDispatcher
import net.minecraft.commands.arguments.StringArgument
import net.minecraft.commands.arguments.IntegerArgument
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.builder.RequiredArgumentBuilder
import com.mojang.brigadier.tree.LiteralCommandNode
import com.operationpotato.hypixeltabcompletions.utils.Utils
import net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument
import net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.commands.arguments.selector.EntitySelector
import net.minecraft.commands.arguments.EntityArgument

object Guild {
    private val messageArgument: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("message", StringArgument.greedyString())

    private val guildNameArgument: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("name", StringArgument.greedyString())

    private val unknownArgument: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("argument", StringArgument.greedyString())

    private val playerArgument: RequiredArgumentBuilder<FabricClientCommandSource, EntitySelector> =
        argument("player", EntityArgument.player())

    private val pageArgument: RequiredArgumentBuilder<FabricClientCommandSource, Int> =
        argument("page", IntegerArgument.integer(1))

    private val memberArgument: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("member", StringArgument.string())

    private val memberRankArguments: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("member", StringArgument.string()).then(
            argument("rank", StringArgument.greedyString())
        )

    private val memberKickReasonArguments: RequiredArgumentBuilder<FabricClientCommandSource, String> =
        argument("member", StringArgument.string()).then(
            argument("reason", StringArgument.greedyString())
        )

    private val rawCommandNode: LiteralArgumentBuilder<FabricClientCommandSource> =
        literal("guild")
            .requires(Utils.onHypixel)
            .then(literal("chat").then(messageArgument))
            .then(literal("officerchat").then(messageArgument))

            .then(literal("create").then(guildNameArgument))
            .then(literal("rename").then(guildNameArgument))
            .then(literal("join").then(guildNameArgument))
            .then(literal("accept").then(guildNameArgument))

            .then(literal("invite").then(playerArgument))

            .then(literal("demote").then(memberArgument))
            .then(literal("promote").then(memberArgument))
            .then(literal("transfer").then(memberArgument))
            .then(literal("member").then(memberArgument))

            .then(literal("kick").then(memberKickReasonArguments))

            .then(literal("setrank").then(memberRankArguments))

            .then(literal("mute").then(memberArgument))
            .then(literal("unmute").then(memberArgument))

            .then(literal("top").then(pageArgument))
            .then(literal("log").then(pageArgument))

            // default to greedy
            .then(literal("disband").then(unknownArgument))
            .then(literal("permissions").then(unknownArgument))
            .then(literal("settings").then(unknownArgument))
            .then(literal("slow").then(unknownArgument))
            .then(literal("tag").then(unknownArgument))
            .then(literal("tagcolor").then(unknownArgument))
            .then(literal("leave").then(unknownArgument))

            .then(literal("discord"))
            .then(literal("help"))
            .then(literal("history"))
            .then(literal("info"))
            .then(literal("members"))
            .then(literal("menu"))
            .then(literal("motd"))
            .then(literal("mypermissions"))
            .then(literal("notifications"))
            .then(literal("online"))
            .then(literal("onlinemode"))
            .then(literal("party"))
            .then(literal("quest"))
            .then(literal("toggle"))

    @JvmStatic
    val commandNode: LiteralCommandNode<FabricClientCommandSource> = rawCommandNode.build()

    private val aliasRawCommandNode = literal("g").redirect(commandNode)

    @JvmStatic
    val aliasCommandNode: LiteralCommandNode<FabricClientCommandSource> = aliasRawCommandNode.build()

    fun registerAliases(dispatcher: CommandDispatcher<FabricClientCommandSource>) {
        dispatcher.register(rawCommandNode)
        dispatcher.register(literal("g").redirect(commandNode))
    }
}
