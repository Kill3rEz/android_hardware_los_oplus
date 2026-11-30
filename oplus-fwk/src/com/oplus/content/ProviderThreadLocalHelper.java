package com.oplus.content;

import android.net.Uri;
import android.os.Bundle;

public class ProviderThreadLocalHelper {

    public static void setLocalUnchecked(Uri uri, Bundle bundle) {
        ProviderThreadLocal.setLocalUnchecked(uri, bundle);
    }
}
