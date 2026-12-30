package lifescicraft.carpetlsc.helpers;

import carpet.utils.CommandHelper;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.PermissionCheck;

import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

/**
 * Who may use the commands this mod adds.
 *
 * <p>Minecraft 26.4 requires command node predicates to be {@code PermissionProviderCheck}
 * instances rather than arbitrary lambdas. All helpers here return compatible predicates built on
 * top of vanilla's {@link Commands#hasPermission} and Carpet's {@link CommandHelper}.
 */
public final class Permissions
{
    private Permissions()
    {
    }

    /** Requires operator / gamemaster permission (console and OP players pass). */
    public static Predicate<CommandSourceStack> op()
    {
        return Commands.hasPermission(new PermissionCheck.Require(
                net.minecraft.server.permissions.Permissions.COMMANDS_GAMEMASTER));
    }

    /** Requires both the given Carpet rule condition and operator permission. */
    public static Predicate<CommandSourceStack> opAnd(BooleanSupplier condition)
    {
        return CommandHelper.andRequirements(CommandHelper.requireCondition(condition), op());
    }
}
