package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class sp implements Consumer {
    public final /* synthetic */ String a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ Method c;

    public /* synthetic */ sp(String str, AtomicReference atomicReference, Method method) {
        this.a = str;
        this.b = atomicReference;
        this.c = method;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        xp.l(this.a, this.b, this.c, (Method) obj);
    }
}
