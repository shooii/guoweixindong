package defpackage;

import net.bitdynamic.bitdynamicapp.view.SplashActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class nl4 implements Runnable {
    public final /* synthetic */ SplashActivity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ nl4(SplashActivity splashActivity, String str, String str2) {
        this.a = splashActivity;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplashActivity.y0(this.a, this.b, this.c);
    }
}
