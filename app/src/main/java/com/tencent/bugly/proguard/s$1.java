package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.BuglyStrategy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class s$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ BuglyStrategy b;

    public s$1(Context context, BuglyStrategy buglyStrategy) {
        this.a = context;
        this.b = buglyStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.b(this.a, this.b);
    }
}
