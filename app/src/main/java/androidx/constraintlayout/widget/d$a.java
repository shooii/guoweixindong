package androidx.constraintlayout.widget;

import android.view.ViewGroup$MarginLayoutParams;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$a {
    public int a;
    public String b;
    public final d$d c = new d$d();
    public final d$c d = new d$c();
    public final d$b e = new d$b();
    public final d$e f = new d$e();
    public HashMap g = new HashMap();
    public d$a$a h;

    public static /* synthetic */ void a(d$a d_a, int i, ConstraintLayout$b constraintLayout$b) {
        d_a.d(i, constraintLayout$b);
    }

    public void b(ConstraintLayout$b constraintLayout$b) {
        d$b d_b = this.e;
        constraintLayout$b.e = d_b.j;
        constraintLayout$b.f = d_b.k;
        constraintLayout$b.g = d_b.l;
        constraintLayout$b.h = d_b.m;
        constraintLayout$b.i = d_b.n;
        constraintLayout$b.j = d_b.o;
        constraintLayout$b.k = d_b.p;
        constraintLayout$b.l = d_b.q;
        constraintLayout$b.m = d_b.r;
        constraintLayout$b.n = d_b.s;
        constraintLayout$b.o = d_b.t;
        constraintLayout$b.s = d_b.u;
        constraintLayout$b.t = d_b.v;
        constraintLayout$b.u = d_b.w;
        constraintLayout$b.v = d_b.x;
        ((ViewGroup$MarginLayoutParams) constraintLayout$b).leftMargin = d_b.H;
        ((ViewGroup$MarginLayoutParams) constraintLayout$b).rightMargin = d_b.I;
        ((ViewGroup$MarginLayoutParams) constraintLayout$b).topMargin = d_b.J;
        ((ViewGroup$MarginLayoutParams) constraintLayout$b).bottomMargin = d_b.K;
        constraintLayout$b.A = d_b.T;
        constraintLayout$b.B = d_b.S;
        constraintLayout$b.x = d_b.P;
        constraintLayout$b.z = d_b.R;
        constraintLayout$b.G = d_b.y;
        constraintLayout$b.H = d_b.z;
        constraintLayout$b.p = d_b.B;
        constraintLayout$b.q = d_b.C;
        constraintLayout$b.r = d_b.D;
        constraintLayout$b.I = d_b.A;
        constraintLayout$b.X = d_b.E;
        constraintLayout$b.Y = d_b.F;
        constraintLayout$b.M = d_b.V;
        constraintLayout$b.L = d_b.W;
        constraintLayout$b.O = d_b.Y;
        constraintLayout$b.N = d_b.X;
        constraintLayout$b.a0 = d_b.n0;
        constraintLayout$b.b0 = d_b.o0;
        constraintLayout$b.P = d_b.Z;
        constraintLayout$b.Q = d_b.a0;
        constraintLayout$b.T = d_b.b0;
        constraintLayout$b.U = d_b.c0;
        constraintLayout$b.R = d_b.d0;
        constraintLayout$b.S = d_b.e0;
        constraintLayout$b.V = d_b.f0;
        constraintLayout$b.W = d_b.g0;
        constraintLayout$b.Z = d_b.G;
        constraintLayout$b.c = d_b.h;
        constraintLayout$b.a = d_b.f;
        constraintLayout$b.b = d_b.g;
        ((ViewGroup$MarginLayoutParams) constraintLayout$b).width = d_b.d;
        ((ViewGroup$MarginLayoutParams) constraintLayout$b).height = d_b.e;
        String str = d_b.m0;
        if (str != null) {
            constraintLayout$b.c0 = str;
        }
        constraintLayout$b.d0 = d_b.q0;
        constraintLayout$b.setMarginStart(d_b.M);
        constraintLayout$b.setMarginEnd(this.e.L);
        constraintLayout$b.a();
    }

    public d$a c() {
        d$a d_a = new d$a();
        d_a.e.a(this.e);
        d_a.d.a(this.d);
        d_a.c.a(this.c);
        d_a.f.a(this.f);
        d_a.a = this.a;
        d_a.h = this.h;
        return d_a;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return c();
    }

    public final void d(int i, ConstraintLayout$b constraintLayout$b) {
        this.a = i;
        d$b d_b = this.e;
        d_b.j = constraintLayout$b.e;
        d_b.k = constraintLayout$b.f;
        d_b.l = constraintLayout$b.g;
        d_b.m = constraintLayout$b.h;
        d_b.n = constraintLayout$b.i;
        d_b.o = constraintLayout$b.j;
        d_b.p = constraintLayout$b.k;
        d_b.q = constraintLayout$b.l;
        d_b.r = constraintLayout$b.m;
        d_b.s = constraintLayout$b.n;
        d_b.t = constraintLayout$b.o;
        d_b.u = constraintLayout$b.s;
        d_b.v = constraintLayout$b.t;
        d_b.w = constraintLayout$b.u;
        d_b.x = constraintLayout$b.v;
        d_b.y = constraintLayout$b.G;
        d_b.z = constraintLayout$b.H;
        d_b.A = constraintLayout$b.I;
        d_b.B = constraintLayout$b.p;
        d_b.C = constraintLayout$b.q;
        d_b.D = constraintLayout$b.r;
        d_b.E = constraintLayout$b.X;
        d_b.F = constraintLayout$b.Y;
        d_b.G = constraintLayout$b.Z;
        d_b.h = constraintLayout$b.c;
        d_b.f = constraintLayout$b.a;
        d_b.g = constraintLayout$b.b;
        d_b.d = ((ViewGroup$MarginLayoutParams) constraintLayout$b).width;
        d_b.e = ((ViewGroup$MarginLayoutParams) constraintLayout$b).height;
        d_b.H = ((ViewGroup$MarginLayoutParams) constraintLayout$b).leftMargin;
        d_b.I = ((ViewGroup$MarginLayoutParams) constraintLayout$b).rightMargin;
        d_b.J = ((ViewGroup$MarginLayoutParams) constraintLayout$b).topMargin;
        d_b.K = ((ViewGroup$MarginLayoutParams) constraintLayout$b).bottomMargin;
        d_b.N = constraintLayout$b.D;
        d_b.V = constraintLayout$b.M;
        d_b.W = constraintLayout$b.L;
        d_b.Y = constraintLayout$b.O;
        d_b.X = constraintLayout$b.N;
        d_b.n0 = constraintLayout$b.a0;
        d_b.o0 = constraintLayout$b.b0;
        d_b.Z = constraintLayout$b.P;
        d_b.a0 = constraintLayout$b.Q;
        d_b.b0 = constraintLayout$b.T;
        d_b.c0 = constraintLayout$b.U;
        d_b.d0 = constraintLayout$b.R;
        d_b.e0 = constraintLayout$b.S;
        d_b.f0 = constraintLayout$b.V;
        d_b.g0 = constraintLayout$b.W;
        d_b.m0 = constraintLayout$b.c0;
        d_b.P = constraintLayout$b.x;
        d_b.R = constraintLayout$b.z;
        d_b.O = constraintLayout$b.w;
        d_b.Q = constraintLayout$b.y;
        d_b.T = constraintLayout$b.A;
        d_b.S = constraintLayout$b.B;
        d_b.U = constraintLayout$b.C;
        d_b.q0 = constraintLayout$b.d0;
        d_b.L = constraintLayout$b.getMarginEnd();
        this.e.M = constraintLayout$b.getMarginStart();
    }
}
