package me.zoranz.rackitup.integration.emi;

import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.SlotWidget;
import dev.emi.emi.api.widget.WidgetHolder;
import me.zoranz.rackitup.Config;
import me.zoranz.rackitup.RackItUp;
import me.zoranz.rackitup.recipe.DryingRecipe;
import me.zoranz.rackitup.tag.MTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;

public class EMIDrying extends BasicEmiRecipe {

    private static final ResourceLocation SPRITE = ResourceLocation.fromNamespaceAndPath(RackItUp.MODID, "textures/gui/drying_rack_sprite.png");

    private final int dryingTime;

    public EMIDrying(ResourceLocation id, DryingRecipe recipe) {
        super(EMIPlugin.DRYING, id, 125, 40);
        this.dryingTime = recipe.getDryingTime();
        this.inputs.add(EmiIngredient.of(recipe.getIngredient()));
        this.outputs.add(EmiStack.of(recipe.getResultItem(null)));
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        widgets.addSlot(inputs.get(0), 7, 9).drawBack(false);
        widgets.addSlot(outputs.get(0), 100, 9).recipeContext(this).drawBack(false);
        widgets.addTexture(EmiTexture.EMPTY_ARROW, 51, 10);
        widgets.addTexture(new EmiTexture(SPRITE, 0,0, 16,4, 16,4, 16,4), 8, 9);
        widgets.addTexture(new EmiTexture(SPRITE, 0,0, 16,4, 16,4, 16,4), 101, 9);
        widgets.addText(Component.literal(convertTime(dryingTime)), 51, 3, 0x7E7E7E, false);

        boolean campfireRequired = Config.CONFIG.campfireRequired.get();
        boolean boosting = Config.CONFIG.boosterCampfires.get();

        if(!campfireRequired && !boosting) return;

        SlotWidget slot = widgets.addSlot(EmiIngredient.of(Ingredient.of(MTags.VALID_CAMPFIRES)), 7, 25).drawBack(false);

        if(boosting){
            slot.appendTooltip(Component.translatable("jei.rackitup.drying_speed_mult", Config.CONFIG.campfireBoost.get()).withStyle(ChatFormatting.GOLD));
            double boost = Math.max(1, Config.CONFIG.campfireBoost.get());
            int spedTime = (int) Math.round(dryingTime/boost);
            widgets.addText(Component.literal(convertTime(spedTime)), 29, 31, 0xFF5555, false);
        }
    }

    private String convertTime(int ticks){
        int totalSeconds = ticks/20;
        int hours = totalSeconds/3600;
        int minutes = (totalSeconds%3600)/60;
        int seconds = totalSeconds%60;

        StringBuilder sb = new StringBuilder();
        if(hours>0){
            sb.append(Component.translatable("jei.rackitup.drying_time.hours", hours).getString());
        }
        if(minutes>0){
            sb.append(Component.translatable("jei.rackitup.drying_time.minutes", minutes).getString());
        }
        if(seconds>0 || sb.length()==0){
            sb.append(Component.translatable("jei.rackitup.drying_time.seconds", seconds).getString());
        }

        return sb.toString().trim();
    }

}
