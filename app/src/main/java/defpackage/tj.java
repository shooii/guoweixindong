package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tj extends on2 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final e43 g;

    public tj(long j, Integer num, long j2, byte[] bArr, String str, long j3, e43 e43Var) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = e43Var;
    }

    @Override // defpackage.on2
    public Integer b() {
        return this.b;
    }

    @Override // defpackage.on2
    public long c() {
        return this.a;
    }

    @Override // defpackage.on2
    public long d() {
        return this.c;
    }

    @Override // defpackage.on2
    public e43 e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        e43 e43Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof on2) {
            on2 on2Var = (on2) obj;
            if (this.a == on2Var.c() && ((num = this.b) != null ? num.equals(on2Var.b()) : on2Var.b() == null) && this.c == on2Var.d()) {
                if (Arrays.equals(this.d, on2Var instanceof tj ? ((tj) on2Var).d : on2Var.f()) && ((str = this.e) != null ? str.equals(on2Var.g()) : on2Var.g() == null) && this.f == on2Var.h() && ((e43Var = this.g) != null ? e43Var.equals(on2Var.e()) : on2Var.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.on2
    public byte[] f() {
        return this.d;
    }

    @Override // defpackage.on2
    public String g() {
        return this.e;
    }

    @Override // defpackage.on2
    public long h() {
        return this.f;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.c;
        int iHashCode2 = (((((i ^ iHashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i2 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        e43 e43Var = this.g;
        return i2 ^ (e43Var != null ? e43Var.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }

    public /* synthetic */ tj(long j, Integer num, long j2, byte[] bArr, String str, long j3, e43 e43Var, tj$a tj_a) {
        this(j, num, j2, bArr, str, j3, e43Var);
    }
}
