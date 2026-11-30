package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dd6 implements ce6 {
    public final int a;
    public final zd6 b;

    public dd6(int i, zd6 zd6Var) {
        this.a = i;
        this.b = zd6Var;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return ce6.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce6)) {
            return false;
        }
        ce6 ce6Var = (ce6) obj;
        return this.a == ce6Var.zza() && this.b.equals(ce6Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (this.b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
    }

    @Override // defpackage.ce6
    public final int zza() {
        return this.a;
    }

    @Override // defpackage.ce6
    public final zd6 zzb() {
        return this.b;
    }
}
