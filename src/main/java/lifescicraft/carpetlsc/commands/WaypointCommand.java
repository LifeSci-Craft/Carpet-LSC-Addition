package lifescicraft.carpetlsc.commands;

import com.mojang.brigadier.CommandDispatcher;
import lifescicraft.carpetlsc.helpers.DeathCoordinates;
import lifescicraft.carpetlsc.helpers.Permissions;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;

/** {@code /lscwaypoint}: re-send the waypoint of this player's last death. */
public final class WaypointCommand
{
    private WaypointCommand()
    {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher)
    {
        dispatcher.register(Commands.literal("lscwaypoint")
                .requires(Permissions.op())
                .executes(context -> {
                    ServerPlayer player = context.getSource().getPlayer();
                    if (player == null)
                    {
                        return 0;
                    }
                    DeathCoordinates.resend(player);
                    return 1;
                }));
    }
}
