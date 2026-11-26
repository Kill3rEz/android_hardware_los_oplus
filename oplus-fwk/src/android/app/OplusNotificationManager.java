package android.app;

import android.os.RemoteException;

public class OplusNotificationManager {

    // Analytics identity for notification tracking. There is no oplus notification
    // service here, so report "no id" rather than a fabricated one.
    public String getStdid(String pkg, int uid, String type) throws RemoteException {
        return "";
    }

    public boolean isDriveNavigationMode(String pkg, int userId) {
        return false;
    }

    public String[] getEnableNavigationApps(int userId) {
        return new String[0];
    }

    public boolean isSuppressedByDriveMode(int userId) {
        return false;
    }

    public void setSuppressedByDriveMode(boolean mode, int userId) {
    }
}
