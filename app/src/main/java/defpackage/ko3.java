package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ko3 implements fo3$a {
    public final Object a;

    public ko3(Object obj) {
        this.a = obj;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ko3) {
            return Objects.equals(this.a, ((ko3) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.fo3$a
    public void a(long j) {
    }

    @Override // defpackage.fo3$a
    public void f(int i) {
    }
}
