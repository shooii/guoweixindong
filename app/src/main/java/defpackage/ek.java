package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ek extends bd4$b {
    public final long a;
    public final long b;
    public final Set c;

    public ek(long j, long j2, Set set) {
        this.a = j;
        this.b = j2;
        this.c = set;
    }

    @Override // defpackage.bd4$b
    public long b() {
        return this.a;
    }

    @Override // defpackage.bd4$b
    public Set c() {
        return this.c;
    }

    @Override // defpackage.bd4$b
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bd4$b) {
            bd4$b bd4_b = (bd4$b) obj;
            if (this.a == bd4_b.b() && this.b == bd4_b.d() && this.c.equals(bd4_b.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return this.c.hashCode() ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.a + ", maxAllowedDelay=" + this.b + ", flags=" + this.c + "}";
    }

    public /* synthetic */ ek(long j, long j2, Set set, ek$a ek_a) {
        this(j, j2, set);
    }
}
