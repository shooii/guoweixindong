package com.amap.api.mapcore2d;

import android.os.RemoteException;
import com.amap.api.interfaces.IAMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface y extends IAMap {
    az a();

    void a(double d, double d2, ae aeVar);

    void a(double d, double d2, s sVar);

    void a(int i, int i2);

    void a(int i, int i2, s sVar);

    void b(double d, double d2, ae aeVar);

    void b(int i, int i2, s sVar);

    bh d() throws RemoteException;

    void postInvalidate();
}
