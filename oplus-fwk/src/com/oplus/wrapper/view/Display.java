package com.oplus.wrapper.view;

/* loaded from: classes2.dex */
public class Display {
    private final android.view.Display mDisplay;
    public static final int TYPE_WIFI = getTypeWifi();
    public static final int TYPE_INTERNAL = getTypeInternal();
    public static final int FLAG_PRIVATE = getFlagPrivate();

    @Deprecated
    public Display(android.view.Display display) {
        this.mDisplay = display;
    }

    @Deprecated
    public android.view.Display getDisplay() {
        return this.mDisplay;
    }

    public static String getUniqueId(android.view.Display target) {
        return target.getUniqueId();
    }

    public static int getType(android.view.Display target) {
        return target.getType();
    }

    public static int getOwnerUid(android.view.Display target) {
        return target.getOwnerUid();
    }

    public static boolean getDisplayInfo(android.view.Display target, DisplayInfo outDisplayInfo) {
        return target.getDisplayInfo(outDisplayInfo.getInnerDisplayInfo());
    }

    @Deprecated
    public String getUniqueId() {
        return this.mDisplay.getUniqueId();
    }

    @Deprecated
    public int getType() {
        return this.mDisplay.getType();
    }

    @Deprecated
    public String getName() {
        return this.mDisplay.getName();
    }

    @Deprecated
    public int getOwnerUid() {
        return this.mDisplay.getOwnerUid();
    }

    public static String typeToString(int type) {
        return android.view.Display.typeToString(type);
    }

    private static int getTypeWifi() {
        return 3;
    }

    private static int getTypeInternal() {
        return 1;
    }

    private static int getFlagPrivate() {
        return 4;
    }

    public boolean getDisplayInfo(DisplayInfo outDisplayInfo) {
        return this.mDisplay.getDisplayInfo(outDisplayInfo.getInnerDisplayInfo());
    }
}
