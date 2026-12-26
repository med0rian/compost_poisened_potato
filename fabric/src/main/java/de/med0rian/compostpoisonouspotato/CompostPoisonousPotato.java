package de.med0rian.compostpoisonouspotato;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public final class CompostPoisonousPotato implements ModInitializer {
    @Override
    public void onInitialize() {
        DefaultItemComponentEvents.MODIFY.register(context ->
            context.modify(Items.POISONOUS_POTATO, (components, registries, item) ->
                components.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM))
            )
        );
    }
}
