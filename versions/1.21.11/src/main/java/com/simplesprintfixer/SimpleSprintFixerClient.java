/*
 * Simple Sprint Fixer
 * Copyright (C) 2026 NothingFlare
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.simplesprintfixer;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;

public class SimpleSprintFixerClient implements ClientModInitializer {
	public static final String MOD_ID = "simple-sprint-fixer";

	public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
		ResourceLocation.fromNamespaceAndPath(MOD_ID, "main")
	);

	public static final KeyMapping ALWAYS_SPRINT_KEY = KeyBindingHelper.registerKeyBinding(
		new KeyMapping(
			"key.simple-sprint-fixer.always_sprint",
			InputConstants.UNKNOWN.getValue(),
			CATEGORY
		)
	);

	@Override
	public void onInitializeClient() {
	}
}
