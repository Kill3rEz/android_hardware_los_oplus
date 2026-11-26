package com.oplus.app;

import android.content.Intent;
import android.os.Bundle;

public class OplusAppEnterInfo {

    public OplusAppEnterInfo() {}

    public String launchedFromPackage;
    public String targetName;

    public Bundle extension;
    public boolean firstStart;
    public Intent intent;
    public boolean multiApp;
    public int windowMode;
}
