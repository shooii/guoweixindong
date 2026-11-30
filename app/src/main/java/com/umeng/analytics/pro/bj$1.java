package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.umeng.commonsdk.statistics.common.MLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bj$1 implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        MLog.d("FreemeDeviceIdSupplier---CreatorService connected");
        bj.a(a$b.a(iBinder));
        bj.a(bj.a() != null);
        MLog.d("FreemeDeviceIdSupplier---CreatorService bound: " + bj.b());
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        MLog.d("FreemeDeviceIdSupplier---CreatorService disconnected");
        bj.a((a) null);
        bj.a(false);
    }
}
