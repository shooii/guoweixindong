package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class v44$d implements Function1 {
    public final /* synthetic */ int a;

    public v44$d(int i) {
        this.a = i;
    }

    public final Boolean invoke(x44 x44Var) {
        x44 x44Var2 = x44Var;
        return Boolean.valueOf((this.a & x44Var2.getMask()) == x44Var2.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((x44) obj);
    }
}
