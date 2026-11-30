package defpackage;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ef3 implements Consumer {
    public final /* synthetic */ if3 a;
    public final /* synthetic */ pi1 b;
    public final /* synthetic */ Class c;
    public final /* synthetic */ long d;
    public final /* synthetic */ yh3 e;
    public final /* synthetic */ ip f;
    public final /* synthetic */ Map g;

    public /* synthetic */ ef3(if3 if3Var, pi1 pi1Var, Class cls, long j, yh3 yh3Var, ip ipVar, Map map) {
        this.a = if3Var;
        this.b = pi1Var;
        this.c = cls;
        this.d = j;
        this.e = yh3Var;
        this.f = ipVar;
        this.g = map;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if3.a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, (Field) obj);
    }
}
