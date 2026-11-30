package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class i83 implements Consumer {
    public final /* synthetic */ l83$a a;
    public final /* synthetic */ Annotation b;
    public final /* synthetic */ pi1 c;

    public /* synthetic */ i83(l83$a l83_a, Annotation annotation, pi1 pi1Var) {
        this.a = l83_a;
        this.b = annotation;
        this.c = pi1Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        l83$a.h(this.a, this.b, this.c, (Method) obj);
    }
}
