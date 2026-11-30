package androidx.media3.exoplayer;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import defpackage.ig;
import defpackage.jc0;
import defpackage.nn2;
import defpackage.sm;
import defpackage.un4;
import defpackage.vn4;
import defpackage.wn4;
import defpackage.xn4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r {
    public final Context a;
    public final r$b b;
    public final sm c;
    public AudioManager d;
    public r$d e;
    public int f;

    public r(Context context, r$b r_b, int i, Looper looper, Looper looper2, jc0 jc0Var) {
        this.a = context.getApplicationContext();
        this.b = r_b;
        sm smVar = new sm(new r$c(i, 0, false, 0, 0), looper, looper2, jc0Var, new un4(this));
        this.c = smVar;
        smVar.e(new vn4(this, i));
    }

    public static /* synthetic */ r$c b(r rVar, r$c r_c) {
        r$d r_d = rVar.e;
        if (r_d != null) {
            try {
                rVar.a.unregisterReceiver(r_d);
            } catch (RuntimeException e) {
                nn2.i("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            rVar.e = null;
        }
        return r_c;
    }

    public static /* synthetic */ void c(r rVar, r$c r_c, r$c r_c2) {
        rVar.k(r_c, r_c2);
    }

    public static /* synthetic */ void d(r rVar, int i) {
        rVar.d = (AudioManager) fw3.n((AudioManager) rVar.a.getSystemService("audio"));
        r$d r_d = new r$d(rVar, null);
        try {
            rVar.a.registerReceiver(r_d, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            rVar.e = r_d;
        } catch (RuntimeException e) {
            nn2.i("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
        rVar.c.g(rVar.h(i));
    }

    public static /* synthetic */ sm e(r rVar) {
        return rVar.c;
    }

    public static /* synthetic */ r$d f(r rVar) {
        return rVar.e;
    }

    public static /* synthetic */ r$c g(r rVar, int i) {
        return rVar.h(i);
    }

    public final r$c h(int i) {
        fw3.n(this.d);
        return new r$c(i, ig.f(this.d, i), ig.g(this.d, i), ig.e(this.d, i), ig.d(this.d, i));
    }

    public int i() {
        return ((r$c) this.c.d()).e;
    }

    public int j() {
        return ((r$c) this.c.d()).d;
    }

    public final void k(r$c r_c, r$c r_c2) {
        boolean z = r_c.c;
        if (!z && r_c2.c) {
            this.f = r_c.b;
        }
        int i = r_c.b;
        int i2 = r_c2.b;
        if (i != i2 || z != r_c2.c) {
            this.b.H(i2, r_c2.c);
        }
        int i3 = r_c.a;
        int i4 = r_c2.a;
        if (i3 == i4 && r_c.d == r_c2.d && r_c.e == r_c2.e) {
            return;
        }
        this.b.B(i4);
    }

    public void l() {
        this.c.h(new wn4(), new xn4(this));
    }

    public static /* synthetic */ r$c a(r$c r_c) {
        return r_c;
    }
}
