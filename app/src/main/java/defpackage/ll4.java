package defpackage;

import net.bitdynamic.bitdynamicapp.view.SplashActivity;
import net.bitdynamic.bitdynamicapp.view.SplashActivity$d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ll4 implements Runnable {
    public final /* synthetic */ SplashActivity a;
    public final /* synthetic */ SplashActivity$d b;

    public /* synthetic */ ll4(SplashActivity splashActivity, SplashActivity$d splashActivity$d) {
        this.a = splashActivity;
        this.b = splashActivity$d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplashActivity.w0(this.a, this.b);
    }
}
