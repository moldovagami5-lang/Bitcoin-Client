
package com.bitcoinclient.client;

import net.fabricmc.api.ClientModInitializer;

public class BitcoinClientClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        System.out.println("Bitcoin Client loaded!");
    }
}
