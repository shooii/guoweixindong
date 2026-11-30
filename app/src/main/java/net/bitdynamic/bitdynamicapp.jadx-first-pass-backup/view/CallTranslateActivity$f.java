package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zo3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallTranslateActivity$f implements Runnable {
    public final /* synthetic */ CallTranslateActivity a;

    public CallTranslateActivity$f(CallTranslateActivity callTranslateActivity) {
        this.a = callTranslateActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            CallTranslateActivity.x1(this.a).setUsedTranslateDuration(CallTranslateActivity.w1(this.a) + CallTranslateActivity.y1(this.a));
            zo3.n(CallTranslateActivity.x1(this.a));
            CallTranslateActivity.v1(this.a).postDelayed(this, 5000L);
        } catch (Exception e) {
            e.printStackTrace();
            CallTranslateActivity.v1(this.a).postDelayed(this, 5000L);
        }
    }
}
