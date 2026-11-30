package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class vm0$c {
    public final Class a;
    public final boolean b;

    public vm0$c(Class cls, boolean z) {
        this.a = cls;
        this.b = z;
    }

    public static /* synthetic */ boolean a(vm0$c vm0_c) {
        return vm0_c.b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof vm0$c) {
            vm0$c vm0_c = (vm0$c) obj;
            if (vm0_c.a.equals(this.a) && vm0_c.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Boolean.valueOf(this.b).hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public /* synthetic */ vm0$c(Class cls, boolean z, vm0$a vm0_a) {
        this(cls, z);
    }
}
