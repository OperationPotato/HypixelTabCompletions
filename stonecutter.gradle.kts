stonecutter active "26.4"

stonecutter parameters {
    replacements {
        string(current.parsed.matches(">26.3")) {
            replace(
                "import net.minecraft.commands.SharedSuggestionProvider",
                "import net.minecraft.commands.suggestions.SuggestionContext"
            )
            replace(
                "SharedSuggestionProvider.suggest",
                "SuggestionContext.suggest"
            )
            replace(
                "StringArgumentType.",
                "StringArgument."
            )
            replace(
                "IntegerArgumentType.",
                "IntegerArgument."
            )
            replace(
                "import com.mojang.brigadier.arguments.IntegerArgumentType",
                "import net.minecraft.commands.arguments.IntegerArgument"
            )
            replace(
                "import com.mojang.brigadier.arguments.StringArgumentType",
                "import net.minecraft.commands.arguments.StringArgument"
            )
        }
    }
}
