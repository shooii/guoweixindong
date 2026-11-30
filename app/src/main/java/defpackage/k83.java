package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class k83 implements Consumer {
    public final /* synthetic */ l83$a a;
    public final /* synthetic */ Annotation b;
    public final /* synthetic */ ip c;

    public /* synthetic */ k83(l83$a l83_a, Annotation annotation, ip ipVar) {
        this.a = l83_a;
        this.b = annotation;
        this.c = ipVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        l83$a.e(this.a, this.b, this.c, (Method) obj);
    }
}
