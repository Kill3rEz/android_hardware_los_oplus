package com.oplus.content;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/**
 * Stock ColorOS entry point used by OpenCapabilityService before a provider query.
 */
public class OplusProviderOptManager {

    private static final String PERMISSION_APP_MANAGER = "com.oplus.permission.safe.APP_MANAGER";
    private static final String TAG = "OplusProviderOptManager";

    private OplusProviderOptManager() {
    }

    public static boolean prepareForClient(Context context, Uri uri, String selection,
            String[] selectionArgs, String sortOrder) {
        if (uri == null || context == null) {
            Log.d(TAG, "prepareForClient failed for uri: " + uri + " context: " + context);
            return false;
        }
        context.enforceCallingOrSelfPermission(PERMISSION_APP_MANAGER, TAG);
        try {
            Bundle queryArgs = createSqlQueryBundle(selection, selectionArgs, sortOrder);
            if (queryArgs == null) {
                Log.d(TAG, "prepareForClient failed for null queryArgs");
                return false;
            }
            queryArgs.putBoolean(ProviderThreadLocal.QUERY_ARG_CLIENT_KEY, true);
            ProviderThreadLocal.setLocalUnchecked(uri, queryArgs);
        } catch (Exception e) {
            Log.e(TAG, "prepareForClient failed for" + e);
            return false;
        }
        Log.d(TAG, "prepareForClient for uri: " + uri + " succeed");
        return true;
    }

    private static Bundle createSqlQueryBundle(String selection, String[] selectionArgs,
            String sortOrder) {
        if (selection == null && selectionArgs == null && sortOrder == null) {
            return null;
        }
        Bundle queryArgs = new Bundle();
        if (selection != null) {
            queryArgs.putString(ContentResolver.QUERY_ARG_SQL_SELECTION, selection);
        }
        if (selectionArgs != null) {
            queryArgs.putStringArray(ContentResolver.QUERY_ARG_SQL_SELECTION_ARGS, selectionArgs);
        }
        if (sortOrder != null) {
            queryArgs.putString(ContentResolver.QUERY_ARG_SQL_SORT_ORDER, sortOrder);
        }
        return queryArgs;
    }
}
