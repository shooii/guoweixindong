package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pz4 {
    public long a;
    public long b;
    public long c;
    public final ThreadLocal d = new ThreadLocal();

    public pz4(long j) {
        i(j);
    }

    public static long h(long j) {
        return f85.Y0(j, 1000000L, 90000L);
    }

    public static long j(long j) {
        return f85.Y0(j, 90000L, 1000000L);
    }

    public synchronized long a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!g()) {
                long jLongValue = this.a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) fw3.n((Long) this.d.get())).longValue();
                }
                this.b = jLongValue - j;
                notifyAll();
            }
            this.c = j;
            return j + this.b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j2 = this.c;
            if (j2 != -9223372036854775807L) {
                long j3 = j(j2);
                long j4 = (4294967296L + j3) / 8589934592L;
                long j5 = ((j4 - 1) * 8589934592L) + j;
                j += j4 * 8589934592L;
                if (Math.abs(j5 - j3) < Math.abs(j - j3)) {
                    j = j5;
                }
            }
            return a(h(j));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long c(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j2 = this.c;
            if (j2 != -9223372036854775807L) {
                long j3 = j(j2);
                long j4 = j3 / 8589934592L;
                long j5 = (j4 * 8589934592L) + j;
                j += (j4 + 1) * 8589934592L;
                if (j5 >= j3) {
                    j = j5;
                }
            }
            return a(h(j));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long d() {
        long j;
        j = this.a;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            j = -9223372036854775807L;
        }
        return j;
    }

    public synchronized long e() {
        long j;
        try {
            j = this.c;
        } catch (Throwable th) {
            throw th;
        }
        return j != -9223372036854775807L ? j + this.b : d();
    }

    public synchronized long f() {
        return this.b;
    }

    public synchronized boolean g() {
        return this.b != -9223372036854775807L;
    }

    public synchronized void i(long j) {
        this.a = j;
        this.b = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.c = -9223372036854775807L;
    }
}
