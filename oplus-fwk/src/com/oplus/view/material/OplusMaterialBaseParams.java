package com.oplus.view.material;

import android.graphics.Rect;

public class OplusMaterialBaseParams {
    private int mType;
    private Rect mInnerBounds;

    public OplusMaterialBaseParams(int type, Rect innerBounds) {
        mType = type;
        mInnerBounds = innerBounds;
    }

    public void setInnerBounds(Rect innerBounds) {
        mInnerBounds = innerBounds;
    }
}
