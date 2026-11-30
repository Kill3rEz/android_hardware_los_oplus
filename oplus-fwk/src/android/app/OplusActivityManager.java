package android.app;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.app.OplusAppInfo;
import com.oplus.osense.complexscene.OplusComplexSceneObserver;
import java.util.List;
import android.content.Intent;

/* loaded from: classes.dex */
public class OplusActivityManager extends OplusBaseActivityManager implements IOplusActivityManager, IOplusActivityTaskManager {
    private static final String TAG = "OplusActivityManager";
    private final OplusActivityTaskManager mOplusAtm = OplusActivityTaskManager.getInstance();

    public static OplusActivityManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    /* loaded from: classes.dex */
    private static class LazyHolder {
        private static final OplusActivityManager INSTANCE = new OplusActivityManager();

        private LazyHolder() {
        }
    }

    public void swapDockedFullscreenStack() throws RemoteException {
    }

    @Override
    public ComponentName getTopActivityComponentName() throws RemoteException {
        return this.mOplusAtm.getTopActivityComponentName();
    }

    @Override
    public ApplicationInfo getTopApplicationInfo() throws RemoteException {
        return this.mOplusAtm.getTopApplicationInfo();
    }

    @Override
    public List<OplusAppInfo> getAllTopAppInfos() throws RemoteException {
        return this.mOplusAtm.getAllTopAppInfos();
    }

    @Override
    public List<OplusAppInfo> getAllTopApps() throws RemoteException {
        return this.mOplusAtm.getAllTopApps();
    }

    @Override // android.app.IOplusActivityManager
    public boolean putConfigInfo(String configName, Bundle bundle, int flag, int userId) throws RemoteException {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        try {
            data.writeInterfaceToken("android.app.IActivityManager");
            data.writeString(configName);
            data.writeBundle(bundle);
            data.writeInt(flag);
            data.writeInt(userId);
            this.mRemote.transact(10062, data, reply, 0);
            reply.readException();
            boolean success = Boolean.valueOf(reply.readString()).booleanValue();
            return success;
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return true;
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    @Override // android.app.IOplusActivityManager
    public Bundle getConfigInfo(String configName, int flag, int userId) throws RemoteException {
        Parcel data = Parcel.obtain();
        Parcel reply = Parcel.obtain();
        new Bundle();
        try {
            data.writeInterfaceToken("android.app.IActivityManager");
            data.writeString(configName);
            data.writeInt(flag);
            data.writeInt(userId);
            this.mRemote.transact(10063, data, reply, 0);
            reply.readException();
            Bundle bundle = reply.readBundle();
            return bundle;
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return null;
        } finally {
            data.recycle();
            reply.recycle();
        }
    }

    public java.util.List<String> getGlobalPkgWhiteList(int type) throws android.os.RemoteException {
        return new java.util.ArrayList<>();
    }

    public java.util.List<String> getStageProtectListFromPkg(String callerPkg, int type) throws android.os.RemoteException {
        return new java.util.ArrayList<>();
    }

    public java.util.List<String> getStageProtectListFromPkgAsUser(String callerPkg, int type, int userId) throws android.os.RemoteException {
        return new java.util.ArrayList<>();
    }

    public java.util.List<String> getStageProtectList(int type) throws android.os.RemoteException {
        return new java.util.ArrayList<>();
    }

    public java.util.List<String> getStageProtectListAsUser(int type, int userId) throws android.os.RemoteException {
        return new java.util.ArrayList<>();
    }

    public java.util.List<String> getGlobalProcessWhiteList() throws android.os.RemoteException {
        return new java.util.ArrayList<>();
    }

    public void addStageProtectInfo(String callerPkg, String pkg, java.util.List<String> processList, String reason, long timeout, com.oplus.app.IOplusProtectConnection connection) throws android.os.RemoteException {
    }

    public void removeStageProtectInfo(String pkg, String callerPkg) throws android.os.RemoteException {
    }

    public boolean registerTaskInfoChangeListener(com.oplus.app.OplusTaskInfoChangeListener listener, int arg1, int arg2) {
        return true;
    }

    // Melody calls this from Application.onCreate to exempt itself from the ColorOS
    // background restriction list. AOSP has no such list, so there is nothing to add --
    // but it must exist: a missing method raises NoSuchMethodError, an Error that the
    // app's catch(Exception) around the call cannot catch, killing every Melody process
    // at startup.
    public void addBackgroundRestrictedInfo(String callerPkg, List<String> targetPkgList) throws RemoteException {
    }

    public List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses() throws RemoteException {
        return new java.util.ArrayList<>();
    }

    public boolean requestDeviceFolded(int state, boolean folded) {
        return false;
    }

    // The ColorOS 17 camera calls these from the preview thread to watch floating
    // windows. NoSuchMethodError is an Error, so the camera's RemoteException catch
    // does not save the process. Stock returns false when the osense service is
    // absent, and the camera ignores the result.
    public boolean registerComplexSceneObserver(Bundle bundle, OplusComplexSceneObserver observer)
            throws RemoteException {
        return false;
    }

    public boolean unregisterComplexSceneObserver(Bundle bundle, OplusComplexSceneObserver observer)
            throws RemoteException {
        return false;
    }

    public void startActivity(Intent intent) {
    }

    public static List<ActivityManager.RunningTaskInfo> getFilteredTasks(int num,
            boolean filterOnlyVisibleRecents) {
        return null;
    }

    public boolean isAppCallRefuseMode() throws RemoteException {
        return false;
    }

    public void setAppCallRefuseMode(boolean enable) throws RemoteException {
    }

    public void setChildSpaceMode(boolean mode) throws RemoteException {
    }

    public void setAllowLaunchApps(List<String> allowLaunchApps) throws RemoteException {
    }

    public void handleAppFromControlCenter(String pkgName, int uid) throws RemoteException {
    }

    public void addPreventIndulgeList(List<String> pkgNames) throws RemoteException {
    }

    public List<String> getTaskPkgList(int taskId) throws RemoteException {
        return java.util.Collections.emptyList();
    }
}
