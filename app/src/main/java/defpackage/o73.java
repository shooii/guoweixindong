package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class o73 implements Consumer {
    public final /* synthetic */ Annotation a;
    public final /* synthetic */ ip b;
    public final /* synthetic */ Class c;

    public /* synthetic */ o73(Annotation annotation, ip ipVar, Class cls) {
        this.a = annotation;
        this.b = ipVar;
        this.c = cls;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        l83.a(this.a, this.b, this.c, (Method) obj);
    }
}
