package de.med0rian.compostpoisonouspotatotest;

import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("compost_potato_test")
public final class CompostingGameTests {
    private static final DeferredRegister<Consumer<GameTestHelper>> TESTS =
        DeferredRegister.create(BuiltInRegistries.TEST_FUNCTION, "compost_potato_test");

    public CompostingGameTests(IEventBus modBus) {
        TESTS.register("composting", () -> CompostingGameTests::composting);
        TESTS.register(modBus);
    }

    private static void composting(GameTestHelper helper) {
        ItemStack potato = new ItemStack(Items.POISONOUS_POTATO);
        if (!new ItemStack(Items.POTATO).get(DataComponents.COMPOSTABLE)
            .equals(potato.get(DataComponents.COMPOSTABLE))) {
            throw helper.assertionException("Poisonous potatoes must compost like regular potatoes");
        }

        BlockPos pos = helper.absolutePos(BlockPos.ZERO);
        BlockState empty = Blocks.COMPOSTER.defaultBlockState();
        helper.getLevel().setBlockAndUpdate(pos, empty);
        ComposterBlock composter = (ComposterBlock) Blocks.COMPOSTER;
        if (!composter.getContainer(empty, helper.getLevel(), pos)
            .canPlaceItemThroughFace(0, potato, Direction.UP)) {
            throw helper.assertionException("Hoppers must be able to insert poisonous potatoes");
        }

        BlockState filled = ComposterBlock.insertItem(null, empty, helper.getLevel(), potato, pos);
        if (filled.getValue(ComposterBlock.LEVEL) != 1 || !potato.isEmpty()) {
            throw helper.assertionException("An empty composter must consume one potato and gain one level");
        }

        BlockState full = empty.setValue(ComposterBlock.LEVEL, 7);
        ItemStack extraPotato = new ItemStack(Items.POISONOUS_POTATO);
        if (composter.getContainer(full, helper.getLevel(), pos)
            .canPlaceItemThroughFace(0, extraPotato, Direction.UP)
            || !ComposterBlock.insertItem(null, full, helper.getLevel(), extraPotato, pos).equals(full)
            || extraPotato.getCount() != 1) {
            throw helper.assertionException("A full composter must not accept or consume potatoes");
        }
        helper.succeed();
    }
}
