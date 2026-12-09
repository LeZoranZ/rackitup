package me.zoranz.rackitup.compat;

import me.zoranz.rackitup.RackItUp;
import net.mehvahdjukaar.every_compat.EveryCompat;
import net.mehvahdjukaar.every_compat.api.ECPlugin;
import net.mehvahdjukaar.every_compat.api.EveryCompatPlugin;
import net.mehvahdjukaar.every_compat.api.PluginEvent;

@ECPlugin
public final class ModCompat implements EveryCompatPlugin {

    @Override
    public String getModId() {
        return RackItUp.MODID;
    }

    @Override
    public void register(PluginEvent pluginEvent) {
        pluginEvent.addModule(EveryCompat.MOD_ID, ()-> RackItUpCompatModule.class);
    }
}
