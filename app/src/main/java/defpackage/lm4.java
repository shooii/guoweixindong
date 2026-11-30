package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class lm4 extends m1 implements h33 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(lm4.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int b;

    public lm4(Object obj) {
        this._state$volatile = obj;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater b() {
        return c;
    }

    public final boolean c(Object obj, Object obj2) {
        int i;
        n1[] n1VarArrA;
        synchronized (this) {
            Object obj3 = b().get(this);
            if (obj != null && !nc2.a(obj3, obj)) {
                return false;
            }
            if (nc2.a(obj3, obj2)) {
                return true;
            }
            b().set(this, obj2);
            int i2 = this.b;
            if ((i2 & 1) != 0) {
                this.b = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.b = i3;
            n1[] n1VarArrA2 = a();
            y55 y55Var = y55.a;
            while (true) {
                nm4[] nm4VarArr = (nm4[]) n1VarArrA2;
                if (nm4VarArr != null) {
                    for (nm4 nm4Var : nm4VarArr) {
                    }
                }
                synchronized (this) {
                    i = this.b;
                    if (i == i3) {
                        this.b = i3 + 1;
                        return true;
                    }
                    n1VarArrA = a();
                    y55 y55Var2 = y55.a;
                }
                n1VarArrA2 = n1VarArrA;
                i3 = i;
            }
        }
    }

    public Object getValue() {
        fu4 fu4Var = n53.a;
        Object obj = b().get(this);
        if (obj == fu4Var) {
            return null;
        }
        return obj;
    }

    public void setValue(Object obj) {
        if (obj == null) {
            obj = n53.a;
        }
        c(null, obj);
    }
}
