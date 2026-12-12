package com.vencyc.client;

import net.fabricmc.api.ClientModInitializer;

public class VencycClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("Vencyc Client loaded!");
    }
}
