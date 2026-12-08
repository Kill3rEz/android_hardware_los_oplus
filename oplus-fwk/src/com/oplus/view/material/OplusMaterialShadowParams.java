package com.oplus.view.material;

public class OplusMaterialShadowParams {
    private final int mColor;
    private final float mOffsetX;
    private final float mOffsetY;
    private final float mBlurRadius;
    private int mType;
    private float mFadeInAlpha;
    private float mFadeOutAlpha;
    private float mFadeWidthScale;

    public OplusMaterialShadowParams(int color, float offsetX, float offsetY,
            float blurRadius) {
        mColor = color;
        mOffsetX = offsetX;
        mOffsetY = offsetY;
        mBlurRadius = blurRadius;
    }

    public void setType(int type) {
        mType = type;
    }

    public void setFadeInAlpha(float fadeInAlpha) {
        mFadeInAlpha = fadeInAlpha;
    }

    public void setFadeOutAlpha(float fadeOutAlpha) {
        mFadeOutAlpha = fadeOutAlpha;
    }

    public void setFadeWidthScale(float fadeWidthScale) {
        mFadeWidthScale = fadeWidthScale;
    }
}
