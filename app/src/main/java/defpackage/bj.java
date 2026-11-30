package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bj extends d60$b {
    public final int a;
    public final Throwable b;

    public bj(int i, Throwable th) {
        this.a = i;
        this.b = th;
    }

    @Override // defpackage.d60$b
    public Throwable c() {
        return this.b;
    }

    @Override // defpackage.d60$b
    public int d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        Throwable th;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d60$b) {
            d60$b d60_b = (d60$b) obj;
            if (this.a == d60_b.d() && ((th = this.b) != null ? th.equals(d60_b.c()) : d60_b.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (this.a ^ 1000003) * 1000003;
        Throwable th = this.b;
        return (th == null ? 0 : th.hashCode()) ^ i;
    }

    public String toString() {
        return "StateError{code=" + this.a + ", cause=" + this.b + "}";
    }
}
