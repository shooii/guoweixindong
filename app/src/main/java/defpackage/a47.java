package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import android.os.StrictMode$VmPolicy;
import android.os.StrictMode$VmPolicy$Builder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a47 implements ServiceConnection, ha7 {
    public final Map a = new HashMap();
    public int b = 2;
    public boolean c;
    public IBinder d;
    public final q27 e;
    public ComponentName f;
    public final /* synthetic */ i87 g;

    public a47(i87 i87Var, q27 q27Var) {
        this.g = i87Var;
        this.e = q27Var;
    }

    public final int a() {
        return this.b;
    }

    public final ComponentName b() {
        return this.f;
    }

    public final IBinder c() {
        return this.d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        this.b = 3;
        StrictMode$VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (vt3.i()) {
            StrictMode.setVmPolicy(new StrictMode$VmPolicy$Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            i87 i87Var = this.g;
            boolean zC = i87.i(i87Var).c(i87.g(i87Var), str, this.e.b(i87.g(i87Var)), this, 4225, executor);
            this.c = zC;
            if (zC) {
                i87.h(this.g).sendMessageDelayed(i87.h(this.g).obtainMessage(1, this.e), i87.f(this.g));
            } else {
                this.b = 2;
                try {
                    i87 i87Var2 = this.g;
                    i87.i(i87Var2).b(i87.g(i87Var2), this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.a.remove(serviceConnection);
    }

    public final void g(String str) {
        i87.h(this.g).removeMessages(1, this.e);
        i87 i87Var = this.g;
        i87.i(i87Var).b(i87.g(i87Var), this);
        this.c = false;
        this.b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.a.isEmpty();
    }

    public final boolean j() {
        return this.c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (i87.j(this.g)) {
            try {
                i87.h(this.g).removeMessages(1, this.e);
                this.d = iBinder;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (i87.j(this.g)) {
            try {
                i87.h(this.g).removeMessages(1, this.e);
                this.d = null;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
