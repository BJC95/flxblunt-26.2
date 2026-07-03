package net.fluxedmod.blunt.datagen;

import net.fluxedmod.blunt.FluxedBlunts;
import net.fluxedmod.blunt.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, FluxedBlunts.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        /* ITEMS */
        itemModels.generateFlatItem(ModItems.CIGARETTE_BUTT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CIGARETTE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LIT_CIGARETTE.get(), ModelTemplates.FLAT_ITEM);
    }
}
