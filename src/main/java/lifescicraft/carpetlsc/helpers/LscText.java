package lifescicraft.carpetlsc.helpers;

import carpet.utils.Translations;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

/**
 * Builds translatable components that still read cleanly when the client does not install this mod
 * or when a message is printed to the server console.
 *
 * <p>Clients with the mod resolve the key using their own language pack; vanilla clients and the
 * server console fall back to Carpet's active language ({@code /carpet language}).
 *
 * <p>Kept separate from {@link lifescicraft.carpetlsc.LscTranslations} so client-only installs
 * without {@code fabric-carpet} never touch Carpet classes.
 */
public final class LscText
{
    private LscText()
    {
    }

    public static MutableComponent translatable(String key)
    {
        return Component.translatableWithFallback(key, Translations.tr(key));
    }

    public static MutableComponent translatable(String key, Object... args)
    {
        return Component.translatableWithFallback(key, Translations.tr(key), args);
    }
}
