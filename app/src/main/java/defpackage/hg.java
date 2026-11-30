package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class hg implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ai0 b;

    public /* synthetic */ hg(Context context, ai0 ai0Var) {
        this.a = context;
        this.b = ai0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ig.a(this.a, this.b);
    }
}
