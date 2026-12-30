package lifescicraft.carpetlsc.helpers;

import carpet.CarpetServer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

/**
 * Who may use the commands this mod adds.
 *
 * <p>Operators (and the server console) are allowed on a dedicated server; a singleplayer world has
 * no operators to speak of, so its owner is allowed.
 */
public final class Permissions
{
    private Permissions()
    {
    }

    public static boolean isOp(CommandSourceStack source)
    {
        MinecraftServer server = CarpetServer.minecraft_server;

        if (server == null)
        {
            return false;
        }

        if (server.isSingleplayer())
        {
            return true;
        }

        if (source.getEntity() == null)
        {
            return source.permissions().hasPermission(net.minecraft.server.permissions.Permissions.COMMANDS_GAMEMASTER);
        }

        return source.getEntity() instanceof ServerPlayer player
                && server.getPlayerList().isOp(player.nameAndId());
    }

    public static Predicate<CommandSourceStack> op()
    {
        return Permissions::isOp;
    }

    public static Predicate<CommandSourceStack> opAnd(BooleanSupplier condition)
    {
        return source -> condition.getAsBoolean() && isOp(source);
    }
}
