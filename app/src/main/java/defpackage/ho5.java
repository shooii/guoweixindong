package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ho5 {
    public long a;
    public String b;
    public int d;
    public long e;
    public short g;
    public boolean h;
    public int c = -113;
    public long f = 0;

    public ho5(boolean z) {
        this.h = z;
    }

    public static long a(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        int i = 0;
        long j = 0;
        for (int length = str.length() - 1; length >= 0; length--) {
            long jCharAt = str.charAt(length);
            long j2 = 48;
            if (jCharAt < 48 || jCharAt > 57) {
                if (jCharAt >= 97 && jCharAt <= 102) {
                    j2 = 87;
                } else if (jCharAt >= 65 && jCharAt <= 70) {
                    j2 = 55;
                } else if (jCharAt != 58 && jCharAt != 124) {
                    return 0L;
                }
                j += (jCharAt - j2) << i;
                i += 4;
            } else {
                j += (jCharAt - j2) << i;
                i += 4;
            }
        }
        if (i != 48) {
            return 0L;
        }
        return j;
    }

    public static String c(long j) {
        if (j < 0 || j > 281474976710655L) {
            return null;
        }
        return po5.a(po5.b(j), ":");
    }

    public final String b() {
        return this.h + "#" + this.a;
    }

    public final /* synthetic */ Object clone() {
        return d();
    }

    public final ho5 d() {
        ho5 ho5Var = new ho5(this.h);
        ho5Var.a = this.a;
        ho5Var.b = this.b;
        ho5Var.c = this.c;
        ho5Var.d = this.d;
        ho5Var.e = this.e;
        ho5Var.f = this.f;
        ho5Var.g = this.g;
        ho5Var.h = this.h;
        return ho5Var;
    }

    public final String toString() {
        return "AmapWifi{mac=" + this.a + ", ssid='" + this.b + "', rssi=" + this.c + ", frequency=" + this.d + ", timestamp=" + this.e + ", lastUpdateUtcMills=" + this.f + ", freshness=" + ((int) this.g) + ", connected=" + this.h + '}';
    }
}
