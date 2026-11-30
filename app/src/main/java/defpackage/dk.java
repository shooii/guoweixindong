package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dk extends bd4 {
    public final hc0 a;
    public final Map b;

    public dk(hc0 hc0Var, Map map) {
        if (hc0Var == null) {
            lj5.a("Null clock");
            throw null;
        }
        this.a = hc0Var;
        if (map != null) {
            this.b = map;
        } else {
            lj5.a("Null values");
            throw null;
        }
    }

    @Override // defpackage.bd4
    public hc0 e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bd4) {
            bd4 bd4Var = (bd4) obj;
            if (this.a.equals(bd4Var.e()) && this.b.equals(bd4Var.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bd4
    public Map h() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
