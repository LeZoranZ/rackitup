package me.creeperscrown.rackitup.integration.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import me.creeperscrown.rackitup.MTags;
import me.creeperscrown.rackitup.RackItUp;
import me.creeperscrown.rackitup.integration.RecipeUtil;
import net.minecraft.resources.ResourceLocation;

@EmiEntrypoint
public class EMIPlugin implements EmiPlugin {
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(RackItUp.MODID, "drying");
    public static final EmiIngredient RACKS = EmiIngredient.of(MTags.DRYING_RACKS);
    public static final EmiRecipeCategory DRYING = new EmiRecipeCategory(ID, RACKS, RACKS);

    @Override
    public void register(EmiRegistry emiRegistry) {
        emiRegistry.addCategory(DRYING);
        emiRegistry.addWorkstation(DRYING, RACKS);

        RecipeUtil.getDryingRecipes().forEach(recipe ->
                emiRegistry.addRecipe(new EMIDrying(recipe))
        );
    }

}
