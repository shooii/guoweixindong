package com.tencent.bugly.proguard;

import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class as$6 implements ah {
    final /* synthetic */ long a;
    final /* synthetic */ List b;
    final /* synthetic */ boolean c;
    final /* synthetic */ as d;

    public as$6(as asVar, long j, List list, boolean z) {
        this.d = asVar;
        this.a = j;
        this.b = list;
        this.c = z;
    }

    @Override // com.tencent.bugly.proguard.ah
    public final void a(boolean z, String str) {
        as.a(this.b, z, System.currentTimeMillis() - this.a, this.c ? "realtime" : "cache", str);
        as.a(z, (List<CrashDetailBean>) this.b);
    }
}
