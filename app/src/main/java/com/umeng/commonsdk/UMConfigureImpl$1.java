package com.umeng.commonsdk;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMConfigureImpl$1 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        try {
            if (UMConfigureImpl.a() == 0 || UMConfigureImpl.b() >= 10) {
                if (!UMConfigureImpl.c()) {
                    UMConfigureImpl.a(true);
                    UMConfigureImpl.a(UMConfigureImpl.d());
                }
                if (UMConfigureImpl.e() != null) {
                    UMConfigureImpl.e().shutdown();
                    UMConfigureImpl.a((ScheduledExecutorService) null);
                }
            }
            UMConfigureImpl.f();
        } catch (Exception unused) {
        }
    }
}
