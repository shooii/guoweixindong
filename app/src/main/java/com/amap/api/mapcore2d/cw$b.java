package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cw$b {
    protected boolean a;
    private int b;
    private final boolean c;
    private boolean d;

    private cw$b() {
        this.b = 0;
        this.a = true;
        this.c = true;
        this.d = false;
    }

    private int b() {
        int i = this.b;
        if (i <= 0) {
            return 28;
        }
        return i;
    }

    private boolean c() {
        return b() >= 28;
    }

    private boolean d() {
        return true;
    }

    private boolean e() {
        return d() && (!this.a || c());
    }

    public void a(Context context) {
        if (context != null && this.b <= 0) {
            this.b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
        }
    }

    public void b(boolean z) {
        this.d = z;
    }

    public /* synthetic */ cw$b(cw$1 cw_1) {
        this();
    }

    public void a(boolean z) {
        this.a = z;
    }

    public boolean a() {
        return this.d || e();
    }
}
