package de.med0rian.compostpoisonouspotato;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

@Mod(CompostPoisonousPotato.MOD_ID)
public final class CompostPoisonousPotato {
    public static final String MOD_ID = "compost_poisonous_potato";

    public CompostPoisonousPotato(IEventBus modBus) {
        modBus.addListener(CompostPoisonousPotato::modifyComponents);
    }

    private static void modifyComponents(ModifyDefaultComponentsEvent event) {
        event.modify(Items.POISONOUS_POTATO, (components, context, item) ->
            components.set(DataComponents.COMPOSTABLE, new Compostable(ContextIntProviders.COMPOSTABLE_MEDIUM))
        );
    }
}
