package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class gr2 implements aj3 {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ gr2(Function1 function1) {
        this.a = function1;
    }

    @Override // defpackage.aj3
    public final void onChanged(Object obj) {
        hr2.r(this.a, obj);
    }
}
