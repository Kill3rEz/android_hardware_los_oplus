package com.oplus.flexiblewindow;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.res.Configuration;
import android.os.Bundle;

public class FlexibleWindowManager {

    private static final FlexibleWindowManager INSTANCE = new FlexibleWindowManager();

    public static FlexibleWindowManager getInstance() {
        return INSTANCE;
    }

    // 0 is the "not in a flexible window" state; this ROM has no flexible-window mode.
    public int getFlexibleWindowState(Activity activity) {
        return 0;
    }

    public void removeEmbeddedContainerTask(int taskId, int flags) {
    }

    public static boolean isFlexibleActivity(Configuration configuration) {
        return false;
    }

    public static boolean isFlexibleActivitySuitable(Configuration configuration) {
        return false;
    }

    public Bundle setExtraBundle(ActivityOptions options, Bundle exBundle) {
        if (options == null || exBundle == null) {
            return null;
        }
        return options.toBundle();
    }
}
