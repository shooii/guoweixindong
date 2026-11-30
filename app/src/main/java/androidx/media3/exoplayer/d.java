package androidx.media3.exoplayer;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.iflytek.sparkchain.utils.DataUtil;
import defpackage.c9;
import defpackage.ce4;
import defpackage.cv2$b;
import defpackage.dv3;
import defpackage.e25;
import defpackage.eu2$h;
import defpackage.f85;
import defpackage.iz4;
import defpackage.iz4$b;
import defpackage.iz4$c;
import defpackage.nn2;
import defpackage.tp0;
import defpackage.xc1;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d implements j {
    public static final com.google.common.collect.p t = com.google.common.collect.p.of("file", "content", JThirdPlatFormInterface.KEY_DATA, "android.resource", "rawresource", "asset");
    public final iz4$c a;
    public final iz4$b b;
    public final tp0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final long o;
    public final boolean p;
    public final com.google.common.collect.r q;
    public final ConcurrentHashMap r;
    public long s;

    public d(tp0 tp0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2, int i10, boolean z3, Map map) {
        m(i5, 0, "bufferForPlaybackMs", "0");
        m(i6, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        m(i7, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m(i8, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        m(i, i5, "minBufferMs", "bufferForPlaybackMs");
        m(i2, i6, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        m(i, i7, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m(i2, i8, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        m(i3, i, "maxBufferMs", "minBufferMs");
        m(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        m(i10, 0, "backBufferDurationMs", "0");
        this.a = new iz4$c();
        this.b = new iz4$b();
        this.c = tp0Var;
        this.d = f85.O0(i);
        this.e = f85.O0(i2);
        this.f = f85.O0(i3);
        this.g = f85.O0(i4);
        this.h = f85.O0(i5);
        this.i = f85.O0(i6);
        this.j = f85.O0(i7);
        this.k = f85.O0(i8);
        this.l = i9;
        this.m = z;
        this.n = z2;
        this.o = f85.O0(i10);
        this.p = z3;
        this.r = new ConcurrentHashMap();
        this.q = com.google.common.collect.r.copyOf(map);
        this.s = -1L;
    }

    public static /* synthetic */ tp0 k(d dVar) {
        return dVar.c;
    }

    public static /* synthetic */ ConcurrentHashMap l(d dVar) {
        return dVar.r;
    }

    public static void m(int i, int i2, String str, String str2) {
        fw3.k(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public static int s(int i, boolean z) {
        switch (i) {
            case -2:
                return 0;
            case -1:
                return 13107200;
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return z ? 19660800 : 131072000;
            case 3:
                return 131072;
            case 4:
                return 26214400;
            case 5:
            case 6:
                return 131072;
            default:
                ce4.a();
                return 0;
        }
    }

    public final void A(dv3 dv3Var) {
        d$b d_b = (d$b) this.r.get(dv3Var);
        if (d_b != null) {
            int i = d_b.a - 1;
            d_b.a = i;
            if (i == 0) {
                this.r.remove(dv3Var);
                C();
            }
        }
    }

    public final void B(dv3 dv3Var) {
        d$b d_b = (d$b) fw3.n((d$b) this.r.get(dv3Var));
        int iW = w(dv3Var);
        if (iW == -1) {
            iW = 13107200;
        }
        d_b.c = iW;
        d_b.b = false;
    }

    public final void C() {
        boolean zIsEmpty = this.r.isEmpty();
        tp0 tp0Var = this.c;
        if (zIsEmpty) {
            tp0Var.f();
        } else {
            tp0Var.g(p());
        }
    }

    @Override // androidx.media3.exoplayer.j
    public boolean a(j$a j_a) {
        boolean zY = y(j_a);
        long jJ0 = f85.j0(j_a.e, j_a.f);
        long jQ = j_a.h ? q(zY) : r(zY);
        long j = j_a.i;
        if (j != -9223372036854775807L) {
            jQ = Math.min(j / 2, jQ);
        }
        if (jQ <= 0 || jJ0 >= jQ) {
            return true;
        }
        return !z(zY) && x(j_a.a) >= v(j_a.a);
    }

    @Override // androidx.media3.exoplayer.j
    public boolean b(dv3 dv3Var, iz4 iz4Var, cv2$b cv2_b, long j) {
        Iterator it = this.r.values().iterator();
        while (it.hasNext()) {
            if (((d$b) it.next()).b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.j
    public void c(j$a j_a, e25 e25Var, xc1[] xc1VarArr) {
        int iW = w(j_a.a);
        d$b d_b = (d$b) fw3.n((d$b) this.r.get(j_a.a));
        if (iW == -1) {
            iW = n(j_a, xc1VarArr);
        }
        d_b.c = iW;
        C();
    }

    @Override // androidx.media3.exoplayer.j
    public boolean d(dv3 dv3Var) {
        return this.p;
    }

    @Override // androidx.media3.exoplayer.j
    public c9 e(dv3 dv3Var) {
        return new d$a(this, dv3Var);
    }

    @Override // androidx.media3.exoplayer.j
    public long f(dv3 dv3Var) {
        return this.o;
    }

    @Override // androidx.media3.exoplayer.j
    public boolean g(j$a j_a) {
        dv3 dv3Var = j_a.a;
        d$b d_b = (d$b) fw3.n((d$b) this.r.get(dv3Var));
        boolean z = x(dv3Var) >= v(dv3Var);
        if (dv3Var.equals(dv3.d)) {
            return !z;
        }
        boolean zY = y(j_a);
        long jU = u(zY);
        long jT = t(zY);
        float f = j_a.f;
        if (f > 1.0f) {
            jU = Math.min(f85.d0(jU, f), jT);
        }
        long jMax = Math.max(jU, 500000L);
        long j = j_a.e;
        if (j < jMax) {
            boolean z2 = z(zY) || !z;
            d_b.b = z2;
            if (!z2 && j_a.e < 500000) {
                nn2.h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= jT || z) {
            d_b.b = false;
        }
        return d_b.b;
    }

    @Override // androidx.media3.exoplayer.j
    public void h(dv3 dv3Var) {
        A(dv3Var);
        if (this.r.isEmpty()) {
            this.s = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.j
    public void i(dv3 dv3Var) {
        A(dv3Var);
    }

    @Override // androidx.media3.exoplayer.j
    public void j(dv3 dv3Var) {
        long id = Thread.currentThread().getId();
        long j = this.s;
        fw3.t(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.s = id;
        d$b d_b = (d$b) this.r.get(dv3Var);
        if (d_b == null) {
            this.r.put(dv3Var, new d$b());
        } else {
            d_b.a++;
        }
        B(dv3Var);
    }

    public int n(j$a j_a, xc1[] xc1VarArr) {
        int iO = o(xc1VarArr);
        if (iO != -1) {
            return iO;
        }
        boolean zY = y(j_a);
        int iS = 0;
        for (xc1 xc1Var : xc1VarArr) {
            if (xc1Var != null) {
                iS += s(xc1Var.d().c, zY);
            }
        }
        return f85.n(iS, 13107200, 210239488);
    }

    public int o(xc1[] xc1VarArr) {
        return -1;
    }

    public int p() {
        Iterator it = this.r.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((d$b) it.next()).c;
        }
        return i;
    }

    public final long q(boolean z) {
        return z ? this.k : this.j;
    }

    public final long r(boolean z) {
        return z ? this.i : this.h;
    }

    public final long t(boolean z) {
        return z ? this.g : this.f;
    }

    public final long u(boolean z) {
        return z ? this.e : this.d;
    }

    public final int v(dv3 dv3Var) {
        return ((d$b) fw3.n((d$b) this.r.get(dv3Var))).c;
    }

    public final int w(dv3 dv3Var) {
        Integer num = (Integer) this.q.get(dv3Var.a);
        return (num == null || num.intValue() == -1) ? this.l : num.intValue();
    }

    public final int x(dv3 dv3Var) {
        return ((d$b) fw3.n((d$b) this.r.get(dv3Var))).b() * this.c.e();
    }

    public final boolean y(j$a j_a) {
        eu2$h eu2_h = j_a.b.n(j_a.b.h(j_a.c.a, this.b).c, this.a).c.b;
        if (eu2_h == null) {
            return false;
        }
        String scheme = eu2_h.a.getScheme();
        return TextUtils.isEmpty(scheme) || t.contains(scheme);
    }

    public final boolean z(boolean z) {
        return z ? this.n : this.m;
    }

    public d() {
        this(new tp0(true, DataUtil.SIZE_64K), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, -1, false, true, 0, false);
    }

    public d(tp0 tp0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2, int i10, boolean z3) {
        this(tp0Var, i, i2, i3, i4, i5, i6, i7, i8, i9, z, z2, i10, z3, com.google.common.collect.r.of());
    }
}
