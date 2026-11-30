package defpackage;

import okhttp3.CacheControl;
import okhttp3.Call$Factory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cl3$b implements pn0$a {
    public final i42 a = new i42();
    public final Call$Factory b;
    public String c;
    public s25 d;
    public CacheControl e;
    public jw3 f;

    public cl3$b(Call$Factory call$Factory) {
        this.b = call$Factory;
    }

    @Override // defpackage.pn0$a
    public /* bridge */ /* synthetic */ pn0 a() {
        return b();
    }

    public cl3 b() {
        cl3 cl3Var = new cl3(this.b, this.c, this.e, this.a, this.f, null);
        s25 s25Var = this.d;
        if (s25Var != null) {
            cl3Var.i(s25Var);
        }
        return cl3Var;
    }
}
