package net.broc.nativewarclub.datagen;

import net.broc.nativewarclub.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import org.apache.commons.codec.language.bm.Rule;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {

        ShapelessRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.CLUB_HEAD)
                .input(Items.OAK_PLANKS)
                .input(Items.STICK)
                .criterion(hasItem(Items.OAK_PLANKS), conditionsFromItem(Items.OAK_PLANKS))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.GUNSTOCK_CLUB)
                .pattern("   ")
                .pattern(" C ")
                .pattern(" S ")
                .input('C', ModItems.CLUB_HEAD)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.CLUB_HEAD), conditionsFromItem(ModItems.CLUB_HEAD))
                .offerTo(exporter);

    }
}
