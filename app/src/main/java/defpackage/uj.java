package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uj extends qn2 {
    public final long a;
    public final long b;
    public final yb0 c;
    public final Integer d;
    public final String e;
    public final List f;
    public final sz3 g;

    public uj(long j, long j2, yb0 yb0Var, Integer num, String str, List list, sz3 sz3Var) {
        this.a = j;
        this.b = j2;
        this.c = yb0Var;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = sz3Var;
    }

    @Override // defpackage.qn2
    public yb0 b() {
        return this.c;
    }

    @Override // defpackage.qn2
    public List c() {
        return this.f;
    }

    @Override // defpackage.qn2
    public Integer d() {
        return this.d;
    }

    @Override // defpackage.qn2
    public String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        yb0 yb0Var;
        Integer num;
        String str;
        List list;
        sz3 sz3Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof qn2) {
            qn2 qn2Var = (qn2) obj;
            if (this.a == qn2Var.g() && this.b == qn2Var.h() && ((yb0Var = this.c) != null ? yb0Var.equals(qn2Var.b()) : qn2Var.b() == null) && ((num = this.d) != null ? num.equals(qn2Var.d()) : qn2Var.d() == null) && ((str = this.e) != null ? str.equals(qn2Var.e()) : qn2Var.e() == null) && ((list = this.f) != null ? list.equals(qn2Var.c()) : qn2Var.c() == null) && ((sz3Var = this.g) != null ? sz3Var.equals(qn2Var.f()) : qn2Var.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qn2
    public sz3 f() {
        return this.g;
    }

    @Override // defpackage.qn2
    public long g() {
        return this.a;
    }

    @Override // defpackage.qn2
    public long h() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        yb0 yb0Var = this.c;
        int iHashCode = (i ^ (yb0Var == null ? 0 : yb0Var.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        sz3 sz3Var = this.g;
        return iHashCode4 ^ (sz3Var != null ? sz3Var.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }

    public /* synthetic */ uj(long j, long j2, yb0 yb0Var, Integer num, String str, List list, sz3 sz3Var, uj$a uj_a) {
        this(j, j2, yb0Var, num, str, list, sz3Var);
    }
}
