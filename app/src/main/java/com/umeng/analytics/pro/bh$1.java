package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bh$1 implements ServiceConnection {
    final /* synthetic */ bh a;

    public bh$1(bh bhVar) {
        this.a = bhVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            bh.a(b$b.a(iBinder));
            bh.a(this.a, bh.a().b(bh.a(this.a).getPackageName()));
            bh.b(this.a);
        } catch (RemoteException | NullPointerException e) {
            Log.e("Coolpad", "onServiceConnected failed e=" + e.getMessage());
        }
        bh.c(this.a).countDown();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        bh.a((b) null);
    }
}
