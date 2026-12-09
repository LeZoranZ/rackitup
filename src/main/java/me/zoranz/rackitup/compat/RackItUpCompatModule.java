package me.zoranz.rackitup.compat;

import me.zoranz.rackitup.RackItUp;
import me.zoranz.rackitup.block.DryingRackBlock;
import me.zoranz.rackitup.block.MBlocks;
import me.zoranz.rackitup.block.entity.MBlockEntities;
import me.zoranz.rackitup.tab.MTabs;
import net.mehvahdjukaar.every_compat.EveryCompat;
import net.mehvahdjukaar.every_compat.api.ECPlugin;
import net.mehvahdjukaar.every_compat.api.SimpleEntrySet;
import net.mehvahdjukaar.every_compat.api.SimpleModule;
import net.mehvahdjukaar.every_compat.modules.EveryCompatModule;
import net.mehvahdjukaar.moonlight.api.set.wood.VanillaWoodTypes;
import net.mehvahdjukaar.moonlight.api.set.wood.WoodType;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public class RackItUpCompatModule extends EveryCompatModule {
    public final SimpleEntrySet<WoodType, Block> dryingRack;

    public RackItUpCompatModule() {
        super(RackItUp.MODID, "riu", EveryCompat.MOD_ID);

        dryingRack = SimpleEntrySet.builder(
                        WoodType.class,
                        "drying_rack",
                        MBlocks.OAK_DRYING_RACK,
                        () -> VanillaWoodTypes.OAK,
                        woodType -> new DryingRackBlock(
                                Utils.copyPropertySafe(woodType.planks)
                                        .strength(1.0F)
                                        .noOcclusion()
                        )
                )
                .addTile(MBlockEntities.DRYING_RACK)
                .defaultRecipe()
                .addTag(ResourceLocation.withDefaultNamespace("mineable/axe"), Registries.BLOCK)
                .addTag(ResourceLocation.fromNamespaceAndPath(RackItUp.MODID, "drying_racks"), Registries.BLOCK)
                .setTab(MTabs.RACK_IT_UP)
                .build();

        this.addEntry(dryingRack);
    }
}
