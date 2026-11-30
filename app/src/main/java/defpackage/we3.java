package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class we3 implements Consumer {
    public final /* synthetic */ ip a;
    public final /* synthetic */ Annotation b;

    public /* synthetic */ we3(ip ipVar, Annotation annotation) {
        this.a = ipVar;
        this.b = annotation;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        te3$b.c(this.a, this.b, (Method) obj);
    }
}
