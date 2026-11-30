package defpackage;

import android.view.View;
import java.util.Collection;
import java.util.Map$Entry;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qu0$d extends qi2 implements Function1 {
    final /* synthetic */ Collection<String> $names;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu0$d(Collection<String> collection) {
        super(1);
        this.$names = collection;
    }

    public final Boolean invoke(Map$Entry<String, View> map$Entry) {
        map$Entry.getClass();
        return Boolean.valueOf(pf0.O(this.$names, va5.F(map$Entry.getValue())));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((Map$Entry<String, View>) obj);
    }
}
