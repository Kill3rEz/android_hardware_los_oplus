package com.oplus.view;

import android.os.Parcel;

/** Window extras the ColorOS camera reads through {@link android.view.OplusBaseLayoutParams}. */
public class OplusLayoutParams {

    private int mSystemBarFlags;
    private int mNavigationBarColor;
    private float mCornerRadius;
    private float mShadowRadius;
    private int mExpandTouchRegion;

    public OplusLayoutParams() {
    }

    public void set(OplusLayoutParams src) {
        mSystemBarFlags = src.mSystemBarFlags;
        mNavigationBarColor = src.mNavigationBarColor;
        mCornerRadius = src.mCornerRadius;
        mShadowRadius = src.mShadowRadius;
        mExpandTouchRegion = src.mExpandTouchRegion;
    }

    public void readFromParcel(Parcel in) {
        mSystemBarFlags = in.readInt();
        mNavigationBarColor = in.readInt();
        mCornerRadius = in.readFloat();
        mShadowRadius = in.readFloat();
        mExpandTouchRegion = in.readInt();
    }

    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(mSystemBarFlags);
        out.writeInt(mNavigationBarColor);
        out.writeFloat(mCornerRadius);
        out.writeFloat(mShadowRadius);
        out.writeInt(mExpandTouchRegion);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof OplusLayoutParams)) {
            return false;
        }
        OplusLayoutParams o = (OplusLayoutParams) other;
        return mSystemBarFlags == o.mSystemBarFlags
                && mNavigationBarColor == o.mNavigationBarColor
                && Float.compare(mCornerRadius, o.mCornerRadius) == 0
                && Float.compare(mShadowRadius, o.mShadowRadius) == 0
                && mExpandTouchRegion == o.mExpandTouchRegion;
    }

    @Override
    public String toString() {
        return "OplusLayoutParams{flags=" + mSystemBarFlags + "}";
    }
}
