package defpackage;

import android.R$color;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import net.bitdynamic.bitdynamicapp.R$string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class oo extends db {
    public BroadcastReceiver D = new oo$a(this);
    public h43 E;

    public static /* synthetic */ void v0(String str) {
        r05.g(str);
    }

    public static /* synthetic */ void w0(oo ooVar, String str, String str2) {
        ooVar.B0(str, str2);
    }

    public static /* synthetic */ void x0(oo ooVar, String str) {
        ooVar.C0(str);
    }

    public boolean A0() {
        return (getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void B0(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(getString(R$string.i0));
        sb.append(str2 == null ? "" : ": ".concat(str2));
        r05.g(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void C0(String str) {
        r05.g(str + getString(R$string.D2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D0() {
        h43 h43Var = new h43(this);
        this.E = h43Var;
        h43Var.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void E0(boolean z) {
        Window window = getWindow();
        bh5.b(window, false);
        ih5 ih5VarA = bh5.a(getWindow(), window.getDecorView());
        ih5VarA.b(z);
        ih5VarA.a(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void G0(String str) {
        runOnUiThread(new mo(this, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void H0(String str) {
        runOnUiThread(new no(str));
    }

    public final void I0() {
        h43 h43Var = this.E;
        if (h43Var != null) {
            h43Var.i();
            this.E = null;
        }
    }

    public void attachBaseContext(Context context) {
        try {
            super.attachBaseContext(wm2.a(context));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        getWindow().setBackgroundDrawableResource(R$color.transparent);
        super/*bt1*/.onCreate(bundle);
        E0(!A0());
        y0();
        p11.h();
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onStart() {
        super.onStart();
        D0();
    }

    public void onStop() {
        super.onStop();
        I0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z0(String str, String str2) {
        runOnUiThread(new lo(this, str, str2));
    }

    public void F0() {
    }

    public final void y0() {
    }
}
