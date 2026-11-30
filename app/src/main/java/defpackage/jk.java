package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jk extends ns4$b {
    public final List a;
    public final List b;
    public final int c;
    public final int d;
    public final int e;

    public jk(List list, List list2, int i, int i2, int i3) {
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    @Override // defpackage.ns4$b
    public List a() {
        return this.a;
    }

    @Override // defpackage.ns4$b
    public List b() {
        return this.b;
    }

    @Override // defpackage.ns4$b
    public int c() {
        return this.e;
    }

    @Override // defpackage.ns4$b
    public int d() {
        return this.c;
    }

    @Override // defpackage.ns4$b
    public int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ns4$b) {
            ns4$b ns4_b = (ns4$b) obj;
            List list = this.a;
            if (list != null ? list.equals(ns4_b.a()) : ns4_b.a() == null) {
                List list2 = this.b;
                if (list2 != null ? list2.equals(ns4_b.b()) : ns4_b.b() == null) {
                    if (this.c == ns4_b.d() && this.d == ns4_b.e() && this.e == ns4_b.c()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        List list = this.a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        List list2 = this.b;
        return this.e ^ ((((((iHashCode ^ (list2 != null ? list2.hashCode() : 0)) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003);
    }

    public String toString() {
        return "BestSizesAndMaxFpsForConfigs{bestSizes=" + this.a + ", bestSizesForStreamUseCase=" + this.b + ", maxFpsForBestSizes=" + this.c + ", maxFpsForStreamUseCase=" + this.d + ", maxFpsForAllSizes=" + this.e + "}";
    }
}
