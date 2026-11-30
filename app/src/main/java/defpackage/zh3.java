package defpackage;

import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class zh3 implements ToIntFunction {
    public final /* synthetic */ ToLongFunction a;

    public /* synthetic */ zh3(ToLongFunction toLongFunction) {
        this.a = toLongFunction;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return ai3.a(this.a, obj);
    }
}
