package com.oplus.app;

import android.os.Bundle;

public class OplusAppExitInfo {

    public OplusAppExitInfo() {}

    public String resumingActivityName;
    public String resumingPackageName;
    public String targetName;

    public Bundle extension;
    public boolean hasResumingActivity;
    public boolean isResumingFirstStart;
    public boolean isResumingMultiApp;
    public int resumingWindowMode;
}
