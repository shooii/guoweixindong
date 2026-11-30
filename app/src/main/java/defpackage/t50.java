package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t50 implements d84$b {
    public final int a;
    public final int b;
    public final long c;
    public final Throwable d;

    public t50(long j, int i, Throwable th) {
        this.c = SystemClock.elapsedRealtime() - j;
        this.b = i;
        if (th instanceof t60$b) {
            this.a = 2;
            this.d = th;
            return;
        }
        if (!(th instanceof c92)) {
            this.a = 0;
            this.d = th;
            return;
        }
        Throwable cause = th.getCause();
        th = cause != null ? cause : th;
        this.d = th;
        if (th instanceof l60) {
            this.a = 2;
        } else if (th instanceof IllegalArgumentException) {
            this.a = 1;
        } else {
            this.a = 0;
        }
    }

    @Override // defpackage.d84$b
    public Throwable a() {
        return this.d;
    }

    @Override // defpackage.d84$b
    public long b() {
        return this.c;
    }

    @Override // defpackage.d84$b
    public int getStatus() {
        return this.a;
    }
}
