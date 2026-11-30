package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ve3 implements Consumer {
    public final /* synthetic */ te3$b a;
    public final /* synthetic */ Annotation b;
    public final /* synthetic */ pi1 c;

    public /* synthetic */ ve3(te3$b te3_b, Annotation annotation, pi1 pi1Var) {
        this.a = te3_b;
        this.b = annotation;
        this.c = pi1Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        te3$b.k(this.a, this.b, this.c, (Method) obj);
    }
}
