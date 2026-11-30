package com.oplus.content;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;

/**
 * Per-thread provider query identity used by ColorOS clients.
 */
public class ProviderThreadLocal {

    public static final String QUERY_ARG_CLIENT_KEY = "client_key";

    private static final ThreadLocal<Pair<Uri, Bundle>> THREAD_LOCAL = new ThreadLocal<>();

    public static void close() {
        THREAD_LOCAL.remove();
    }

    public static boolean isQuery() {
        return THREAD_LOCAL.get() != null;
    }

    public static Uri getUri() {
        return isQuery() ? THREAD_LOCAL.get().first : null;
    }

    public static Bundle getIdentity() {
        return isQuery() ? THREAD_LOCAL.get().second : null;
    }

    public static void setLocal(Uri uri) {
        if (uri != null && uri.isHierarchical()) {
            THREAD_LOCAL.set(Pair.create(uri, new Bundle()));
        }
    }

    static void setLocalUnchecked(Uri uri, Bundle bundle) {
        if (uri != null) {
            THREAD_LOCAL.set(Pair.create(uri, bundle));
        }
    }
}
