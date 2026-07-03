package net.fluxedmod.blunt;

import net.fluxedmod.blunt.datagen.ModModelProvider;
import net.fluxedmod.blunt.datagen.ModSoundProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class ModDataGenerators {
    @EventBusSubscriber(modid = FluxedBlunts.MOD_ID)
    public class MCCourseDataGenerators {
        @SubscribeEvent
        public static void gatherClientData(GatherDataEvent.Client event) {
            DataGenerator generator = event.getGenerator();
            PackOutput packOutput = generator.getPackOutput();
            var lookupProvider = event.getLookupProvider();

            generator.addProvider(true, new ModModelProvider(packOutput));
            generator.addProvider(true, new ModSoundProvider(packOutput));
        }
    }
}
