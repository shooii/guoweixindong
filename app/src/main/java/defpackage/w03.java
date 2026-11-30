package defpackage;

import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class w03 implements Function {
    public final /* synthetic */ BiFunction a;

    public /* synthetic */ w03(BiFunction biFunction) {
        this.a = biFunction;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return x03.a(this.a, (String) obj);
    }
}
