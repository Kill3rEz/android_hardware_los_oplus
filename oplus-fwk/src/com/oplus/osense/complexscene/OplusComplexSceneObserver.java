package com.oplus.osense.complexscene;

import android.os.Bundle;
import android.os.RemoteException;

import java.util.List;

public class OplusComplexSceneObserver extends IComplexSceneObserver.Stub {
    @Override
    public void onChanged(int eventId, List<Bundle> bundleList) throws RemoteException {
    }
}
