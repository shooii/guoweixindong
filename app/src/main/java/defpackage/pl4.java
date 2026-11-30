package defpackage;

import net.bitdynamic.bitdynamicapp.view.SplashActivity$c;
import net.bitdynamic.bitdynamicapp.view.SplashActivity$d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class pl4 implements Runnable {
    public final /* synthetic */ SplashActivity$c a;
    public final /* synthetic */ SplashActivity$d b;

    public /* synthetic */ pl4(SplashActivity$c splashActivity$c, SplashActivity$d splashActivity$d) {
        this.a = splashActivity$c;
        this.b = splashActivity$d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplashActivity$c.a(this.a, this.b);
    }
}
