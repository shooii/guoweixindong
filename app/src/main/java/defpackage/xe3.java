package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class xe3 implements Consumer {
    public final /* synthetic */ Annotation a;
    public final /* synthetic */ pi1 b;

    public /* synthetic */ xe3(Annotation annotation, pi1 pi1Var) {
        this.a = annotation;
        this.b = pi1Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        te3$b.d(this.a, this.b, (Method) obj);
    }
}
