package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bm$1 implements ServiceConnection {
    final /* synthetic */ bm a;

    public bm$1(bm bmVar) {
        this.a = bmVar;
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bm bmVar;
        try {
            eu euVarA = eu$b.a(iBinder);
            if (euVarA != null) {
                try {
                    bm.a(this.a, euVarA.a());
                    bm.a(this.a);
                    bmVar = this.a;
                } catch (RemoteException unused) {
                    bmVar = this.a;
                } finally {
                    bm.b(this.a).countDown();
                }
                CountDownLatch countDownLatchB = bm.b(bmVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
