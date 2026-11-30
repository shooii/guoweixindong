package defpackage;

import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class s83 implements Consumer {
    public final /* synthetic */ Class a;
    public final /* synthetic */ hd3 b;
    public final /* synthetic */ Class c;
    public final /* synthetic */ String d;
    public final /* synthetic */ pi1 e;

    public /* synthetic */ s83(Class cls, hd3 hd3Var, Class cls2, String str, pi1 pi1Var) {
        this.a = cls;
        this.b = hd3Var;
        this.c = cls2;
        this.d = str;
        this.e = pi1Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        x83.e(this.a, this.b, this.c, this.d, this.e, (Method) obj);
    }
}
