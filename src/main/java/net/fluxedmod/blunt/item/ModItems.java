package net.fluxedmod.blunt.item;

import net.fluxedmod.blunt.FluxedBlunts;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FluxedBlunts.MOD_ID);

    public static final DeferredItem<Item> CIGARETTE_BUTT = ITEMS.registerSimpleItem("cigarette_butt",
            properties -> properties);

    public static final DeferredItem<Item> LIT_CIGARETTE = ITEMS.registerItem("lit_cigarette",
            properties -> new Item(properties.food(ModFoodProperties.BLUNT, ModFoodProperties.BLUNT_EFFECT)
                    .stacksTo(1)
                    .usingConvertsTo(ModItems.CIGARETTE_BUTT.get())));
    public static final DeferredItem<Item> CIGARETTE = ITEMS.registerItem("cigarette",
            properties -> new Item(properties.food(ModFoodProperties.BLUNT, ModFoodProperties.LITE_EFFECT)
                    .stacksTo(1)
                    .usingConvertsTo(ModItems.LIT_CIGARETTE.get())));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}