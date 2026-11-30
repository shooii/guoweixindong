package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class td7 {
    public final v66 a;

    public /* synthetic */ td7(rd7 rd7Var, sd7 sd7Var) {
        this.a = rd7.a(rd7Var);
    }

    public final v66 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof td7) {
            return bi3.a(this.a, ((td7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return bi3.b(this.a);
    }
}
