package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class oc2$b extends sk0 {
    final /* synthetic */ Object $receiver$inlined;
    final /* synthetic */ tv1 $this_createCoroutineUnintercepted$inlined;
    private int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc2$b(rk0 rk0Var, dl0 dl0Var, tv1 tv1Var, Object obj) {
        super(rk0Var, dl0Var);
        this.$this_createCoroutineUnintercepted$inlined = tv1Var;
        this.$receiver$inlined = obj;
        rk0Var.getClass();
    }

    @Override // defpackage.mn
    public Object invokeSuspend(Object obj) throws Throwable {
        int i = this.label;
        if (i == 0) {
            this.label = 1;
            x74.b(obj);
            this.$this_createCoroutineUnintercepted$inlined.getClass();
            return ((tv1) y45.c(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
        }
        if (i != 1) {
            uk5.a("This coroutine had already completed");
            return null;
        }
        this.label = 2;
        x74.b(obj);
        return obj;
    }
}
