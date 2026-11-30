package defpackage;

import android.net.Uri;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ku implements qy3 {
    public final sd1 a;
    public nd1 b;
    public od1 c;

    public ku(sd1 sd1Var) {
        this.a = sd1Var;
    }

    public static /* synthetic */ String f(nd1 nd1Var) {
        return nd1Var.d().getClass().getSimpleName();
    }

    @Override // defpackage.qy3
    public void a(long j, long j2) {
        ((nd1) fw3.n(this.b)).a(j, j2);
    }

    @Override // defpackage.qy3
    public void b() {
        nd1 nd1Var = this.b;
        if (nd1Var == null) {
            return;
        }
        nd1 nd1VarD = nd1Var.d();
        if (nd1VarD instanceof c23) {
            ((c23) nd1VarD).m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // defpackage.qy3
    public void c(ln0 ln0Var, Uri uri, Map map, long j, long j2, pd1 pd1Var) throws h65 {
        nd1 nd1Var;
        jt0 jt0Var = new jt0(ln0Var, j, j2);
        this.c = jt0Var;
        if (this.b != null) {
            return;
        }
        nd1[] nd1VarArrA = this.a.a(uri, map);
        p$a p_aBuilderWithExpectedSize = p.builderWithExpectedSize(nd1VarArrA.length);
        if (nd1VarArrA.length == 1) {
            nd1Var = nd1VarArrA[0];
            this.b = nd1Var;
        } else {
            for (nd1 nd1Var2 : nd1VarArrA) {
                try {
                    if (nd1Var2.c(jt0Var)) {
                        this.b = nd1Var2;
                        fw3.s(true);
                        jt0Var.g();
                        break;
                    } else {
                        p_aBuilderWithExpectedSize.l(nd1Var2.e());
                        boolean z = this.b != null || jt0Var.getPosition() == j;
                        fw3.s(z);
                        jt0Var.g();
                    }
                } catch (EOFException unused) {
                    if (this.b != null || jt0Var.getPosition() == j) {
                    }
                } catch (Throwable th) {
                    fw3.s(this.b != null || jt0Var.getPosition() == j);
                    jt0Var.g();
                    throw th;
                }
                fw3.s(z);
                jt0Var.g();
            }
            nd1 nd1Var3 = this.b;
            if (nd1Var3 == null) {
                throw new h65("None of the available extractors (" + ah2.h(", ").e(dm2.j(p.copyOf(nd1VarArrA), new ju())) + ") could read the stream.", (Uri) fw3.n(uri), p_aBuilderWithExpectedSize.n());
            }
            nd1Var = nd1Var3;
        }
        nd1Var.f(pd1Var);
    }

    @Override // defpackage.qy3
    public long d() {
        od1 od1Var = this.c;
        if (od1Var != null) {
            return od1Var.getPosition();
        }
        return -1L;
    }

    @Override // defpackage.qy3
    public int e(xv3 xv3Var) {
        return ((nd1) fw3.n(this.b)).b((od1) fw3.n(this.c), xv3Var);
    }

    @Override // defpackage.qy3
    public void release() {
        nd1 nd1Var = this.b;
        if (nd1Var != null) {
            nd1Var.release();
            this.b = null;
        }
        this.c = null;
    }
}
