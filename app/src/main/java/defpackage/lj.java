package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lj extends q91 {
    public final String a;
    public final Integer b;
    public final c81 c;
    public final long d;
    public final long e;
    public final Map f;

    public lj(String str, Integer num, c81 c81Var, long j, long j2, Map map) {
        this.a = str;
        this.b = num;
        this.c = c81Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    @Override // defpackage.q91
    public Map c() {
        return this.f;
    }

    @Override // defpackage.q91
    public Integer d() {
        return this.b;
    }

    @Override // defpackage.q91
    public c81 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof q91) {
            q91 q91Var = (q91) obj;
            if (this.a.equals(q91Var.j()) && ((num = this.b) != null ? num.equals(q91Var.d()) : q91Var.d() == null) && this.c.equals(q91Var.e()) && this.d == q91Var.f() && this.e == q91Var.k() && this.f.equals(q91Var.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.q91
    public long f() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return this.f.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    @Override // defpackage.q91
    public String j() {
        return this.a;
    }

    @Override // defpackage.q91
    public long k() {
        return this.e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }

    public /* synthetic */ lj(String str, Integer num, c81 c81Var, long j, long j2, Map map, lj$a lj_a) {
        this(str, num, c81Var, j, j2, map);
    }
}
