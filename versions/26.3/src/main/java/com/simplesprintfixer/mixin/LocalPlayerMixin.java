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
package com.simplesprintfixer.mixin;

import com.simplesprintfixer.SimpleSprintFixerClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
	@Shadow
	@Final
	protected Minecraft minecraft;

	@Shadow
	public ClientInput input;

	@Shadow
	private boolean canStartSprinting() {
		throw new AssertionError();
	}

	@Unique
	private int queuedSprintTicks;

	@Inject(
		method = "aiStep",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/player/LocalPlayer;isSprinting()Z",
			ordinal = 0
		)
	)
	private void simplesprintfixer$handleSprintFix(CallbackInfo ci) {
		if (this.queuedSprintTicks > 0) {
			this.queuedSprintTicks--;
		}

		if (this.input.keyPresses.backward() || this.input.keyPresses.shift()) {
			this.queuedSprintTicks = 0;
		}

		// Buffer sprint intent if the player presses Ctrl (sprint key) before pressing W (forward).
		if (this.minecraft.options.keySprint.isDown() && !this.input.hasForwardImpulse()) {
			this.queuedSprintTicks = 20;
		}

		boolean alwaysSprintHeld = SimpleSprintFixerClient.ALWAYS_SPRINT_KEY.isDown();
		boolean sprintKeyHeld = this.minecraft.options.keySprint.isDown();

		if ((alwaysSprintHeld || sprintKeyHeld || this.queuedSprintTicks > 0) && this.canStartSprinting()) {
			((LocalPlayer) (Object) this).setSprinting(true);
			this.queuedSprintTicks = 0;
		}
	}
}
