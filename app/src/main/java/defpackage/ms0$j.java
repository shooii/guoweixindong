package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ms0$j {
    public Exception a;
    public long b = -9223372036854775807L;
    public long c = -9223372036854775807L;

    public void a() {
        this.a = null;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
    }

    public boolean b() {
        if (this.a == null) {
            return false;
        }
        return ms0.N() || SystemClock.elapsedRealtime() < this.c;
    }

    public void c(Exception exc) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.a == null) {
            this.a = exc;
        }
        if (this.b == -9223372036854775807L && !ms0.N()) {
            this.b = 200 + jElapsedRealtime;
        }
        long j = this.b;
        if (j == -9223372036854775807L || jElapsedRealtime < j) {
            this.c = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = this.a;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = this.a;
        a();
        throw exc3;
    }
}
