package com.oplus.view.material;

public class OplusMaterialEdgeParams {
    private final int mColor;
    private final float mWidth;
    private final float mBlurRadius;
    private final float mCornerRadius;
    private int mType;
    private float mLineWidth;
    private float mLineAlpha;
    private float mLineAngle;

    public OplusMaterialEdgeParams(int color, float width, float blurRadius,
            float cornerRadius) {
        mColor = color;
        mWidth = width;
        mBlurRadius = blurRadius;
        mCornerRadius = cornerRadius;
    }

    public void setType(int type) {
        mType = type;
    }

    public void setLineWidth(float lineWidth) {
        mLineWidth = lineWidth;
    }

    public void setLineAlpha(float lineAlpha) {
        mLineAlpha = lineAlpha;
    }

    public void setLineAngle(float lineAngle) {
        mLineAngle = lineAngle;
    }
}
