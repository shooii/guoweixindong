package defpackage;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h35 extends a35 {
    public int K;
    public ArrayList I = new ArrayList();
    public boolean J = true;
    public boolean L = false;
    public int M = 0;

    @Override // defpackage.a35
    public void M(View view) {
        super.M(view);
        int size = this.I.size();
        for (int i = 0; i < size; i++) {
            ((a35) this.I.get(i)).M(view);
        }
    }

    @Override // defpackage.a35
    public /* bridge */ /* synthetic */ a35 O(a35$f a35_f) {
        return j0(a35_f);
    }

    @Override // defpackage.a35
    public /* bridge */ /* synthetic */ a35 P(View view) {
        return k0(view);
    }

    @Override // defpackage.a35
    public void Q(View view) {
        super.Q(view);
        int size = this.I.size();
        for (int i = 0; i < size; i++) {
            ((a35) this.I.get(i)).Q(view);
        }
    }

    @Override // defpackage.a35
    public void U() {
        ArrayList arrayList;
        if (this.I.isEmpty()) {
            b0();
            o();
            return;
        }
        p0();
        int i = 0;
        if (this.J) {
            ArrayList arrayList2 = this.I;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((a35) obj).U();
            }
            return;
        }
        int i2 = 1;
        while (true) {
            int size2 = this.I.size();
            arrayList = this.I;
            if (i2 >= size2) {
                break;
            }
            ((a35) arrayList.get(i2 - 1)).a(new h35$a(this, (a35) this.I.get(i2)));
            i2++;
        }
        a35 a35Var = (a35) arrayList.get(0);
        if (a35Var != null) {
            a35Var.U();
        }
    }

    @Override // defpackage.a35
    public /* bridge */ /* synthetic */ a35 V(long j) {
        return l0(j);
    }

    @Override // defpackage.a35
    public void W(a35$e a35_e) {
        super.W(a35_e);
        this.M |= 8;
        int size = this.I.size();
        for (int i = 0; i < size; i++) {
            ((a35) this.I.get(i)).W(a35_e);
        }
    }

    @Override // defpackage.a35
    public /* bridge */ /* synthetic */ a35 X(TimeInterpolator timeInterpolator) {
        return m0(timeInterpolator);
    }

    @Override // defpackage.a35
    public void Y(zp3 zp3Var) {
        super.Y(zp3Var);
        this.M |= 4;
        if (this.I != null) {
            for (int i = 0; i < this.I.size(); i++) {
                ((a35) this.I.get(i)).Y(zp3Var);
            }
        }
    }

    @Override // defpackage.a35
    public void Z(g35 g35Var) {
        super.Z(g35Var);
        this.M |= 2;
        int size = this.I.size();
        for (int i = 0; i < size; i++) {
            ((a35) this.I.get(i)).Z(g35Var);
        }
    }

    @Override // defpackage.a35
    public /* bridge */ /* synthetic */ a35 a(a35$f a35_f) {
        return d0(a35_f);
    }

    @Override // defpackage.a35
    public /* bridge */ /* synthetic */ a35 a0(long j) {
        return o0(j);
    }

    @Override // defpackage.a35
    public /* bridge */ /* synthetic */ a35 b(View view) {
        return e0(view);
    }

    @Override // defpackage.a35
    public String c0(String str) {
        String strC0 = super.c0(str);
        for (int i = 0; i < this.I.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strC0);
            sb.append("\n");
            sb.append(((a35) this.I.get(i)).c0(str + "  "));
            strC0 = sb.toString();
        }
        return strC0;
    }

    @Override // defpackage.a35
    public void cancel() {
        super.cancel();
        int size = this.I.size();
        for (int i = 0; i < size; i++) {
            ((a35) this.I.get(i)).cancel();
        }
    }

    @Override // defpackage.a35
    public /* bridge */ /* synthetic */ Object clone() {
        return l();
    }

    public h35 d0(a35$f a35_f) {
        return (h35) super.a(a35_f);
    }

    public h35 e0(View view) {
        for (int i = 0; i < this.I.size(); i++) {
            ((a35) this.I.get(i)).b(view);
        }
        return (h35) super.b(view);
    }

    @Override // defpackage.a35
    public void f(j35 j35Var) {
        if (F(j35Var.b)) {
            ArrayList arrayList = this.I;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a35 a35Var = (a35) obj;
                if (a35Var.F(j35Var.b)) {
                    a35Var.f(j35Var);
                    j35Var.c.add(a35Var);
                }
            }
        }
    }

    public h35 f0(a35 a35Var) {
        g0(a35Var);
        long j = this.c;
        if (j >= 0) {
            a35Var.V(j);
        }
        if ((this.M & 1) != 0) {
            a35Var.X(r());
        }
        if ((this.M & 2) != 0) {
            v();
            a35Var.Z(null);
        }
        if ((this.M & 4) != 0) {
            a35Var.Y(u());
        }
        if ((this.M & 8) != 0) {
            a35Var.W(q());
        }
        return this;
    }

    public final void g0(a35 a35Var) {
        this.I.add(a35Var);
        a35Var.r = this;
    }

    @Override // defpackage.a35
    public void h(j35 j35Var) {
        super.h(j35Var);
        int size = this.I.size();
        for (int i = 0; i < size; i++) {
            ((a35) this.I.get(i)).h(j35Var);
        }
    }

    public a35 h0(int i) {
        if (i < 0 || i >= this.I.size()) {
            return null;
        }
        return (a35) this.I.get(i);
    }

    @Override // defpackage.a35
    public void i(j35 j35Var) {
        if (F(j35Var.b)) {
            ArrayList arrayList = this.I;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a35 a35Var = (a35) obj;
                if (a35Var.F(j35Var.b)) {
                    a35Var.i(j35Var);
                    j35Var.c.add(a35Var);
                }
            }
        }
    }

    public int i0() {
        return this.I.size();
    }

    public h35 j0(a35$f a35_f) {
        return (h35) super.O(a35_f);
    }

    public h35 k0(View view) {
        for (int i = 0; i < this.I.size(); i++) {
            ((a35) this.I.get(i)).P(view);
        }
        return (h35) super.P(view);
    }

    @Override // defpackage.a35
    public a35 l() {
        h35 h35Var = (h35) super.l();
        h35Var.I = new ArrayList();
        int size = this.I.size();
        for (int i = 0; i < size; i++) {
            h35Var.g0(((a35) this.I.get(i)).l());
        }
        return h35Var;
    }

    public h35 l0(long j) {
        ArrayList arrayList;
        super.V(j);
        if (this.c >= 0 && (arrayList = this.I) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((a35) this.I.get(i)).V(j);
            }
        }
        return this;
    }

    public h35 m0(TimeInterpolator timeInterpolator) {
        this.M |= 1;
        ArrayList arrayList = this.I;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((a35) this.I.get(i)).X(timeInterpolator);
            }
        }
        return (h35) super.X(timeInterpolator);
    }

    @Override // defpackage.a35
    public void n(ViewGroup viewGroup, k35 k35Var, k35 k35Var2, ArrayList arrayList, ArrayList arrayList2) {
        long jX = x();
        int size = this.I.size();
        for (int i = 0; i < size; i++) {
            a35 a35Var = (a35) this.I.get(i);
            if (jX > 0 && (this.J || i == 0)) {
                long jX2 = a35Var.x();
                if (jX2 > 0) {
                    a35Var.a0(jX2 + jX);
                } else {
                    a35Var.a0(jX);
                }
            }
            a35Var.n(viewGroup, k35Var, k35Var2, arrayList, arrayList2);
        }
    }

    public h35 n0(int i) {
        if (i == 0) {
            this.J = true;
            return this;
        }
        if (i == 1) {
            this.J = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
    }

    public h35 o0(long j) {
        return (h35) super.a0(j);
    }

    public final void p0() {
        h35$b h35_b = new h35$b(this);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((a35) obj).a(h35_b);
        }
        this.K = this.I.size();
    }
}
