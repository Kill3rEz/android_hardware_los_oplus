package android.widget;

import android.content.Context;

public class OplusSuperTextHelper {

    public static void startInsertionActionMode(TextView textView) {
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        if (context == null) {
            return;
        }
        context.enforceCallingOrSelfPermission("com.oplus.permission.safe.PROTECT",
                "SuperText Permission");
        Editor editor = textView.getEditorForTesting();
        if (editor != null) {
            editor.startInsertionActionMode();
        }
    }
}
