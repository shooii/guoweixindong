package defpackage;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class kf3 implements Consumer {
    public final /* synthetic */ mf3 a;
    public final /* synthetic */ pi1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ip d;
    public final /* synthetic */ yh3 e;
    public final /* synthetic */ Class f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Map h;

    public /* synthetic */ kf3(mf3 mf3Var, pi1 pi1Var, long j, ip ipVar, yh3 yh3Var, Class cls, boolean z, Map map) {
        this.a = mf3Var;
        this.b = pi1Var;
        this.c = j;
        this.d = ipVar;
        this.e = yh3Var;
        this.f = cls;
        this.g = z;
        this.h = map;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        mf3.x(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, (Method) obj);
    }
}
