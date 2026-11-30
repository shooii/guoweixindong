package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class mn implements rk0, fl0, Serializable {
    private final rk0 completion;

    public mn(rk0 rk0Var) {
        this.completion = rk0Var;
    }

    public rk0 create(rk0 rk0Var) {
        rk0Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public fl0 getCallerFrame() {
        rk0 rk0Var = this.completion;
        if (rk0Var instanceof fl0) {
            return (fl0) rk0Var;
        }
        return null;
    }

    public final rk0 getCompletion() {
        return this.completion;
    }

    @Override // defpackage.rk0
    public abstract /* synthetic */ dl0 getContext();

    public StackTraceElement getStackTraceElement() {
        return eo0.d(this);
    }

    public abstract Object invokeSuspend(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [rk0] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.rk0
    public final void resumeWith(Object obj) {
        ?? r2 = this;
        while (true) {
            fo0.b(r2);
            mn mnVar = (mn) r2;
            rk0 rk0Var = mnVar.completion;
            rk0Var.getClass();
            try {
                Object objInvokeSuspend = mnVar.invokeSuspend(obj);
                if (objInvokeSuspend == pc2.b()) {
                    return;
                } else {
                    obj = v74.m275constructorimpl(objInvokeSuspend);
                }
            } catch (Throwable th) {
                v74$a v74_a = v74.Companion;
                obj = v74.m275constructorimpl(x74.a(th));
            }
            mnVar.releaseIntercepted();
            if (!(rk0Var instanceof mn)) {
                rk0Var.resumeWith(obj);
                return;
            }
            r2 = rk0Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public rk0 create(Object obj, rk0 rk0Var) {
        rk0Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
