package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class q83 implements Consumer {
    public final /* synthetic */ x83 a;
    public final /* synthetic */ pi1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Class d;
    public final /* synthetic */ Type e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String[] g;
    public final /* synthetic */ ip h;
    public final /* synthetic */ Map i;
    public final /* synthetic */ hd3 j;

    public /* synthetic */ q83(x83 x83Var, pi1 pi1Var, long j, Class cls, Type type, String str, String[] strArr, ip ipVar, Map map, hd3 hd3Var) {
        this.a = x83Var;
        this.b = pi1Var;
        this.c = j;
        this.d = cls;
        this.e = type;
        this.f = str;
        this.g = strArr;
        this.h = ipVar;
        this.i = map;
        this.j = hd3Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        x83.h(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (Method) obj);
    }
}
