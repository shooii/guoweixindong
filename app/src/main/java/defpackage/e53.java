package defpackage;

import java.math.BigInteger;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e53 extends eg2 {
    public final eg2 o;
    public final eg2$b[] p;
    public final Boolean q;

    public e53(eg2 eg2Var, eg2$b[] eg2_bArr, Boolean bool) {
        super(null, null);
        this.o = eg2Var;
        this.p = eg2_bArr;
        this.q = bool;
    }

    @Override // defpackage.eg2
    public eg2$b k() {
        return eg2$b.AllOf;
    }

    @Override // defpackage.eg2
    public h85 z(Object obj) {
        eg2 eg2Var = this.o;
        if (eg2Var != null && eg2Var.z(obj).b()) {
            return eg2.i;
        }
        eg2$b[] eg2_bArr = this.p;
        if (eg2_bArr != null) {
            for (eg2$b eg2_b : eg2_bArr) {
                switch (e53$a.a[eg2_b.ordinal()]) {
                    case 1:
                        if (obj instanceof String) {
                            return eg2.i;
                        }
                        break;
                        break;
                    case 2:
                        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof BigInteger) || (obj instanceof AtomicInteger) || (obj instanceof AtomicLong)) {
                            return eg2.i;
                        }
                        break;
                    case 3:
                        if (obj instanceof Number) {
                            return eg2.i;
                        }
                        break;
                        break;
                    case 4:
                        if (obj == null) {
                            return eg2.i;
                        }
                        break;
                        break;
                    case 5:
                        if ((obj instanceof Object[]) || (obj instanceof Collection) || (obj != null && obj.getClass().isArray())) {
                            return eg2.i;
                        }
                        break;
                    case 6:
                        if (obj instanceof Map) {
                            return eg2.i;
                        }
                        if (obj != null && (eg2.d.j(obj.getClass()) instanceof m83)) {
                            return eg2.i;
                        }
                        break;
                        break;
                    case 7:
                        if (obj instanceof Boolean) {
                            return eg2.i;
                        }
                        break;
                        break;
                    case 8:
                        return eg2.i;
                }
            }
        }
        Boolean bool = this.q;
        if (bool != null) {
            return bool.booleanValue() ? eg2.i : eg2.e;
        }
        return eg2.e;
    }
}
