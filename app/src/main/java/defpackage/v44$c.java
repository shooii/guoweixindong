package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class v44$c extends gw1 implements Function1 {
    public static final v44$c INSTANCE = new v44$c();

    public v44$c() {
        super(1, fs2.class, "next", "next()Lkotlin/text/MatchResult;", 0);
    }

    public final fs2 invoke(fs2 fs2Var) {
        fs2Var.getClass();
        return fs2Var.next();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((fs2) obj);
    }
}
