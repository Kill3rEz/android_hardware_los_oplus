package android.view;

import android.os.Parcel;

import com.oplus.view.OplusLayoutParams;

/**
 * ColorOS window attributes. The camera permission dialog checks for this type
 * and writes {@link #oplusFlags}.
 */
public class OplusBaseLayoutParams extends ViewGroup.LayoutParams {

    public static final int IGNORE_HOME_MENU_KEY = 1;
    public static final int IGNORE_HOME_KEY = 2;
    public static final int FLAG_IGNORE_HOME_MENU = 0x1000000;
    public static final int FLAG_IGNORE_HOME_KEY = 0x2000000;

    public int ignoreHomeMenuKey;
    public int isDisableStatusBar;
    public int navigationBarVisibility;
    public int navigationBarColor;
    public int oplusFlags;
    public boolean supportColorPickFill;
    public boolean scrollsToTop = true;
    public int backGestureRestriction;
    public final OplusLayoutParams mOplusLayoutParams = new OplusLayoutParams();

    public OplusBaseLayoutParams() {
        super(WRAP_CONTENT, WRAP_CONTENT);
    }

    public OplusBaseLayoutParams(int width, int height) {
        super(width, height);
    }

    public final int copyFrom(OplusBaseLayoutParams o) {
        int changes = 0;
        ignoreHomeMenuKey = o.ignoreHomeMenuKey;
        isDisableStatusBar = o.isDisableStatusBar;
        if (!mOplusLayoutParams.equals(o.mOplusLayoutParams)) {
            mOplusLayoutParams.set(o.mOplusLayoutParams);
            changes |= 0x4000;
        }
        oplusFlags = o.oplusFlags;
        backGestureRestriction = o.backGestureRestriction;
        supportColorPickFill = o.supportColorPickFill;
        scrollsToTop = o.scrollsToTop;
        return changes;
    }

    public void readFromParcel(Parcel in) {
        ignoreHomeMenuKey = in.readInt();
        isDisableStatusBar = in.readInt();
        mOplusLayoutParams.readFromParcel(in);
        oplusFlags = in.readInt();
        backGestureRestriction = in.readInt();
        supportColorPickFill = in.readBoolean();
        scrollsToTop = in.readBoolean();
    }

    public void writeToParcel(Parcel out, int parcelableFlags) {
        out.writeInt(ignoreHomeMenuKey);
        out.writeInt(isDisableStatusBar);
        mOplusLayoutParams.writeToParcel(out, parcelableFlags);
        out.writeInt(oplusFlags);
        out.writeInt(backGestureRestriction);
        out.writeBoolean(supportColorPickFill);
        out.writeBoolean(scrollsToTop);
    }
}
