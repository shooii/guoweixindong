package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class hf4$b implements e34$b {
    public final /* synthetic */ hf4 a;

    public hf4$b(hf4 hf4Var) {
        this.a = hf4Var;
    }

    public static /* synthetic */ void c(hf4$b hf4_b, di5 di5Var) {
        hf4_b.d(di5Var);
    }

    @Override // defpackage.e34$b
    public void a(String str, String str2) {
        di5 di5VarF = hf4.f(this.a);
        if (di5VarF == null) {
            return;
        }
        di5VarF.f();
        hf4.e(this.a).runOnUiThread(new if4(this, di5VarF));
    }

    @Override // defpackage.e34$b
    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || hf4.d(this.a) == null) {
            return;
        }
        if (cl4.o) {
            hf4 hf4Var = this.a;
            if (hf4Var.o != null) {
                hf4.d(hf4Var).c(str2, str.trim());
                return;
            }
        }
        hf4 hf4Var2 = this.a;
        if (hf4Var2.m == null) {
            hf4Var2.o = null;
            hf4Var2.m = new l35();
        }
        hf4.d(this.a).a(str2, str.trim());
    }

    public final /* synthetic */ void d(di5 di5Var) {
        if (di5Var == hf4.f(this.a)) {
            di5Var.g();
        }
    }
}
