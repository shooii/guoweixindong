package com.huawei.hms.framework.network.grs.h;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$a {
    private final long a;
    private final long b;

    public d$a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public boolean a() {
        return SystemClock.elapsedRealtime() - this.b <= this.a;
    }
}
