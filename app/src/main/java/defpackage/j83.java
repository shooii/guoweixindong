package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class j83 implements Consumer {
    public final /* synthetic */ Annotation a;
    public final /* synthetic */ ip b;

    public /* synthetic */ j83(Annotation annotation, ip ipVar) {
        this.a = annotation;
        this.b = ipVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        l83$a.d(this.a, this.b, (Method) obj);
    }
}
