package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import defpackage.g85;
import defpackage.xg4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BleServices$c implements Runnable {
    public final /* synthetic */ BleServices a;

    public BleServices$c(BleServices bleServices) {
        this.a = bleServices;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (BleServices.s(this.a) != null && BleServices.s(this.a).isPlaying()) {
            try {
                long jV = BleServices.s(this.a).V();
                long duration = BleServices.s(this.a).getDuration();
                if (duration > 0) {
                    xg4.f().U(g85.g((int) (jV / 1000)) + " / " + g85.g((int) (duration / 1000)));
                }
                Integer num = (Integer) xg4.f().v().e();
                if (num != null) {
                    if (num.intValue() <= 0) {
                        BleServices.t(this.a).removeCallbacks(BleServices.u(this.a));
                        BleServices.w(this.a);
                        xg4.f().W(-1);
                        xg4.f().T(null);
                    } else {
                        xg4.f().T(Integer.valueOf(num.intValue() - 200));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        BleServices.t(this.a).postDelayed(this, 200L);
    }
}
