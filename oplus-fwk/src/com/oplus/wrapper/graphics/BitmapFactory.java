package com.oplus.wrapper.graphics;


/* loaded from: classes2.dex */
public class BitmapFactory {
    private BitmapFactory() {
    }

    public static class Options {
        private android.graphics.BitmapFactory.Options mOptions;

        @Deprecated
        public Options(android.graphics.BitmapFactory.Options options) {
            this.mOptions = options;
        }

        @Deprecated
        public boolean getInPostProc() {
            return false;
        }

        @Deprecated
        public void setInPostProc(boolean value) {
        }
    }
}
