package defpackage;

import com.google.common.collect.d0;
import com.google.common.collect.h;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class kd0 implements BiConsumer {
    public final /* synthetic */ Function a;
    public final /* synthetic */ ToIntFunction b;

    public /* synthetic */ kd0(Function function, ToIntFunction toIntFunction) {
        this.a = function;
        this.b = toIntFunction;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        h.c(this.a, this.b, (d0) obj, obj2);
    }
}
