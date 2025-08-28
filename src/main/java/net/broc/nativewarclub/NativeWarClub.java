package net.broc.nativewarclub;

import net.broc.nativewarclub.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NativeWarClub implements ModInitializer {
	public static final String MOD_ID = "nativewarclub";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
	}
}