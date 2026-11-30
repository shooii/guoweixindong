package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.r;
import com.google.common.collect.r$b;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hs0$a {
    public final iz4$b a;
    public p b = p.of();
    public r c = r.of();
    public cv2$b d;
    public cv2$b e;
    public cv2$b f;

    public hs0$a(iz4$b iz4_b) {
        this.a = iz4_b;
    }

    public static /* synthetic */ p a(hs0$a hs0_a) {
        return hs0_a.b;
    }

    public static cv2$b c(fu3 fu3Var, p pVar, cv2$b cv2_b, iz4$b iz4_b) {
        iz4 iz4VarS = fu3Var.s();
        int iE = fu3Var.E();
        Object objM = iz4VarS.q() ? null : iz4VarS.m(iE);
        int iD = (fu3Var.a() || iz4VarS.q()) ? -1 : iz4VarS.f(iE, iz4_b).d(f85.O0(fu3Var.V()) - iz4_b.o());
        for (int i = 0; i < pVar.size(); i++) {
            cv2$b cv2_b2 = (cv2$b) pVar.get(i);
            if (i(cv2_b2, objM, fu3Var.a(), fu3Var.o(), fu3Var.I(), iD)) {
                return cv2_b2;
            }
        }
        if (pVar.isEmpty() && cv2_b != null && i(cv2_b, objM, fu3Var.a(), fu3Var.o(), fu3Var.I(), iD)) {
            return cv2_b;
        }
        return null;
    }

    public static boolean i(cv2$b cv2_b, Object obj, boolean z, int i, int i2, int i3) {
        if (!cv2_b.a.equals(obj)) {
            return false;
        }
        if (z && cv2_b.b == i && cv2_b.c == i2) {
            return true;
        }
        return !z && cv2_b.b == -1 && cv2_b.e == i3;
    }

    public final void b(r$b r_b, cv2$b cv2_b, iz4 iz4Var) {
        if (cv2_b == null) {
            return;
        }
        if (iz4Var.b(cv2_b.a) != -1) {
            r_b.h(cv2_b, iz4Var);
            return;
        }
        iz4 iz4Var2 = (iz4) this.c.get(cv2_b);
        if (iz4Var2 != null) {
            r_b.h(cv2_b, iz4Var2);
        }
    }

    public cv2$b d() {
        return this.d;
    }

    public cv2$b e() {
        if (this.b.isEmpty()) {
            return null;
        }
        return (cv2$b) hd2.f(this.b);
    }

    public iz4 f(cv2$b cv2_b) {
        return (iz4) this.c.get(cv2_b);
    }

    public cv2$b g() {
        return this.e;
    }

    public cv2$b h() {
        return this.f;
    }

    public void j(fu3 fu3Var) {
        this.d = c(fu3Var, this.b, this.e, this.a);
    }

    public void k(List list, cv2$b cv2_b, fu3 fu3Var) {
        this.b = p.copyOf(list);
        if (!list.isEmpty()) {
            this.e = (cv2$b) list.get(0);
            this.f = (cv2$b) fw3.n(cv2_b);
        }
        if (this.d == null) {
            this.d = c(fu3Var, this.b, this.e, this.a);
        }
        m(fu3Var.s());
    }

    public void l(fu3 fu3Var) {
        this.d = c(fu3Var, this.b, this.e, this.a);
        m(fu3Var.s());
    }

    public final void m(iz4 iz4Var) {
        p pVar;
        r$b r_bBuilder = r.builder();
        if (this.b.isEmpty()) {
            b(r_bBuilder, this.e, iz4Var);
            if (!Objects.equals(this.f, this.e)) {
                b(r_bBuilder, this.f, iz4Var);
            }
            if (!Objects.equals(this.d, this.e) && !Objects.equals(this.d, this.f)) {
                b(r_bBuilder, this.d, iz4Var);
            }
        } else {
            int i = 0;
            while (true) {
                int size = this.b.size();
                pVar = this.b;
                if (i >= size) {
                    break;
                }
                b(r_bBuilder, (cv2$b) pVar.get(i), iz4Var);
                i++;
            }
            if (!pVar.contains(this.d)) {
                b(r_bBuilder, this.d, iz4Var);
            }
        }
        this.c = r_bBuilder.d();
    }
}
