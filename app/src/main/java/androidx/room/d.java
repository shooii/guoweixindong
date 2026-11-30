package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public final Context a;
    public final String b;
    public int c;
    public final c d;
    public final c$c e;
    public b f;
    public final Executor g;
    public final a h = new d$a(this);
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final ServiceConnection j;
    public final Runnable k;
    public final Runnable l;

    public d(Context context, String str, Intent intent, c cVar, Executor executor) {
        d$b d_b = new d$b(this);
        this.j = d_b;
        this.k = new d$c(this);
        this.l = new d$d(this);
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = str;
        this.d = cVar;
        this.g = executor;
        this.e = new d$e(this, (String[]) cVar.a.keySet().toArray(new String[0]));
        applicationContext.bindService(intent, d_b, 1);
    }

    public void a() {
        if (this.i.compareAndSet(false, true)) {
            this.d.k(this.e);
            try {
                b bVar = this.f;
                if (bVar != null) {
                    bVar.x(this.h, this.c);
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e);
            }
            this.a.unbindService(this.j);
        }
    }
}
