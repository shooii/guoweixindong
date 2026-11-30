package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface$OnCancelListener;
import android.content.DialogInterface$OnDismissListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l11 extends ws1 implements DialogInterface$OnCancelListener, DialogInterface$OnDismissListener {
    public Handler f0;
    public boolean o0;
    public Dialog q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public Runnable g0 = new l11$a(this);
    public DialogInterface$OnCancelListener h0 = new l11$b(this);
    public DialogInterface$OnDismissListener i0 = new l11$c(this);
    public int j0 = 0;
    public int k0 = 0;
    public boolean l0 = true;
    public boolean m0 = true;
    public int n0 = -1;
    public aj3 p0 = new l11$d(this);
    public boolean u0 = false;

    public static /* synthetic */ Dialog O1(l11 l11Var) {
        return l11Var.q0;
    }

    public static /* synthetic */ DialogInterface$OnDismissListener P1(l11 l11Var) {
        return l11Var.i0;
    }

    public static /* synthetic */ boolean Q1(l11 l11Var) {
        return l11Var.m0;
    }

    @Override // defpackage.ws1
    public void A0() {
        super.A0();
        Dialog dialog = this.q0;
        if (dialog != null) {
            this.r0 = true;
            dialog.setOnDismissListener(null);
            this.q0.dismiss();
            if (!this.s0) {
                onDismiss(this.q0);
            }
            this.q0 = null;
            this.u0 = false;
        }
    }

    @Override // defpackage.ws1
    public void B0() {
        super.B0();
        if (!this.t0 && !this.s0) {
            this.s0 = true;
        }
        a0().m(this.p0);
    }

    @Override // defpackage.ws1
    public LayoutInflater C0(Bundle bundle) {
        LayoutInflater layoutInflaterC0 = super.C0(bundle);
        if (this.m0 && !this.o0) {
            W1(bundle);
            if (qt1.G0(2)) {
                toString();
            }
            Dialog dialog = this.q0;
            if (dialog != null) {
                return layoutInflaterC0.cloneInContext(dialog.getContext());
            }
        } else if (qt1.G0(2)) {
            new StringBuilder("getting layout inflater for DialogFragment ").append(this);
        }
        return layoutInflaterC0;
    }

    @Override // defpackage.ws1
    public void P0(Bundle bundle) {
        super.P0(bundle);
        Dialog dialog = this.q0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.j0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.k0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.l0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.m0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.n0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // defpackage.ws1
    public void Q0() {
        super.Q0();
        Dialog dialog = this.q0;
        if (dialog != null) {
            this.r0 = false;
            dialog.show();
            View decorView = this.q0.getWindow().getDecorView();
            gc5.a(decorView, this);
            jc5.a(decorView, this);
            ic5.a(decorView, this);
        }
    }

    @Override // defpackage.ws1
    public void R0() {
        super.R0();
        Dialog dialog = this.q0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public final void R1(boolean z, boolean z2, boolean z3) {
        if (this.s0) {
            return;
        }
        this.s0 = true;
        this.t0 = false;
        Dialog dialog = this.q0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.q0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.f0.getLooper()) {
                    onDismiss(this.q0);
                } else {
                    this.f0.post(this.g0);
                }
            }
        }
        this.r0 = true;
        if (this.n0 >= 0) {
            if (z3) {
                K().V0(this.n0, 1);
            } else {
                K().T0(this.n0, 1, z);
            }
            this.n0 = -1;
            return;
        }
        du1 du1VarM = K().m();
        du1VarM.r(true);
        du1VarM.o(this);
        if (z3) {
            du1VarM.i();
        } else if (z) {
            du1VarM.h();
        } else {
            du1VarM.g();
        }
    }

    public int S1() {
        return this.k0;
    }

    @Override // defpackage.ws1
    public void T0(Bundle bundle) {
        Bundle bundle2;
        super.T0(bundle);
        if (this.q0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.q0.onRestoreInstanceState(bundle2);
    }

    public Dialog T1(Bundle bundle) {
        if (qt1.G0(3)) {
            toString();
        }
        return new gh0(w1(), S1());
    }

    public View U1(int i) {
        Dialog dialog = this.q0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    public boolean V1() {
        return this.u0;
    }

    public final void W1(Bundle bundle) {
        if (this.m0 && !this.u0) {
            try {
                this.o0 = true;
                Dialog dialogT1 = T1(bundle);
                this.q0 = dialogT1;
                if (this.m0) {
                    Y1(dialogT1, this.j0);
                    Context contextV = v();
                    if (contextV instanceof Activity) {
                        this.q0.setOwnerActivity((Activity) contextV);
                    }
                    this.q0.setCancelable(this.l0);
                    this.q0.setOnCancelListener(this.h0);
                    this.q0.setOnDismissListener(this.i0);
                    this.u0 = true;
                } else {
                    this.q0 = null;
                }
            } finally {
                this.o0 = false;
            }
        }
    }

    public void X1(boolean z) {
        this.m0 = z;
    }

    public void Y1(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void Z1(qt1 qt1Var, String str) {
        this.s0 = false;
        this.t0 = true;
        du1 du1VarM = qt1Var.m();
        du1VarM.r(true);
        du1VarM.d(this, str);
        du1VarM.g();
    }

    @Override // defpackage.ws1
    public void a1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.a1(layoutInflater, viewGroup, bundle);
        if (this.I != null || this.q0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.q0.onRestoreInstanceState(bundle2);
    }

    @Override // defpackage.ws1
    public dt1 f() {
        return new l11$e(this, super.f());
    }

    @Override // defpackage.ws1
    public void n0(Bundle bundle) {
        super.n0(bundle);
    }

    @Override // android.content.DialogInterface$OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.r0) {
            return;
        }
        if (qt1.G0(3)) {
            toString();
        }
        R1(true, true, false);
    }

    @Override // defpackage.ws1
    public void q0(Context context) {
        super.q0(context);
        a0().i(this.p0);
        if (this.t0) {
            return;
        }
        this.s0 = false;
    }

    @Override // defpackage.ws1
    public void t0(Bundle bundle) {
        super.t0(bundle);
        this.f0 = new Handler();
        this.m0 = this.y == 0;
        if (bundle != null) {
            this.j0 = bundle.getInt("android:style", 0);
            this.k0 = bundle.getInt("android:theme", 0);
            this.l0 = bundle.getBoolean("android:cancelable", true);
            this.m0 = bundle.getBoolean("android:showsDialog", this.m0);
            this.n0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
