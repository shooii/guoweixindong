package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bx$b {
    protected boolean a;
    private int b;
    private final boolean c;
    private boolean d;

    private bx$b() {
        this.b = 0;
        this.a = true;
        this.c = true;
        this.d = false;
    }

    public final boolean a() {
        if (this.d || !this.a) {
            return true;
        }
        int i = this.b;
        if (i <= 0) {
            i = 28;
        }
        return i >= 28;
    }

    public final void b(boolean z) {
        this.d = z;
    }

    public /* synthetic */ bx$b(byte b) {
        this();
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final void a(Context context) {
        if (context != null && this.b <= 0) {
            this.b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
        }
    }
}
