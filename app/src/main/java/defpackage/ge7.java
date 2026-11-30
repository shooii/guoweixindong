package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ge7 extends ke7 {
    public final String a;
    public final boolean b;
    public final int c;

    public /* synthetic */ ge7(String str, boolean z, int i, fe7 fe7Var) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    @Override // defpackage.ke7
    public final int a() {
        return this.c;
    }

    @Override // defpackage.ke7
    public final String b() {
        return this.a;
    }

    @Override // defpackage.ke7
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ke7) {
            ke7 ke7Var = (ke7) obj;
            if (this.a.equals(ke7Var.b()) && this.b == ke7Var.c() && this.c == ke7Var.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        return this.c ^ (((iHashCode * 1000003) ^ (true != this.b ? 1237 : 1231)) * 1000003);
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.a + ", enableFirelog=" + this.b + ", firelogEventType=" + this.c + "}";
    }
}
