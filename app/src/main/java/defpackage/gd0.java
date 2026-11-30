package defpackage;

import com.google.common.collect.h;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class gd0 implements Function {
    public final /* synthetic */ Function a;

    public /* synthetic */ gd0(Function function) {
        this.a = function;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return h.a(this.a, obj);
    }
}
