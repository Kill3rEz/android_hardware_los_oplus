package com.oplus.app;

import java.util.List;
import android.util.SparseArray;
import java.util.HashSet;

public class OplusAppSwitchConfig {

    public HashSet<String> mActivitySet = new HashSet<>();
    private SparseArray<List<String>> mConfigs = new SparseArray<>();
    public HashSet<String> mPackageSet = new HashSet<>();
    public int observerFingerPrint;

    private void initSearchSet(int type) {
        List<String> configList = this.mConfigs.get(type);
        HashSet<String> set = type == 1 ? this.mActivitySet : type == 2 ? this.mPackageSet : null;
        if (set == null) {
            return;
        }
        set.clear();
        if (configList != null) {
            set.addAll(configList);
        }
    }

    public List<String> getConfigs(int type) {
        return this.mConfigs.get(type);
    }

    public void addAppConfig(int type, List<String> list) {
        this.mConfigs.put(type, list);
        initSearchSet(type);
    }

    public void removeAppConfig(int type) {
        this.mConfigs.remove(type);
        initSearchSet(type);
    }
}
