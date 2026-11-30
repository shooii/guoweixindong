package com.tencent.bugly.proguard;

import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ac$1 extends Thread {
    final /* synthetic */ ac a;

    public ac$1(ac acVar) {
        this.a = acVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            Map<String, byte[]> mapA = w.a().a(ac.a, (v) null);
            if (mapA != null) {
                byte[] bArr = mapA.get("device");
                byte[] bArr2 = mapA.get("gateway");
                if (bArr != null) {
                    aa.a(ac.a(this.a)).d(new String(bArr));
                }
                if (bArr2 != null) {
                    aa.a(ac.a(this.a)).c(new String(bArr2));
                }
            }
            ac.a(this.a, ac.d());
            if (ac.b(this.a) != null) {
                if (ap.b(ac.e()) || !ap.d(ac.e())) {
                    ac.b(this.a).q = StrategyBean.a;
                    ac.b(this.a).r = StrategyBean.b;
                } else {
                    ac.b(this.a).q = ac.e();
                    ac.b(this.a).r = ac.e();
                }
            }
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
        }
        ac acVar = this.a;
        acVar.a(ac.b(acVar), false);
    }
}
