package defpackage;

import java.lang.reflect.Field;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class a83 implements Consumer {
    public final /* synthetic */ l83$a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ pi1 c;
    public final /* synthetic */ Class d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    public /* synthetic */ a83(l83$a l83_a, String str, pi1 pi1Var, Class cls, String str2, String str3) {
        this.a = l83_a;
        this.b = str;
        this.c = pi1Var;
        this.d = cls;
        this.e = str2;
        this.f = str3;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        l83$a.k(this.a, this.b, this.c, this.d, this.e, this.f, (Field) obj);
    }
}
