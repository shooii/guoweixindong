package defpackage;

import com.google.common.collect.h;
import com.google.common.collect.q$a;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class ce0 implements BiConsumer {
    public final /* synthetic */ Function a;
    public final /* synthetic */ Function b;

    public /* synthetic */ ce0(Function function, Function function2) {
        this.a = function;
        this.b = function2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        h.e(this.a, this.b, (q$a) obj, obj2);
    }
}
