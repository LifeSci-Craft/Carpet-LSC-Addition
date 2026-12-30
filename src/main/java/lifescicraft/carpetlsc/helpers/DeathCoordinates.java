package lifescicraft.carpetlsc.helpers;

import lifescicraft.carpetlsc.CarpetLscSettings;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

/**
 * Announces where a player died.
 *
 * <p>{@code deathCoordinates} is a three-state rule rather than a switch: {@code off},
 * {@code self} or {@code broadcast}. {@code self} is the privacy-friendly default for a public
 * server, because it only tells the player who already knows they died.
 *
 * <p>The message carries a clickable "get waypoint" button that runs {@code /lscwaypoint}, which
 * sends Xaero's chat-share waypoint string so Xaero's client intercepts it and offers to add the
 * waypoint. Clients without Xaero simply see the plain share line.
 */
public final class DeathCoordinates
{
    public static final String OFF = "off";
    public static final String SELF = "self";
    public static final String BROADCAST = "broadcast";

    /** Xaero colour id 12, red. */
    private static final int WAYPOINT_COLOR = 12;

    private static final String WAYPOINT_SYMBOL = "D";

    /** Where each player died last, so the button can resend the waypoint later. */
    private static final java.util.Map<java.util.UUID, BlockPos> LAST_DEATH =
            new java.util.concurrent.ConcurrentHashMap<>();

    private DeathCoordinates()
    {
    }

    public static void announce(ServerPlayer player)
    {
        String mode = CarpetLscSettings.DeathCoordinates;

        if (OFF.equals(mode))
        {
            return;
        }

        BlockPos pos = player.blockPosition();
        Level level = player.level();

        Component message = Component.translatable(
                "carpet-lsc-addition.death.coordinates",
                player.getDisplayName(),
                coordinates(pos),
                dimension(level),
                waypointButton());

        LAST_DEATH.put(player.getUUID(), pos.immutable());

        if (SELF.equals(mode))
        {
            player.sendSystemMessage(message);
        }
        else
        {
            level.getServer().getPlayerList().broadcastSystemMessage(message, false);
        }
    }

    private static Component coordinates(BlockPos pos)
    {
        return Component.literal(pos.getX() + ", " + pos.getY() + ", " + pos.getZ())
                .withStyle(ChatFormatting.YELLOW);
    }

    private static Component dimension(Level level)
    {
        Identifier id = level.dimension().identifier();
        String path = id.getPath();

        if (!isVanillaDimension(path))
        {
            // A datapack dimension has no translation of its own, so show the raw id.
            return Component.literal(id.toString()).withStyle(dimensionColor(path));
        }

        return Component.translatable("carpet-lsc-addition.dimension." + path)
                .withStyle(dimensionColor(path));
    }

    private static boolean isVanillaDimension(String path)
    {
        return "overworld".equals(path) || "the_nether".equals(path) || "the_end".equals(path);
    }

    private static ChatFormatting dimensionColor(String path)
    {
        return switch (path)
        {
            case "the_nether" -> ChatFormatting.RED;
            case "the_end" -> ChatFormatting.LIGHT_PURPLE;
            default -> ChatFormatting.GREEN;
        };
    }

    /**
     * Sends Xaero's chat-share line for the player's last death.
     *
     * <p>Runs from the {@code [get waypoint]} button. Xaero splits the string on ':' and expects at
     * least nine fields; {@code Internal} means whichever world the client is currently in.
     */
    public static void resend(ServerPlayer player)
    {
        BlockPos pos = LAST_DEATH.get(player.getUUID());

        if (pos != null)
        {
            player.sendSystemMessage(shareLine(pos));
        }
    }

    private static Component shareLine(BlockPos pos)
    {
        String name = "Death(" + pos.getX() + "," + pos.getY() + "," + pos.getZ() + ")";

        return Component.literal("xaero-waypoint:" + name + ":" + WAYPOINT_SYMBOL
                + ":" + pos.getX() + ":" + pos.getY() + ":" + pos.getZ()
                + ":" + WAYPOINT_COLOR + ":false:0:Internal");
    }

    private static Component waypointButton()
    {
        Style style = Style.EMPTY
                .withColor(ChatFormatting.AQUA)
                .withUnderlined(true)
                .withClickEvent(new ClickEvent.RunCommand("/lscwaypoint"))
                .withHoverEvent(new HoverEvent.ShowText(
                        Component.translatable("carpet-lsc-addition.death.addWaypoint.hover")));

        return Component.translatable("carpet-lsc-addition.death.addWaypoint").withStyle(style);
    }
}
