package defpackage;

import net.bitdynamic.bitdynamicapp.view.CallTranslateActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class mx implements Runnable {
    public final /* synthetic */ CallTranslateActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ mx(CallTranslateActivity callTranslateActivity, String str) {
        this.a = callTranslateActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CallTranslateActivity.T0(this.a, this.b);
    }
}
