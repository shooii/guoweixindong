package defpackage;

import java.util.Collection;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class we0 implements Consumer {
    public final /* synthetic */ Collection a;

    public /* synthetic */ we0(Collection collection) {
        this.a = collection;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.a.add(obj);
    }
}
