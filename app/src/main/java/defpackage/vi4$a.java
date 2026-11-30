package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vi4$a implements by1$b {
    public final /* synthetic */ Context a;
    public final /* synthetic */ vi4 b;

    public vi4$a(vi4 vi4Var, Context context) {
        this.b = vi4Var;
        this.a = context;
    }

    public ConnectivityManager a() {
        return (ConnectivityManager) this.a.getSystemService("connectivity");
    }

    @Override // defpackage.by1$b
    public /* bridge */ /* synthetic */ Object get() {
        return a();
    }
}
