package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class vp implements Consumer {
    public final /* synthetic */ Method a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Class d;
    public final /* synthetic */ char e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Field[] g;

    public /* synthetic */ vp(Method method, int i, int i2, Class cls, char c, String str, Field[] fieldArr) {
        this.a = method;
        this.b = i;
        this.c = i2;
        this.d = cls;
        this.e = c;
        this.f = str;
        this.g = fieldArr;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        xp.m(this.a, this.b, this.c, this.d, this.e, this.f, this.g, (Field) obj);
    }
}
