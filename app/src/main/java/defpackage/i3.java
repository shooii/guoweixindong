package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i3 {
    public static final i3 g = new i3(null, new i3$a[0], 0, -9223372036854775807L, 0);
    public static final i3$a h = new i3$a(0).i(0);
    public static final String i = f85.A0(1);
    public static final String j = f85.A0(2);
    public static final String k = f85.A0(3);
    public static final String l = f85.A0(4);
    public final Object a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;
    public final i3$a[] f;

    public i3(Object obj, i3$a[] i3_aArr, long j2, long j3, int i2) {
        this.a = obj;
        this.c = j2;
        this.d = j3;
        this.b = i3_aArr.length + i2;
        this.f = i3_aArr;
        this.e = i2;
    }

    public i3$a a(int i2) {
        int i3 = this.e;
        return i2 < i3 ? h : this.f[i2 - i3];
    }

    public int b(long j2, long j3) {
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i2 = this.e;
            while (i2 < this.b && ((a(i2).a != Long.MIN_VALUE && a(i2).a <= j2) || !a(i2).h())) {
                i2++;
            }
            if (i2 < this.b && (j3 == -9223372036854775807L || a(i2).a <= j3)) {
                return i2;
            }
        }
        return -1;
    }

    public int c(long j2, long j3) {
        i3 i3Var;
        int i2 = this.b - 1;
        int i3 = i2 - (d(i2) ? 1 : 0);
        while (true) {
            i3Var = this;
            if (i3 < 0) {
                break;
            }
            long j4 = j2;
            long j5 = j3;
            if (!i3Var.e(j4, j5, i3)) {
                break;
            }
            i3--;
            this = i3Var;
            j2 = j4;
            j3 = j5;
        }
        if (i3 < 0 || !i3Var.a(i3).f()) {
            return -1;
        }
        return i3;
    }

    public boolean d(int i2) {
        return i2 == this.b - 1 && a(i2).g();
    }

    public final boolean e(long j2, long j3, int i2) {
        if (j2 == Long.MIN_VALUE) {
            return false;
        }
        i3$a i3_aA = a(i2);
        long j4 = i3_aA.a;
        if (j4 == Long.MIN_VALUE) {
            return j3 == -9223372036854775807L || i3_aA.g() || j2 < j3;
        }
        return j2 < j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i3.class == obj.getClass()) {
            i3 i3Var = (i3) obj;
            if (Objects.equals(this.a, i3Var.a) && this.b == i3Var.b && this.c == i3Var.c && this.d == i3Var.d && this.e == i3Var.e && Arrays.equals(this.f, i3Var.f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i2 = this.b * 31;
        Object obj = this.a;
        return ((((((((i2 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + this.e) * 31) + Arrays.hashCode(this.f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=");
        sb.append(this.a);
        sb.append(", adResumePositionUs=");
        sb.append(this.c);
        sb.append(", adGroups=[");
        for (int i2 = 0; i2 < this.f.length; i2++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f[i2].a);
            sb.append(", ads=[");
            for (int i3 = 0; i3 < this.f[i2].f.length; i3++) {
                sb.append("ad(state=");
                int i4 = this.f[i2].f[i3];
                if (i4 == 0) {
                    sb.append('_');
                } else if (i4 == 1) {
                    sb.append('R');
                } else if (i4 == 2) {
                    sb.append('S');
                } else if (i4 == 3) {
                    sb.append('P');
                } else if (i4 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f[i2].g[i3]);
                sb.append(')');
                if (i3 < this.f[i2].f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i2 < this.f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
