package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class j65 implements lj2, Serializable {
    private Object _value;
    private ev1 initializer;

    public j65(ev1 ev1Var) {
        ev1Var.getClass();
        this.initializer = ev1Var;
        this._value = n55.a;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new d92(getValue());
    }

    @Override // defpackage.lj2
    public Object getValue() {
        Object obj = this._value;
        if (obj != n55.a) {
            return obj;
        }
        ev1 ev1Var = this.initializer;
        ev1Var.getClass();
        Object objInvoke = ev1Var.invoke();
        this._value = objInvoke;
        this.initializer = null;
        return objInvoke;
    }

    public boolean isInitialized() {
        return this._value != n55.a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
