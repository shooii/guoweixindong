package com.huawei.hms.hatool;

import android.content.Context;
import android.os.UserManager;
import com.umeng.analytics.pro.be;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class q1 {
    private static q1 c = new q1();
    private boolean a = false;
    private Context b = q0.i();

    private q1() {
    }

    public static q1 b() {
        return c;
    }

    public boolean a() {
        boolean z = this.a;
        if (z) {
            return z;
        }
        Context context = this.b;
        if (context == null) {
            return false;
        }
        UserManager userManager = (UserManager) context.getSystemService(be.m);
        if (userManager == null) {
            this.a = false;
            return false;
        }
        boolean zIsUserUnlocked = userManager.isUserUnlocked();
        this.a = zIsUserUnlocked;
        return zIsUserUnlocked;
    }
}
