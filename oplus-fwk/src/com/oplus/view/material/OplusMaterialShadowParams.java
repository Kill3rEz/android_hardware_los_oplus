package com.oplus.view.material;

public class OplusMaterialShadowParams {
    private final int mColor;
    private final float mOffsetX;
    private final float mOffsetY;
    private final float mBlurRadius;

    public OplusMaterialShadowParams(int color, float offsetX, float offsetY,
            float blurRadius) {
        mColor = color;
        mOffsetX = offsetX;
        mOffsetY = offsetY;
        mBlurRadius = blurRadius;
    }
}
