package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kj extends j91 {
    public final Integer a;
    public final Object b;
    public final lx3 c;

    public kj(Integer num, Object obj, lx3 lx3Var) {
        this.a = num;
        if (obj == null) {
            lj5.a("Null payload");
            throw null;
        }
        this.b = obj;
        if (lx3Var != null) {
            this.c = lx3Var;
        } else {
            lj5.a("Null priority");
            throw null;
        }
    }

    @Override // defpackage.j91
    public Integer a() {
        return this.a;
    }

    @Override // defpackage.j91
    public Object b() {
        return this.b;
    }

    @Override // defpackage.j91
    public lx3 c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j91) {
            j91 j91Var = (j91) obj;
            Integer num = this.a;
            if (num != null ? num.equals(j91Var.a()) : j91Var.a() == null) {
                if (this.b.equals(j91Var.b()) && this.c.equals(j91Var.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.a;
        return this.c.hashCode() ^ (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + "}";
    }
}
