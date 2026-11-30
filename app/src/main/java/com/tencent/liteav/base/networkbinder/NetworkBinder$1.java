package com.tencent.liteav.base.networkbinder;

import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NetworkBinder$1 implements Runnable {
    final /* synthetic */ NetworkBinder a;

    public NetworkBinder$1(NetworkBinder networkBinder) {
        this.a = networkBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (NetworkBinder.access$000(this.a)) {
            try {
                if (NetworkBinder.access$100(this.a) && NetworkBinder.access$200(this.a)) {
                    NetworkBinder.access$400(NetworkBinder.access$300(this.a), "", false);
                    LiteavLog.e("NetworkBinder", "[BindSocket]:activate network timeout");
                    NetworkBinder.access$102(this.a, false);
                    NetworkBinder.access$502(this.a, false);
                    NetworkBinder.access$600(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
