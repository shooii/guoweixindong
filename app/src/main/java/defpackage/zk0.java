package defpackage;

import android.text.Spannable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class zk0 extends a1 {
    public final List a = new ArrayList(0);
    public boolean b;

    public static void A(yr2$b yr2_b) {
        yr2_b.b(sl2.class, new zk0$o());
    }

    public static int B(b53 b53Var) {
        int i = 0;
        for (b53 b53VarF = b53Var.f(); b53VarF != null; b53VarF = b53VarF.f()) {
            if (b53VarF instanceof sl2) {
                i++;
            }
        }
        return i;
    }

    public static void C(yr2$b yr2_b) {
        yr2_b.b(ao3.class, new th4());
    }

    public static void D(yr2$b yr2_b) {
        yr2_b.b(ip3.class, new zk0$e());
    }

    public static void E(yr2$b yr2_b) {
        yr2_b.b(uj4.class, new zk0$c());
    }

    public static void F(yr2$b yr2_b) {
        yr2_b.b(fp4.class, new zk0$h());
    }

    public static void H(yr2$b yr2_b) {
        yr2_b.b(ly4.class, new zk0$a());
    }

    public static void I(yr2 yr2Var, String str, String str2, b53 b53Var) {
        yr2Var.a(b53Var);
        int length = yr2Var.length();
        yr2Var.builder().a((char) 160).a('\n').b(yr2Var.configuration().d().a(str, str2));
        yr2Var.B();
        yr2Var.builder().a((char) 160);
        al0.g.d(yr2Var.r(), str);
        yr2Var.c(b53Var, length);
        yr2Var.g(b53Var);
    }

    public static /* synthetic */ List l(zk0 zk0Var) {
        return zk0Var.a;
    }

    public static /* synthetic */ int m(b53 b53Var) {
        return B(b53Var);
    }

    public static /* synthetic */ boolean n(ip3 ip3Var) {
        return y(ip3Var);
    }

    public static void o(yr2$b yr2_b) {
        yr2_b.b(ks.class, new zk0$j());
    }

    public static void p(yr2$b yr2_b) {
        yr2_b.b(cu.class, new th4());
    }

    public static void q(yr2$b yr2_b) {
        yr2_b.b(tc0.class, new zk0$k());
    }

    public static zk0 r() {
        return new zk0();
    }

    public static void s(yr2$b yr2_b) {
        yr2_b.b(k71.class, new zk0$i());
    }

    public static void t(yr2$b yr2_b) {
        yr2_b.b(mi1.class, new zk0$l());
    }

    public static void u(yr2$b yr2_b) {
        yr2_b.b(nz1.class, new zk0$d());
    }

    public static void v(yr2$b yr2_b) {
        yr2_b.b(uz1.class, new zk0$b());
    }

    public static void w(yr2$b yr2_b) {
        yr2_b.b(a62.class, new zk0$n());
    }

    public static void x(yr2$b yr2_b) {
        yr2_b.b(u82.class, new zk0$m());
    }

    public static boolean y(ip3 ip3Var) {
        cs csVarM = ip3Var.m();
        if (csVarM == null) {
            return false;
        }
        b53 b53VarF = csVarM.f();
        if (b53VarF instanceof ml2) {
            return ((ml2) b53VarF).n();
        }
        return false;
    }

    public static void z(yr2$b yr2_b) {
        yr2_b.b(cl2.class, new zk0$f());
    }

    public final void G(yr2$b yr2_b) {
        yr2_b.b(fx4.class, new zk0$g(this));
    }

    @Override // defpackage.ur2
    public void d(TextView textView) {
        if (this.b || textView.getMovementMethod() != null) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // defpackage.ur2
    public void i(vr2$a vr2_a) {
        vc0 vc0Var = new vc0();
        vr2_a.a(fp4.class, new hp4()).a(k71.class, new n71()).a(ks.class, new ns()).a(tc0.class, new yc0()).a(mi1.class, vc0Var).a(u82.class, vc0Var).a(sl2.class, new ul2()).a(uz1.class, new xz1()).a(cl2.class, new jl2()).a(ly4.class, new oy4());
    }

    @Override // defpackage.ur2
    public void j(TextView textView, Spanned spanned) {
        bo3.a(textView, spanned);
        if (spanned instanceof Spannable) {
            fy4.a((Spannable) spanned, textView);
        }
    }

    @Override // defpackage.ur2
    public void k(yr2$b yr2_b) {
        G(yr2_b);
        F(yr2_b);
        s(yr2_b);
        o(yr2_b);
        q(yr2_b);
        t(yr2_b);
        x(yr2_b);
        w(yr2_b);
        p(yr2_b);
        C(yr2_b);
        A(yr2_b);
        H(yr2_b);
        v(yr2_b);
        E(yr2_b);
        u(yr2_b);
        D(yr2_b);
        z(yr2_b);
    }
}
