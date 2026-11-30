package defpackage;

import android.util.Log;
import com.bumptech.glide.c;
import com.bumptech.glide.load.data.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class po0 implements in0$a, Runnable, Comparable, hh1$f {
    public qn0 A;
    public hn0 B;
    public volatile in0 C;
    public volatile boolean D;
    public volatile boolean E;
    public boolean F;
    public final po0$e d;
    public final rv3 e;
    public c h;
    public fi2 i;
    public mx3 j;
    public o81 k;
    public int l;
    public int m;
    public g21 n;
    public jn3 o;
    public po0$b p;
    public int q;
    public po0$h r;
    public po0$g s;
    public long t;
    public boolean u;
    public Object v;
    public Thread w;
    public fi2 x;
    public fi2 y;
    public Object z;
    public final mo0 a = new mo0();
    public final List b = new ArrayList();
    public final pm4 c = pm4.a();
    public final po0$d f = new po0$d();
    public final po0$f g = new po0$f();

    public po0(po0$e po0_e, rv3 rv3Var) {
        this.d = po0_e;
        this.e = rv3Var;
    }

    public u64 A(qn0 qn0Var, u64 u64Var) {
        u64 u64VarA;
        u25 u25Var;
        a81 a81VarB;
        d74 d74VarN;
        fi2 dn0Var;
        Class<?> cls = u64Var.get().getClass();
        if (qn0Var != qn0.RESOURCE_DISK_CACHE) {
            u25 u25VarS = this.a.s(cls);
            u25Var = u25VarS;
            u64VarA = u25VarS.a(this.h, u64Var, this.l, this.m);
        } else {
            u64VarA = u64Var;
            u25Var = null;
        }
        if (!u64Var.equals(u64VarA)) {
            u64Var.n();
        }
        if (this.a.w(u64VarA)) {
            d74VarN = this.a.n(u64VarA);
            a81VarB = d74VarN.b(this.o);
        } else {
            a81VarB = a81.NONE;
            d74VarN = null;
        }
        if (!this.n.d(!this.a.y(this.x), qn0Var, a81VarB)) {
            return u64VarA;
        }
        if (d74VarN == null) {
            throw new z44$d(u64VarA.get().getClass());
        }
        int i = po0$a.c[a81VarB.ordinal()];
        if (i == 1) {
            dn0Var = new dn0(this.x, this.i);
        } else {
            if (i != 2) {
                b.a("Unknown strategy: ", a81VarB);
                return null;
            }
            dn0Var = new x64(this.a.b(), this.x, this.i, this.l, this.m, u25Var, cls, this.o);
        }
        mn2 mn2VarB = mn2.b(u64VarA);
        this.f.d(dn0Var, d74VarN, mn2VarB);
        return mn2VarB;
    }

    public void B(boolean z) {
        if (this.g.d(z)) {
            C();
        }
    }

    public final void C() {
        this.g.e();
        this.f.a();
        this.a.a();
        this.D = false;
        this.h = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.v = null;
        this.b.clear();
        this.e.a(this);
    }

    public final void D(po0$g po0_g) {
        this.s = po0_g;
        this.p.e(this);
    }

    public final void E() {
        this.w = Thread.currentThread();
        this.t = sn2.b();
        boolean zB = false;
        while (!this.E && this.C != null && !(zB = this.C.b())) {
            this.r = k(this.r);
            this.C = j();
            if (this.r == po0$h.SOURCE) {
                D(po0$g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.r == po0$h.FINISHED || this.E) && !zB) {
            x();
        }
    }

    public final u64 F(Object obj, qn0 qn0Var, pm2 pm2Var) {
        jn3 jn3VarL = l(qn0Var);
        a aVarL = this.h.i().l(obj);
        try {
            return pm2Var.a(aVarL, jn3VarL, this.l, this.m, new po0$c(this, qn0Var));
        } finally {
            aVarL.b();
        }
    }

    public final void G() {
        int i = po0$a.a[this.s.ordinal()];
        if (i == 1) {
            this.r = k(po0$h.INITIALIZE);
            this.C = j();
            E();
        } else if (i == 2) {
            E();
        } else if (i == 3) {
            i();
        } else {
            ik5.a("Unrecognized run reason: ", this.s);
        }
    }

    public final void H() {
        Throwable th;
        this.c.c();
        if (!this.D) {
            this.D = true;
            return;
        }
        if (this.b.isEmpty()) {
            th = null;
        } else {
            List list = this.b;
            th = (Throwable) list.get(list.size() - 1);
        }
        wk0.a("Already notified", th);
    }

    public boolean I() {
        po0$h po0_hK = k(po0$h.INITIALIZE);
        return po0_hK == po0$h.RESOURCE_CACHE || po0_hK == po0$h.DATA_CACHE;
    }

    @Override // defpackage.in0$a
    public void a(fi2 fi2Var, Exception exc, hn0 hn0Var, qn0 qn0Var) {
        hn0Var.b();
        yx1 yx1Var = new yx1("Fetching data failed", exc);
        yx1Var.setLoggingDetails(fi2Var, qn0Var, hn0Var.a());
        this.b.add(yx1Var);
        if (Thread.currentThread() != this.w) {
            D(po0$g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            E();
        }
    }

    public void b() {
        this.E = true;
        in0 in0Var = this.C;
        if (in0Var != null) {
            in0Var.cancel();
        }
    }

    @Override // defpackage.in0$a
    public void c() {
        D(po0$g.SWITCH_TO_SOURCE_SERVICE);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return f((po0) obj);
    }

    @Override // defpackage.hh1$f
    public pm4 d() {
        return this.c;
    }

    @Override // defpackage.in0$a
    public void e(fi2 fi2Var, Object obj, hn0 hn0Var, qn0 qn0Var, fi2 fi2Var2) {
        this.x = fi2Var;
        this.z = obj;
        this.B = hn0Var;
        this.A = qn0Var;
        this.y = fi2Var2;
        this.F = fi2Var != this.a.c().get(0);
        if (Thread.currentThread() != this.w) {
            D(po0$g.DECODE_DATA);
            return;
        }
        cy1.a("DecodeJob.decodeFromRetrievedData");
        try {
            i();
        } finally {
            cy1.e();
        }
    }

    public int f(po0 po0Var) {
        int iM = m() - po0Var.m();
        return iM == 0 ? this.q - po0Var.q : iM;
    }

    public final u64 g(hn0 hn0Var, Object obj, qn0 qn0Var) {
        if (obj == null) {
            hn0Var.b();
            return null;
        }
        try {
            long jB = sn2.b();
            u64 u64VarH = h(obj, qn0Var);
            if (Log.isLoggable("DecodeJob", 2)) {
                t("Decoded result " + u64VarH, jB);
            }
            return u64VarH;
        } finally {
            hn0Var.b();
        }
    }

    public final u64 h(Object obj, qn0 qn0Var) {
        return F(obj, qn0Var, this.a.h(obj.getClass()));
    }

    public final void i() {
        u64 u64VarG;
        if (Log.isLoggable("DecodeJob", 2)) {
            u("Retrieved data", this.t, "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        try {
            u64VarG = g(this.B, this.z, this.A);
        } catch (yx1 e) {
            e.setLoggingDetails(this.y, this.A);
            this.b.add(e);
            u64VarG = null;
        }
        if (u64VarG != null) {
            w(u64VarG, this.A, this.F);
        } else {
            E();
        }
    }

    public final in0 j() {
        int i = po0$a.b[this.r.ordinal()];
        if (i == 1) {
            return new w64(this.a, this);
        }
        if (i == 2) {
            return new cn0(this.a, this);
        }
        if (i == 3) {
            return new dk4(this.a, this);
        }
        if (i == 4) {
            return null;
        }
        ik5.a("Unrecognized stage: ", this.r);
        return null;
    }

    public final po0$h k(po0$h po0_h) {
        int i = po0$a.b[po0_h.ordinal()];
        if (i == 1) {
            return this.n.a() ? po0$h.DATA_CACHE : k(po0$h.DATA_CACHE);
        }
        if (i == 2) {
            return this.u ? po0$h.FINISHED : po0$h.SOURCE;
        }
        if (i == 3 || i == 4) {
            return po0$h.FINISHED;
        }
        if (i == 5) {
            return this.n.b() ? po0$h.RESOURCE_CACHE : k(po0$h.RESOURCE_CACHE);
        }
        b.a("Unrecognized stage: ", po0_h);
        return null;
    }

    public final jn3 l(qn0 qn0Var) {
        jn3 jn3Var = this.o;
        boolean z = qn0Var == qn0.RESOURCE_DISK_CACHE || this.a.x();
        cn3 cn3Var = l31.j;
        Boolean bool = (Boolean) jn3Var.c(cn3Var);
        if (bool != null && (!bool.booleanValue() || z)) {
            return jn3Var;
        }
        jn3 jn3Var2 = new jn3();
        jn3Var2.d(this.o);
        jn3Var2.f(cn3Var, Boolean.valueOf(z));
        return jn3Var2;
    }

    public final int m() {
        return this.j.ordinal();
    }

    public po0 n(c cVar, Object obj, o81 o81Var, fi2 fi2Var, int i, int i2, Class cls, Class cls2, mx3 mx3Var, g21 g21Var, Map map, boolean z, boolean z2, boolean z3, jn3 jn3Var, po0$b po0_b, int i3) {
        this.a.v(cVar, obj, fi2Var, i, i2, g21Var, cls, cls2, mx3Var, jn3Var, map, z, z2, this.d);
        this.h = cVar;
        this.i = fi2Var;
        this.j = mx3Var;
        this.k = o81Var;
        this.l = i;
        this.m = i2;
        this.n = g21Var;
        this.u = z3;
        this.o = jn3Var;
        this.p = po0_b;
        this.q = i3;
        this.s = po0$g.INITIALIZE;
        this.v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        cy1.c("DecodeJob#run(reason=%s, model=%s)", this.s, this.v);
        hn0 hn0Var = this.B;
        try {
            try {
                try {
                    if (this.E) {
                        x();
                        if (hn0Var != null) {
                            hn0Var.b();
                        }
                        cy1.e();
                        return;
                    }
                    G();
                    if (hn0Var != null) {
                        hn0Var.b();
                    }
                    cy1.e();
                } catch (Throwable th) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Objects.toString(this.r);
                    }
                    if (this.r != po0$h.ENCODE) {
                        this.b.add(th);
                        x();
                    }
                    if (!this.E) {
                        throw th;
                    }
                    throw th;
                }
            } catch (hy e) {
                throw e;
            }
        } catch (Throwable th2) {
            if (hn0Var != null) {
                hn0Var.b();
            }
            cy1.e();
            throw th2;
        }
    }

    public final void t(String str, long j) {
        u(str, j, null);
    }

    public final void u(String str, long j, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(sn2.a(j));
        sb.append(", load key: ");
        sb.append(this.k);
        sb.append(str2 != null ? ", ".concat(str2) : "");
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    public final void v(u64 u64Var, qn0 qn0Var, boolean z) {
        H();
        this.p.c(u64Var, qn0Var, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(u64 u64Var, qn0 qn0Var, boolean z) {
        mn2 mn2Var;
        cy1.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (u64Var instanceof b92) {
                ((b92) u64Var).a();
            }
            if (this.f.c()) {
                u64Var = mn2.b(u64Var);
                mn2Var = u64Var;
            } else {
                mn2Var = 0;
            }
            v(u64Var, qn0Var, z);
            this.r = po0$h.ENCODE;
            try {
                if (this.f.c()) {
                    this.f.b(this.d, this.o);
                }
                if (mn2Var != 0) {
                    mn2Var.e();
                }
                y();
                cy1.e();
            } catch (Throwable th) {
                if (mn2Var != 0) {
                    mn2Var.e();
                }
                throw th;
            }
        } catch (Throwable th2) {
            cy1.e();
            throw th2;
        }
    }

    public final void x() {
        H();
        this.p.b(new yx1("Failed to load resource", new ArrayList(this.b)));
        z();
    }

    public final void y() {
        if (this.g.b()) {
            C();
        }
    }

    public final void z() {
        if (this.g.c()) {
            C();
        }
    }
}
