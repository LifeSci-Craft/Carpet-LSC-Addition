package lifescicraft.carpetlsc.helpers;

import lifescicraft.carpetlsc.CarpetLscSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * Decides whether a landing may still turn farmland into dirt.
 *
 * <p>{@code noFarmlandTrample} is {@code false} (vanilla), {@code true} (the block never breaks) or
 * a number: that many tramples of the same farmland block are tolerated, and the next one breaks it.
 *
 * <p>The streak is counted per block and expires after {@link #STREAK_TICKS}, so landings spread
 * across a session are never added up the way repeated hops are.
 */
public final class FarmlandTrample
{
    /** 60 seconds: long enough for repeated jumping, short enough not to remember yesterday. */
    private static final int STREAK_TICKS = 1200;

    private static final String SCOPE_ALL = "all";

    private static final int PRUNE_THRESHOLD = 1024;

    private static final Map<Level, Map<BlockPos, Streak>> STREAKS = new WeakHashMap<>();

    private FarmlandTrample()
    {
    }

    /**
     * @return true when vanilla should break the farmland, false when the landing is absorbed.
     */
    public static boolean shouldTrample(Level level, BlockPos pos, Entity entity)
    {
        String mode = CarpetLscSettings.NoFarmlandTrample;

        if ("false".equals(mode))
        {
            return true;
        }

        // The scope only narrows down who is protected; on its own it decides nothing.
        if (!SCOPE_ALL.equals(CarpetLscSettings.NoFarmlandTrampleScope) && !(entity instanceof Player))
        {
            return true;
        }

        if ("true".equals(mode))
        {
            return false;
        }

        int allowed = allowedTramples(mode);

        if (allowed <= 0)
        {
            return true;
        }

        long now = level.getGameTime();
        BlockPos key = pos.immutable();
        Map<BlockPos, Streak> blockStreaks = STREAKS.computeIfAbsent(level, ignored -> new HashMap<>());

        if (blockStreaks.size() > PRUNE_THRESHOLD)
        {
            blockStreaks.values().removeIf(entry -> now - entry.lastTick > STREAK_TICKS);
        }

        Streak streak = blockStreaks.get(key);

        if (streak == null || now - streak.lastTick > STREAK_TICKS)
        {
            streak = new Streak();
        }

        streak.count++;
        streak.lastTick = now;

        if (streak.count > allowed)
        {
            blockStreaks.remove(key);
            return true;
        }

        blockStreaks.put(key, streak);
        return false;
    }

    /** How many landings the farmland survives; {@code false} means it breaks every time. */
    private static int allowedTramples(String mode)
    {
        return switch (mode)
        {
            case "1" -> 1;
            case "3" -> 3;
            case "5" -> 5;
            case "10" -> 10;
            default -> 0;
        };
    }

    private static final class Streak
    {
        private int count;
        private long lastTick;
    }
}
