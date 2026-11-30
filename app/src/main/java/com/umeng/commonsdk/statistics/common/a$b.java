package com.umeng.commonsdk.statistics.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a$b implements ServiceConnection {
    boolean a;
    private final LinkedBlockingQueue<IBinder> b;

    private a$b() {
        this.a = false;
        this.b = new LinkedBlockingQueue<>(1);
    }

    public IBinder a() throws InterruptedException {
        if (this.a) {
            mq5.a();
            return null;
        }
        this.a = true;
        IBinder iBinderPoll = this.b.poll(5L, TimeUnit.SECONDS);
        if (iBinderPoll != null) {
            return iBinderPoll;
        }
        throw new InterruptedException("Timed out waiting for GMS AdvertisingId service");
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.b.put(iBinder);
        } catch (InterruptedException unused) {
        }
    }

    public /* synthetic */ a$b(a$1 a_1) {
        this();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
