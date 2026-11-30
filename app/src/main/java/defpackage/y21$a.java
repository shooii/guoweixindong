package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y21$a extends qi2 implements ev1 {
    final /* synthetic */ rn $baseDotsIndicator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y21$a(rn rnVar) {
        super(0);
        this.$baseDotsIndicator = rnVar;
    }

    public static /* synthetic */ void a(rn rnVar) {
        m170invoke$lambda0(rnVar);
    }

    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    private static final void m170invoke$lambda0(rn rnVar) {
        rnVar.getClass();
        rnVar.m();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m171invoke() {
        rn rnVar = this.$baseDotsIndicator;
        rnVar.post(new x21(rnVar));
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m171invoke();
        return y55.a;
    }
}
