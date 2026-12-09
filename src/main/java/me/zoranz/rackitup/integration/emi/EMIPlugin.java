package me.zoranz.rackitup.integration.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiStack;
import me.zoranz.rackitup.RackItUp;
import me.zoranz.rackitup.block.MBlocks;
import me.zoranz.rackitup.integration.RecipeUtil;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;

@EmiEntrypoint
public class EMIPlugin implements EmiPlugin {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(RackItUp.MODID, "drying");
    public static final EmiStack RACK = EmiStack.of(MBlocks.OAK_DRYING_RACK.get());
    public static final EmiRecipeCategory DRYING = new EmiRecipeCategory(ID, RACK, RACK);

    @Override
    public void register(EmiRegistry emiRegistry) {
        emiRegistry.addCategory(DRYING);
        emiRegistry.addWorkstation(DRYING, RACK);

        RecipeUtil.getDryingRecipes().forEach(holder ->
                emiRegistry.addRecipe(new EMIDrying(holder.id(), holder.value()))
        );
    }
}
