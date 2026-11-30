package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c82$c extends c82 {
    public static final c82 b = new c82$c(null);
    public final Object a;

    public c82$c(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.c82
    public Object get() {
        return this.a;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.a + "]]";
    }
}
