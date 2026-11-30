package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.view.SplashActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class hl4 implements View$OnClickListener {
    public final /* synthetic */ SplashActivity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ hl4(SplashActivity splashActivity, String str, String str2, String str3) {
        this.a = splashActivity;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        SplashActivity.z0(this.a, this.b, this.c, this.d, view);
    }
}
