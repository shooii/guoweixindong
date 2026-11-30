package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class xu4 implements lj2, Serializable {
    private volatile Object _value;
    private ev1 initializer;
    private final Object lock;

    public xu4(ev1 ev1Var, Object obj) {
        ev1Var.getClass();
        this.initializer = ev1Var;
        this._value = n55.a;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new d92(getValue());
    }

    @Override // defpackage.lj2
    public Object getValue() {
        Object objInvoke;
        Object obj = this._value;
        n55 n55Var = n55.a;
        if (obj != n55Var) {
            return obj;
        }
        synchronized (this.lock) {
            objInvoke = this._value;
            if (objInvoke == n55Var) {
                ev1 ev1Var = this.initializer;
                ev1Var.getClass();
                objInvoke = ev1Var.invoke();
                this._value = objInvoke;
                this.initializer = null;
            }
        }
        return objInvoke;
    }

    public boolean isInitialized() {
        return this._value != n55.a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ xu4(ev1 ev1Var, Object obj, int i, ts0 ts0Var) {
        this(ev1Var, (i & 2) != 0 ? null : obj);
    }
}
