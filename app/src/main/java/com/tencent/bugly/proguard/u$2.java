package com.tencent.bugly.proguard;

import com.huawei.hms.framework.common.BundleUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class u$2 implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ u b;

    public u$2(u uVar, int i) {
        this.b = uVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zB = u.b(this.b, this.a);
        u.c(this.b).edit().putBoolean(this.a + BundleUtil.UNDERLINE_TAG + u.a(this.b), !zB).commit();
    }
}
