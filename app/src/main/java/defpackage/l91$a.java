package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class l91$a extends ThreadLocal {
    public final /* synthetic */ l91 a;

    public l91$a(l91 l91Var) {
        this.a = l91Var;
    }

    public l91$c a() {
        return new l91$c();
    }

    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() {
        return a();
    }
}
