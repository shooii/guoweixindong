package androidx.room;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$b {
    public final long[] a;
    public final boolean[] b;
    public final int[] c;
    public boolean d;

    public c$b(int i) {
        long[] jArr = new long[i];
        this.a = jArr;
        boolean[] zArr = new boolean[i];
        this.b = zArr;
        this.c = new int[i];
        Arrays.fill(jArr, 0L);
        Arrays.fill(zArr, false);
    }

    public int[] a() {
        synchronized (this) {
            try {
                if (!this.d) {
                    return null;
                }
                int length = this.a.length;
                for (int i = 0; i < length; i++) {
                    boolean z = this.a[i] > 0;
                    boolean[] zArr = this.b;
                    boolean z2 = zArr[i];
                    int[] iArr = this.c;
                    if (z != z2) {
                        iArr[i] = z ? 1 : 2;
                    } else {
                        iArr[i] = 0;
                    }
                    zArr[i] = z;
                }
                this.d = false;
                return (int[]) this.c.clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b(int... iArr) {
        boolean z;
        synchronized (this) {
            try {
                z = false;
                for (int i : iArr) {
                    long[] jArr = this.a;
                    long j = jArr[i];
                    jArr[i] = 1 + j;
                    if (j == 0) {
                        z = true;
                        this.d = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public boolean c(int... iArr) {
        boolean z;
        synchronized (this) {
            try {
                z = false;
                for (int i : iArr) {
                    long[] jArr = this.a;
                    long j = jArr[i];
                    jArr[i] = j - 1;
                    if (j == 1) {
                        z = true;
                        this.d = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public void d() {
        synchronized (this) {
            Arrays.fill(this.b, false);
            this.d = true;
        }
    }
}
