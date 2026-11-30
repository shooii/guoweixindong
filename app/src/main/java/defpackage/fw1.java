package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class fw1 extends gy implements ew1, xh2 {
    private final int arity;
    private final int flags;

    public fw1(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }

    @Override // defpackage.gy
    public th2 computeReflected() {
        return r44.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fw1) {
            fw1 fw1Var = (fw1) obj;
            return getName().equals(fw1Var.getName()) && getSignature().equals(fw1Var.getSignature()) && this.flags == fw1Var.flags && this.arity == fw1Var.arity && nc2.a(getBoundReceiver(), fw1Var.getBoundReceiver()) && nc2.a(getOwner(), fw1Var.getOwner());
        }
        if (obj instanceof xh2) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.ew1
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.gy
    public xh2 getReflected() {
        return (xh2) super.getReflected();
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // defpackage.xh2
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.xh2
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.xh2
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.xh2
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.gy, defpackage.th2, defpackage.xh2
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        th2 th2VarCompute = compute();
        if (th2VarCompute != this) {
            return th2VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // defpackage.gy
    public /* bridge */ /* synthetic */ th2 getReflected() {
        return getReflected();
    }

    public fw1(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    public fw1(int i) {
        this(i, gy.NO_RECEIVER, null, null, null, 0);
    }
}
