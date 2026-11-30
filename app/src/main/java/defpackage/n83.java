package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class n83 implements Consumer {
    public final /* synthetic */ x83 a;
    public final /* synthetic */ pi1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Class e;
    public final /* synthetic */ Type f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Map h;
    public final /* synthetic */ hd3 i;

    public /* synthetic */ n83(x83 x83Var, pi1 pi1Var, long j, String str, Class cls, Type type, String str2, Map map, hd3 hd3Var) {
        this.a = x83Var;
        this.b = pi1Var;
        this.c = j;
        this.d = str;
        this.e = cls;
        this.f = type;
        this.g = str2;
        this.h = map;
        this.i = hd3Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        x83.c(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, (Field) obj);
    }
}
