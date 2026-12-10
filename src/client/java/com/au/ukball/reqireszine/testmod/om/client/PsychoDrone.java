package com.au.ukball.reqireszine.testmod.om.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.monster.EnderMan;

public class PsychoDrone implements ClientModInitializer {
    private static final double RANGE = 16.0; // blocks
    private static final SoundEvent SOUND = SoundEvent.createVariableRangeEvent(
            Identifier.fromNamespaceAndPath("modid", "psycho_drone"));
    private Drone drone;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (isNear(client) && (drone == null || !client.getSoundManager().isActive(drone))) {
                drone = new Drone();
                client.getSoundManager().play(drone);
            }
        });
    }

    private static boolean isNear(Minecraft client) {
        if (client.player == null || client.level == null) return false;
        return !client.level.getEntitiesOfClass(EnderMan.class,
                client.player.getBoundingBox().inflate(RANGE),
                e -> e.isAlive() && e.distanceTo(client.player) <= RANGE).isEmpty();
    }

    private static class Drone extends AbstractTickableSoundInstance {
        Drone() {
            super(SOUND, SoundSource.HOSTILE, net.minecraft.util.RandomSource.create());
            this.looping = true;
            this.relative = true; // plays inside your head
            this.attenuation = SoundInstance.Attenuation.NONE;
        }

        @Override
        public void tick() {
            if (!isNear(Minecraft.getInstance())) this.stop();
        }
    }
}
