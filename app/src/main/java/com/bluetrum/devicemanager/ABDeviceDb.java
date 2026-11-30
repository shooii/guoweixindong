package com.bluetrum.devicemanager;

import android.os.Handler;
import android.os.Looper;
import com.bluetrum.devicemanager.db.BaseDeviceDao;
import defpackage.v84;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
abstract class ABDeviceDb extends v84 {
    public static volatile ABDeviceDb a;

    static {
        Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    }

    public ABDeviceDb() {
        new Handler(Looper.getMainLooper());
    }

    public abstract BaseDeviceDao a();
}
