package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class x34$b implements e34$b {
    public final /* synthetic */ x34 a;

    public x34$b(x34 x34Var) {
        this.a = x34Var;
    }

    public static /* synthetic */ void c(x34$b x34_b) {
        x34_b.d();
    }

    @Override // defpackage.e34$b
    public void a(String str, String str2) {
        x34.g(this.a).f();
        x34.f(this.a).runOnUiThread(new y34(this));
    }

    @Override // defpackage.e34$b
    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        x34.j(this.a, str.trim(), str2);
    }

    public final /* synthetic */ void d() {
        x34.g(this.a).g();
    }
}
