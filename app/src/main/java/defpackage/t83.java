package defpackage;

import java.lang.reflect.Constructor;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class t83 implements Consumer {
    public final /* synthetic */ List a;

    public /* synthetic */ t83(List list) {
        this.a = list;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.a.add((Constructor) obj);
    }
}
