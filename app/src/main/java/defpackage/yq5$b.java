package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class yq5$b {
    public int a;
    public boolean b;
    public final boolean c;
    public boolean d;

    public yq5$b() {
        this.a = 0;
        this.b = true;
        this.c = true;
        this.d = false;
    }

    public final void a(Context context) {
        if (context != null && this.a <= 0) {
            this.a = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
        }
    }

    public final void b(boolean z) {
        this.b = z;
    }

    public final boolean c() {
        if (this.d || !this.b) {
            return true;
        }
        int i = this.a;
        if (i <= 0) {
            i = 28;
        }
        return i >= 28;
    }

    public /* synthetic */ yq5$b(byte b) {
        this();
    }
}
