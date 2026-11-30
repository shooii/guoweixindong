package com.amap.api.location;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class UmidtokenInfo$1 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (UmidtokenInfo.a() != null) {
                UmidtokenInfo.a().onDestroy();
            }
        } catch (Throwable th) {
            xp5.h(th, "UmidListener", "postDelayed");
        }
    }
}
