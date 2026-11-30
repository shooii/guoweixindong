package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sj extends pk2$a {
    public final int a;
    public final u40 b;

    public sj(int i, u40 u40Var) {
        this.a = i;
        if (u40Var != null) {
            this.b = u40Var;
        } else {
            lj5.a("Null cameraIdentifier");
            throw null;
        }
    }

    @Override // defpackage.pk2$a
    public u40 b() {
        return this.b;
    }

    @Override // defpackage.pk2$a
    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pk2$a) {
            pk2$a pk2_a = (pk2$a) obj;
            if (this.a == pk2_a.c() && this.b.equals(pk2_a.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Key{lifecycleOwnerHash=" + this.a + ", cameraIdentifier=" + this.b + "}";
    }
}
