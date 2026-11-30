package com.tencent.bugly.crashreport.crash.anr;

import com.tencent.bugly.proguard.al;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TraceFileHelper$1 implements TraceFileHelper$b {
    final /* synthetic */ TraceFileHelper$a a;
    final /* synthetic */ String b;
    final /* synthetic */ boolean c;

    public TraceFileHelper$1(TraceFileHelper$a traceFileHelper$a, String str, boolean z) {
        this.a = traceFileHelper$a;
        this.b = str;
        this.c = z;
    }

    @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$b
    public final boolean a(String str, int i, String str2, String str3) {
        al.c("new thread %s", str);
        TraceFileHelper$a traceFileHelper$a = this.a;
        if (traceFileHelper$a.a > 0 && traceFileHelper$a.c > 0 && traceFileHelper$a.b != null) {
            if (traceFileHelper$a.d == null) {
                traceFileHelper$a.d = new HashMap();
            }
            this.a.d.put(str, new String[]{str2, str3, String.valueOf(i)});
        }
        return true;
    }

    @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$b
    public final boolean a(long j, long j2, String str) {
        al.c("new process %s", str);
        if (!str.equals(this.b)) {
            return true;
        }
        TraceFileHelper$a traceFileHelper$a = this.a;
        traceFileHelper$a.a = j;
        traceFileHelper$a.b = str;
        traceFileHelper$a.c = j2;
        return this.c;
    }

    @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$b
    public final boolean a(long j) {
        al.c("process end %d", Long.valueOf(j));
        TraceFileHelper$a traceFileHelper$a = this.a;
        return traceFileHelper$a.a <= 0 || traceFileHelper$a.c <= 0 || traceFileHelper$a.b == null;
    }
}
