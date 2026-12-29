package com.omerkurdi.miniapprunner.plugin;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * Headless discovery marker for MiniApp Runner.
 * Performs no work and starts no background process.
 */
public class PluginMarkerReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Intentionally empty — discovery only.
    }
}
