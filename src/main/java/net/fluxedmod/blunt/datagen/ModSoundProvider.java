package net.fluxedmod.blunt.datagen;

import net.fluxedmod.blunt.FluxedBlunts;
import net.fluxedmod.blunt.sound.ModSounds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

    public class ModSoundProvider extends SoundDefinitionsProvider {
        public ModSoundProvider(PackOutput output) {
            super(output, FluxedBlunts.MOD_ID);
        }

        @Override
        public void registerSounds() {
            add(ModSounds.SMOKE_BLUNT.get(), definition().subtitle("sounds.flx_blunt.smoke")
                    .with(
                            sound(Identifier.fromNamespaceAndPath(FluxedBlunts.MOD_ID, "smoke_1")),
                            sound(Identifier.fromNamespaceAndPath(FluxedBlunts.MOD_ID, "smoke_2")),
                            sound(Identifier.fromNamespaceAndPath(FluxedBlunts.MOD_ID, "smoke_3")),
                            sound(Identifier.fromNamespaceAndPath(FluxedBlunts.MOD_ID, "smoke_4")),
                            sound(Identifier.fromNamespaceAndPath(FluxedBlunts.MOD_ID, "smoke_5")),
                            sound(Identifier.fromNamespaceAndPath(FluxedBlunts.MOD_ID, "smoke_6")),
                            sound(Identifier.fromNamespaceAndPath(FluxedBlunts.MOD_ID, "smoke_7"))
                    ));
        }
}