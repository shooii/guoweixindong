package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CancellationTokenSource {
    public c impl = new c();

    public void cancel() {
        this.impl.a();
    }

    public CancellationToken getToken() {
        return this.impl;
    }
}
