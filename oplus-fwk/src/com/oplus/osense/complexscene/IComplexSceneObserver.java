package com.oplus.osense.complexscene;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

import java.util.List;

/** Scene callback the ColorOS camera loads while it watches for floating windows. */
public interface IComplexSceneObserver extends IInterface {
    String DESCRIPTOR = "com.oplus.osense.complexscene.IComplexSceneObserver";

    void onChanged(int eventId, List<Bundle> bundleList) throws RemoteException;

    abstract class Stub extends Binder implements IComplexSceneObserver {
        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override
        public IBinder asBinder() {
            return this;
        }
    }
}
