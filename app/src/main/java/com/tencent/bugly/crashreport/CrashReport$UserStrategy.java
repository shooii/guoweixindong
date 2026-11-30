package com.tencent.bugly.crashreport;

import android.content.Context;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.BuglyStrategy$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CrashReport$UserStrategy extends BuglyStrategy {
    CrashReport$CrashHandleCallback c;

    public CrashReport$UserStrategy(Context context) {
    }

    @Override // com.tencent.bugly.BuglyStrategy
    public synchronized int getCallBackType() {
        return this.a;
    }

    @Override // com.tencent.bugly.BuglyStrategy
    public synchronized boolean getCloseErrorCallback() {
        return this.b;
    }

    @Override // com.tencent.bugly.BuglyStrategy
    public synchronized CrashReport$CrashHandleCallback getCrashHandleCallback() {
        return this.c;
    }

    @Override // com.tencent.bugly.BuglyStrategy
    public synchronized void setCallBackType(int i) {
        this.a = i;
    }

    @Override // com.tencent.bugly.BuglyStrategy
    public synchronized void setCloseErrorCallback(boolean z) {
        this.b = z;
    }

    public synchronized void setCrashHandleCallback(CrashReport$CrashHandleCallback crashReport$CrashHandleCallback) {
        this.c = crashReport$CrashHandleCallback;
    }

    @Override // com.tencent.bugly.BuglyStrategy
    public /* bridge */ /* synthetic */ BuglyStrategy$a getCrashHandleCallback() {
        return getCrashHandleCallback();
    }
}
