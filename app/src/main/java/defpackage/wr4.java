package defpackage;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wr4 extends ws1 {
    public final t2 f0;
    public final a64 g0;
    public final Set h0;
    public wr4 i0;
    public x54 j0;
    public ws1 k0;

    public wr4(t2 t2Var) {
        this.g0 = new wr4$a(this);
        this.h0 = new HashSet();
        this.f0 = t2Var;
    }

    public static qt1 T1(ws1 ws1Var) {
        while (ws1Var.J() != null) {
            ws1Var = ws1Var.J();
        }
        return ws1Var.D();
    }

    @Override // defpackage.ws1
    public void B0() {
        super.B0();
        this.k0 = null;
        Y1();
    }

    public final void O1(wr4 wr4Var) {
        this.h0.add(wr4Var);
    }

    public Set P1() {
        wr4 wr4Var = this.i0;
        if (wr4Var == null) {
            return Collections.EMPTY_SET;
        }
        if (equals(wr4Var)) {
            return Collections.unmodifiableSet(this.h0);
        }
        HashSet hashSet = new HashSet();
        for (wr4 wr4Var2 : this.i0.P1()) {
            if (U1(wr4Var2.R1())) {
                hashSet.add(wr4Var2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // defpackage.ws1
    public void Q0() {
        super.Q0();
        this.f0.d();
    }

    public t2 Q1() {
        return this.f0;
    }

    @Override // defpackage.ws1
    public void R0() {
        super.R0();
        this.f0.e();
    }

    public final ws1 R1() {
        ws1 ws1VarJ = J();
        return ws1VarJ != null ? ws1VarJ : this.k0;
    }

    public x54 S1() {
        return this.j0;
    }

    public final boolean U1(ws1 ws1Var) {
        ws1 ws1VarR1 = R1();
        while (true) {
            ws1 ws1VarJ = ws1Var.J();
            if (ws1VarJ == null) {
                return false;
            }
            if (ws1VarJ.equals(ws1VarR1)) {
                return true;
            }
            ws1Var = ws1Var.J();
        }
    }

    public final void V1(Context context, qt1 qt1Var) {
        Y1();
        wr4 wr4VarL = a.c(context).k().l(qt1Var);
        this.i0 = wr4VarL;
        if (equals(wr4VarL)) {
            return;
        }
        this.i0.O1(this);
    }

    public final void W1(wr4 wr4Var) {
        this.h0.remove(wr4Var);
    }

    public void X1(ws1 ws1Var) {
        qt1 qt1VarT1;
        this.k0 = ws1Var;
        if (ws1Var == null || ws1Var.v() == null || (qt1VarT1 = T1(ws1Var)) == null) {
            return;
        }
        V1(ws1Var.v(), qt1VarT1);
    }

    public final void Y1() {
        wr4 wr4Var = this.i0;
        if (wr4Var != null) {
            wr4Var.W1(this);
            this.i0 = null;
        }
    }

    @Override // defpackage.ws1
    public void q0(Context context) {
        super.q0(context);
        qt1 qt1VarT1 = T1(this);
        if (qt1VarT1 == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                V1(v(), qt1VarT1);
            } catch (IllegalStateException e) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e);
                }
            }
        }
    }

    @Override // defpackage.ws1
    public String toString() {
        return super.toString() + "{parent=" + R1() + "}";
    }

    @Override // defpackage.ws1
    public void y0() {
        super.y0();
        this.f0.c();
        Y1();
    }

    public wr4() {
        this(new t2());
    }
}
