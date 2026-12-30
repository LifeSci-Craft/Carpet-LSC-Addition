package lifescicraft.carpetlsc.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import lifescicraft.carpetlsc.helpers.BoostConfig;
import lifescicraft.carpetlsc.helpers.LscText;
import lifescicraft.carpetlsc.helpers.Permissions;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DoubleArgument;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.suggestions.SuggestLiteralString;
import net.minecraft.network.chat.Component;

/** {@code /lsc <vehicle> <value> <number>}: tunes the boost values at runtime. */
public final class LscCommand
{
    private static final SuggestionProvider<CommandSourceStack> VEHICLES =
            SuggestLiteralString.suggestLiteral(BoostConfig.VEHICLES);

    private static final SuggestionProvider<CommandSourceStack> VARIABLES =
            SuggestLiteralString.suggestLiteral(BoostConfig.VARIABLES);

    private LscCommand()
    {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher)
    {
        dispatcher.register(Commands.literal("lsc")
                .requires(Permissions.op())
                .executes(context -> list(context.getSource()))
                .then(Commands.argument("vehicle", StringArgument.word())
                        .suggests(VEHICLES)
                        .then(Commands.argument("value", StringArgument.word())
                                .suggests(VARIABLES)
                                .then(Commands.argument("number", DoubleArgument.doubleArg())
                                        .executes(LscCommand::set)))));
    }

    private static int set(CommandContext<CommandSourceStack> context)
    {
        String vehicle = StringArgument.getString(context, "vehicle");
        String value = StringArgument.getString(context, "value");
        double number = DoubleArgument.getDouble(context, "number");

        if (!BoostConfig.set(vehicle, value, number))
        {
            context.getSource().sendFailure(LscText.translatable("carpet-lsc-addition.lsc.invalid",
                    vehicle, value, number));
            return 0;
        }

        context.getSource().sendSuccess(() -> LscText.translatable("carpet-lsc-addition.lsc.set",
                vehicle, value, number), false);
        return 1;
    }

    private static int list(CommandSourceStack source)
    {
        for (String vehicle : BoostConfig.VEHICLES)
        {
            source.sendSuccess(() -> Component.literal(vehicle
                    + ": acceleration=" + BoostConfig.acceleration(vehicle)
                    + " duration=" + BoostConfig.get(vehicle, "duration")
                    + " decay=" + BoostConfig.decay(vehicle)), false);
        }

        return 1;
    }
}
