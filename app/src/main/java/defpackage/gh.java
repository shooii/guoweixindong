package defpackage;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gh {
    public final gh$a a;
    public final int b;
    public final xh$a c;
    public int d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;

    public gh(AudioTrack audioTrack, xh$a xh_a) {
        this.a = new gh$a(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = xh_a;
        j();
    }

    public final void a(long j, float f, long j2) {
        long jC = this.a.c();
        long jB = b(j, f);
        if (Math.abs(jC - j) > 5000000) {
            this.c.d(this.a.b(), jC, j, j2);
            k(4);
        } else if (Math.abs(jB - j2) > 5000000) {
            this.c.c(this.a.b(), jC, j, j2);
            k(4);
        } else if (this.d == 4) {
            j();
        }
    }

    public final long b(long j, float f) {
        return c(this.a.b(), this.a.c(), j, f);
    }

    public final long c(long j, long j2, long j3, float f) {
        return f85.X0(j, this.b) + f85.d0(j3 - j2, f);
    }

    public void d() {
        this.a.a();
    }

    public long e(long j, float f) {
        return b(j, f);
    }

    public boolean f() {
        return this.d == 2;
    }

    public final boolean g(long j, float f) {
        long jB = this.a.b();
        long j2 = this.h;
        if (jB <= j2) {
            return false;
        }
        return Math.abs(b(j, f) - c(j2, this.i, j, f)) < 1000;
    }

    public boolean h() {
        int i = this.d;
        return i == 0 || i == 1;
    }

    public void i(long j, float f, long j2, boolean z) {
        if (z || j - this.g >= this.f) {
            this.g = j;
            boolean zD = this.a.d();
            if (zD) {
                a(j, f, j2);
            }
            int i = this.d;
            if (i == 0) {
                if (!zD) {
                    if (j - this.e > 500000) {
                        k(3);
                        return;
                    }
                    return;
                } else {
                    if (this.a.c() >= this.e) {
                        this.h = this.a.b();
                        this.i = this.a.c();
                        k(1);
                        return;
                    }
                    return;
                }
            }
            if (i == 1) {
                if (!zD) {
                    j();
                    return;
                }
                if (g(j, f)) {
                    k(2);
                    return;
                } else if (j - this.e > 2000000) {
                    k(3);
                    return;
                } else {
                    this.h = this.a.b();
                    this.i = this.a.c();
                    return;
                }
            }
            if (i == 2) {
                if (zD) {
                    return;
                }
                j();
            } else if (i != 3) {
                if (i == 4) {
                    return;
                }
                mq5.a();
            } else if (zD) {
                j();
            }
        }
    }

    public void j() {
        k(0);
    }

    public final void k(int i) {
        this.d = i;
        if (i == 0) {
            this.g = 0L;
            this.h = -1L;
            this.i = -9223372036854775807L;
            this.e = System.nanoTime() / 1000;
            this.f = 10000L;
            return;
        }
        if (i == 1) {
            this.f = 10000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.f = 10000000L;
        } else if (i == 4) {
            this.f = 500000L;
        } else {
            mq5.a();
        }
    }
}
