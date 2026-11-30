package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.huawei.hms.api.HuaweiApiClientImpl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class oh4 extends gy1 implements mt5 {
    public static final /* synthetic */ int M = 0;
    public final boolean I;
    public final cc0 J;
    public final Bundle K;
    public final Integer L;

    public oh4(Context context, Looper looper, boolean z, cc0 cc0Var, Bundle bundle, my1$a my1_a, my1$b my1_b) {
        super(context, looper, 44, cc0Var, my1_a, my1_b);
        this.I = true;
        this.J = cc0Var;
        this.K = bundle;
        this.L = cc0Var.g();
    }

    public static Bundle g0(cc0 cc0Var) {
        cc0Var.f();
        Integer numG = cc0Var.g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", cc0Var.a());
        if (numG != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numG.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // defpackage.xn
    public final String A() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // defpackage.xn
    public final String B() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // defpackage.mt5
    public final void c(nt5 nt5Var) {
        ew3.l(nt5Var, "Expecting a valid ISignInCallbacks");
        try {
            Account accountB = this.J.b();
            ((st5) z()).B(new du5(1, new av5(accountB, ((Integer) ew3.k(this.L)).intValue(), HuaweiApiClientImpl.DEFAULT_ACCOUNT.equals(accountB.name) ? um4.a(u()).b() : null)), nt5Var);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                nt5Var.c(new gu5(1, new hi0(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // defpackage.xn, defpackage.pa$f
    public final boolean f() {
        return this.I;
    }

    @Override // defpackage.mt5
    public final void g() {
        j(new xn$d(this));
    }

    @Override // defpackage.xn, defpackage.pa$f
    public final int k() {
        return 12451000;
    }

    @Override // defpackage.xn
    public final /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof st5 ? (st5) iInterfaceQueryLocalInterface : new st5(iBinder);
    }

    @Override // defpackage.xn
    public final Bundle w() {
        if (!u().getPackageName().equals(this.J.d())) {
            this.K.putString("com.google.android.gms.signin.internal.realClientPackageName", this.J.d());
        }
        return this.K;
    }
}
