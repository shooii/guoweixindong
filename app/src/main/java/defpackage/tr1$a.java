package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tr1$a implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ rr1 c;
    public final /* synthetic */ int d;

    public tr1$a(String str, Context context, rr1 rr1Var, int i) {
        this.a = str;
        this.b = context;
        this.c = rr1Var;
        this.d = i;
    }

    public tr1$e a() {
        return tr1.c(this.a, this.b, this.c, this.d);
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return a();
    }
}
