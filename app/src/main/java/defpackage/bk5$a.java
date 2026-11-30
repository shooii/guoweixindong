package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import com.umeng.commonsdk.statistics.SdkVersion;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bk5$a extends km5 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ gm5 d;

    public bk5$a(Context context, String str, gm5 gm5Var) {
        this.b = context;
        this.c = str;
        this.d = gm5Var;
    }

    @Override // defpackage.km5
    public final void a() {
        try {
            synchronized (bk5.class) {
                try {
                    hl5 hl5VarA = pl5.a(bk5.b());
                    pl5.e(this.b, hl5VarA, this.c, 1000, 4096000, SdkVersion.MINI_VERSION);
                    hl5VarA.f = this.d;
                    if (hl5VarA.g == null) {
                        hl5VarA.g = new xl5(new sl5(this.b, new bm5(), new nk5(new pk5(new qk5())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", tq5.j(this.b), wq5.N(), wq5.W(this.b), tq5.g(this.b), Build.MODEL, tq5.e(this.b), tq5.h(this.b), Build$VERSION.RELEASE));
                    }
                    hl5VarA.h = 3600000;
                    il5.a(hl5VarA);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            ak5.l(th2, "lg", "pul");
        }
    }
}
