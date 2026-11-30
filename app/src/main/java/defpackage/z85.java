package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class z85 implements Runnable {
    public final /* synthetic */ a95$a a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ z85(a95$a a95_a, Activity activity, String str, String str2) {
        this.a = a95_a;
        this.b = activity;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a95$a.a(this.a, this.b, this.c, this.d);
    }
}
