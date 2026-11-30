package defpackage;

import android.util.Log;
import com.bumptech.glide.load.data.a;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dk4 implements in0, in0$a {
    public final mo0 a;
    public final in0$a b;
    public volatile int c;
    public volatile cn0 d;
    public volatile Object e;
    public volatile h03$a f;
    public volatile dn0 g;

    public dk4(mo0 mo0Var, in0$a in0_a) {
        this.a = mo0Var;
        this.b = in0_a;
    }

    @Override // defpackage.in0$a
    public void a(fi2 fi2Var, Exception exc, hn0 hn0Var, qn0 qn0Var) {
        this.b.a(fi2Var, exc, hn0Var, this.f.c.e());
    }

    @Override // defpackage.in0
    public boolean b() {
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!d(obj)) {
                    return true;
                }
            } catch (IOException unused) {
                Log.isLoggable("SourceGenerator", 3);
            }
        }
        if (this.d != null && this.d.b()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && f()) {
            List listG = this.a.g();
            int i = this.c;
            this.c = i + 1;
            this.f = (h03$a) listG.get(i);
            if (this.f != null && (this.a.e().c(this.f.c.e()) || this.a.u(this.f.c.a()))) {
                j(this.f);
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.in0$a
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.in0
    public void cancel() {
        h03$a h03_a = this.f;
        if (h03_a != null) {
            h03_a.c.cancel();
        }
    }

    public final boolean d(Object obj) throws Throwable {
        Throwable th;
        long jB = sn2.b();
        boolean z = false;
        try {
            a aVarO = this.a.o(obj);
            Object objA = aVarO.a();
            e81 e81VarQ = this.a.q(objA);
            en0 en0Var = new en0(e81VarQ, objA, this.a.k());
            dn0 dn0Var = new dn0(this.f.a, this.a.p());
            e21 e21VarD = this.a.d();
            e21VarD.b(dn0Var, en0Var);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dn0Var + ", data: " + obj + ", encoder: " + e81VarQ + ", duration: " + sn2.a(jB));
            }
            if (e21VarD.a(dn0Var) != null) {
                this.g = dn0Var;
                this.d = new cn0(Collections.singletonList(this.f.a), this.a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.g);
                Objects.toString(obj);
            }
            try {
                this.b.e(this.f.a, aVarO.a(), this.f.c, this.f.c.e(), this.f.a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.f.c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // defpackage.in0$a
    public void e(fi2 fi2Var, Object obj, hn0 hn0Var, qn0 qn0Var, fi2 fi2Var2) {
        this.b.e(fi2Var, obj, hn0Var, this.f.c.e(), fi2Var);
    }

    public final boolean f() {
        return this.c < this.a.g().size();
    }

    public boolean g(h03$a h03_a) {
        h03$a h03_a2 = this.f;
        return h03_a2 != null && h03_a2 == h03_a;
    }

    public void h(h03$a h03_a, Object obj) {
        g21 g21VarE = this.a.e();
        if (obj != null && g21VarE.c(h03_a.c.e())) {
            this.e = obj;
            this.b.c();
        } else {
            in0$a in0_a = this.b;
            fi2 fi2Var = h03_a.a;
            hn0 hn0Var = h03_a.c;
            in0_a.e(fi2Var, obj, hn0Var, hn0Var.e(), this.g);
        }
    }

    public void i(h03$a h03_a, Exception exc) {
        in0$a in0_a = this.b;
        dn0 dn0Var = this.g;
        hn0 hn0Var = h03_a.c;
        in0_a.a(dn0Var, exc, hn0Var, hn0Var.e());
    }

    public final void j(h03$a h03_a) {
        this.f.c.d(this.a.l(), new dk4$a(this, h03_a));
    }
}
