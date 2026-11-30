package com.tencent.bugly.proguard;

import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper;
import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ay$1$1 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ ay$1 b;

    public ay$1$1(ay$1 ay_1, String str) {
        this.b = ay_1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ay ayVar = this.b.a;
        String str = this.a;
        if (ayVar.a(true)) {
            try {
                al.c("read trace first dump for create time!", new Object[0]);
                TraceFileHelper$a firstDumpInfo = TraceFileHelper.readFirstDumpInfo(str, false);
                long jCurrentTimeMillis = firstDumpInfo != null ? firstDumpInfo.c : -1L;
                if (jCurrentTimeMillis == -1) {
                    al.d("trace dump fail could not get time!", new Object[0]);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                if (ayVar.a(jCurrentTimeMillis)) {
                    return;
                }
                ayVar.a(jCurrentTimeMillis, str);
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                al.e("handle anr error %s", th.getClass().toString());
            }
        }
    }
}
