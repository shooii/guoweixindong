package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zo3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallInitActivity$c implements Runnable {
    public final /* synthetic */ CallInitActivity a;

    public CallInitActivity$c(CallInitActivity callInitActivity) {
        this.a = callInitActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            CallInitActivity.d1(this.a).setUsedTranslateDuration(CallInitActivity.a1(this.a) + CallInitActivity.f1(this.a));
            int iY0 = CallInitActivity.Y0(this.a);
            CallInitActivity callInitActivity = this.a;
            if (iY0 == 1) {
                zo3.o(CallInitActivity.d1(callInitActivity));
            } else {
                zo3.m(CallInitActivity.d1(callInitActivity));
            }
            this.a.g0.postDelayed(this, 5000L);
        } catch (Exception e) {
            e.printStackTrace();
            this.a.g0.postDelayed(this, 5000L);
        }
    }
}
