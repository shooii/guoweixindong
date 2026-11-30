package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class cx1$a implements Iterator, yh2 {
    public Object a;
    public int b = -2;
    public final /* synthetic */ cx1 c;

    public cx1$a(cx1 cx1Var) {
        this.c = cx1Var;
    }

    public final void a() {
        Object objInvoke;
        int i = this.b;
        cx1 cx1Var = this.c;
        if (i == -2) {
            objInvoke = cx1.b(cx1Var).invoke();
        } else {
            Function1 function1C = cx1.c(cx1Var);
            Object obj = this.a;
            obj.getClass();
            objInvoke = function1C.invoke(obj);
        }
        this.a = objInvoke;
        this.b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.b < 0) {
            a();
        }
        return this.b == 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.b < 0) {
            a();
        }
        if (this.b == 0) {
            gv.a();
            return null;
        }
        Object obj = this.a;
        obj.getClass();
        this.b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
