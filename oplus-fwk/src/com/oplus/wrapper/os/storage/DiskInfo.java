package com.oplus.wrapper.os.storage;

/* loaded from: classes2.dex */
public class DiskInfo {
    private final android.os.storage.DiskInfo mDiskInfo;

    DiskInfo(android.os.storage.DiskInfo diskInfo) {
        this.mDiskInfo = diskInfo;
    }

    public boolean isSd() {
        return this.mDiskInfo.isSd();
    }
}
