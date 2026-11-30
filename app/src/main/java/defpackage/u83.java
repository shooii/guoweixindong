package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class u83 implements Consumer {
    public final /* synthetic */ x83 a;
    public final /* synthetic */ pi1 b;
    public final /* synthetic */ hd3 c;
    public final /* synthetic */ Class d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Class f;
    public final /* synthetic */ ip g;
    public final /* synthetic */ int h;
    public final /* synthetic */ Map i;
    public final /* synthetic */ Type j;

    public /* synthetic */ u83(x83 x83Var, pi1 pi1Var, hd3 hd3Var, Class cls, String str, Class cls2, ip ipVar, int i, Map map, Type type) {
        this.a = x83Var;
        this.b = pi1Var;
        this.c = hd3Var;
        this.d = cls;
        this.e = str;
        this.f = cls2;
        this.g = ipVar;
        this.h = i;
        this.i = map;
        this.j = type;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        x83.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (Method) obj);
    }
}
