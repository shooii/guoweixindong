package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zw5 implements cy5 {
    public final int a;
    public final wx5 b;

    public zw5(int i, wx5 wx5Var) {
        this.a = i;
        this.b = wx5Var;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return cy5.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cy5)) {
            return false;
        }
        cy5 cy5Var = (cy5) obj;
        return this.a == cy5Var.zza() && this.b.equals(cy5Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.a ^ 14552422) + (this.b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
    }

    @Override // defpackage.cy5
    public final int zza() {
        return this.a;
    }

    @Override // defpackage.cy5
    public final wx5 zzb() {
        return this.b;
    }
}
