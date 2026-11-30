package defpackage;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sa6 {
    public static final sa6 d = new sa6(true);
    public final mi6 a = new rh6();
    public boolean b;
    public boolean c;

    public sa6(boolean z) {
        g();
        g();
    }

    public static int a(pa6 pa6Var, Object obj) {
        int iZzd;
        int iA;
        uk6 uk6VarO = pa6Var.o();
        int iZza = pa6Var.zza();
        pa6Var.r();
        int iA2 = p96.a(iZza << 3);
        if (uk6VarO == uk6.zzj) {
            Charset charset = jc6.a;
            iA2 += iA2;
        }
        xk6 xk6Var = xk6.INT;
        int iB = 4;
        switch (uk6VarO.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 1:
                ((Float) obj).getClass();
                return iA2 + iB;
            case 2:
                iB = p96.b(((Long) obj).longValue());
                return iA2 + iB;
            case 3:
                iB = p96.b(((Long) obj).longValue());
                return iA2 + iB;
            case 4:
                iB = p96.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 5:
                ((Long) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 6:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case 7:
                ((Boolean) obj).getClass();
                iB = 1;
                return iA2 + iB;
            case 8:
                if (obj instanceof r86) {
                    iZzd = ((r86) obj).zzd();
                    iA = p96.a(iZzd);
                    iB = iA + iZzd;
                } else {
                    iB = p96.C((String) obj);
                }
                return iA2 + iB;
            case 9:
                iB = ((xe6) obj).a();
                return iA2 + iB;
            case 10:
                iB = p96.A((xe6) obj);
                return iA2 + iB;
            case 11:
                if (obj instanceof r86) {
                    iZzd = ((r86) obj).zzd();
                    iA = p96.a(iZzd);
                } else {
                    iZzd = ((byte[]) obj).length;
                    iA = p96.a(iZzd);
                }
                iB = iA + iZzd;
                return iA2 + iB;
            case 12:
                iB = p96.a(((Integer) obj).intValue());
                return iA2 + iB;
            case 13:
                iB = obj instanceof xb6 ? p96.b(((xb6) obj).zza()) : p96.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 14:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case 15:
                ((Long) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iB = p96.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iA2 + iB;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iB = p96.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iA2 + iB;
            default:
                tl5.a("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static sa6 d() {
        return d;
    }

    public static Object l(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public static boolean n(Map$Entry map$Entry) {
        pa6 pa6Var = (pa6) map$Entry.getKey();
        if (pa6Var.q() != xk6.MESSAGE) {
            return true;
        }
        pa6Var.r();
        Object value = map$Entry.getValue();
        if (value instanceof af6) {
            return ((af6) value).e();
        }
        xm5.a("Wrong object type used with protocol message reflection.");
        return false;
    }

    public static final int o(Map$Entry map$Entry) {
        pa6 pa6Var = (pa6) map$Entry.getKey();
        Object value = map$Entry.getValue();
        if (pa6Var.q() != xk6.MESSAGE) {
            return a(pa6Var, value);
        }
        pa6Var.r();
        pa6Var.p();
        int iZza = ((pa6) map$Entry.getKey()).zza();
        int iA = p96.a(8);
        return iA + iA + p96.a(16) + p96.a(iZza) + p96.a(24) + p96.A((xe6) value);
    }

    public final int b() {
        mi6 mi6Var;
        int iC = this.a.c();
        int i = 0;
        int iO = 0;
        while (true) {
            mi6Var = this.a;
            if (i >= iC) {
                break;
            }
            iO += o(mi6Var.g(i));
            i++;
        }
        Iterator it = mi6Var.d().iterator();
        while (it.hasNext()) {
            iO += o((Map$Entry) it.next());
        }
        return iO;
    }

    public final sa6 c() {
        mi6 mi6Var;
        sa6 sa6Var = new sa6();
        int iC = this.a.c();
        int i = 0;
        while (true) {
            mi6Var = this.a;
            if (i >= iC) {
                break;
            }
            Map$Entry map$EntryG = mi6Var.g(i);
            sa6Var.i((pa6) ((uh6) map$EntryG).a(), map$EntryG.getValue());
            i++;
        }
        for (Map$Entry map$Entry : mi6Var.d()) {
            sa6Var.i((pa6) map$Entry.getKey(), map$Entry.getValue());
        }
        sa6Var.c = this.c;
        return sa6Var;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return c();
    }

    public final Object e(pa6 pa6Var) {
        return this.a.get(pa6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sa6) {
            return this.a.equals(((sa6) obj).a);
        }
        return false;
    }

    public final Iterator f() {
        if (this.a.isEmpty()) {
            return Collections.emptyIterator();
        }
        boolean z = this.c;
        mi6 mi6Var = this.a;
        return z ? new uc6(mi6Var.entrySet().iterator()) : mi6Var.entrySet().iterator();
    }

    public final void g() {
        if (this.b) {
            return;
        }
        int iC = this.a.c();
        int i = 0;
        while (true) {
            mi6 mi6Var = this.a;
            if (i >= iC) {
                mi6Var.a();
                this.b = true;
                return;
            } else {
                Map$Entry map$EntryG = mi6Var.g(i);
                if (map$EntryG.getValue() instanceof tb6) {
                    ((tb6) map$EntryG.getValue()).w();
                }
                i++;
            }
        }
    }

    public final void h(sa6 sa6Var) {
        mi6 mi6Var;
        int iC = sa6Var.a.c();
        int i = 0;
        while (true) {
            mi6Var = sa6Var.a;
            if (i >= iC) {
                break;
            }
            m(mi6Var.g(i));
            i++;
        }
        Iterator it = mi6Var.d().iterator();
        while (it.hasNext()) {
            m((Map$Entry) it.next());
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if ((r4 instanceof defpackage.xb6) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r0 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((r4 instanceof defpackage.xe6) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(pa6 pa6Var, Object obj) {
        boolean z;
        pa6Var.r();
        pa6Var.o();
        Charset charset = jc6.a;
        obj.getClass();
        uk6 uk6Var = uk6.zza;
        xk6 xk6Var = xk6.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                break;
            case LONG:
                z = obj instanceof Long;
                break;
            case FLOAT:
                z = obj instanceof Float;
                break;
            case DOUBLE:
                z = obj instanceof Double;
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                break;
            case STRING:
                z = obj instanceof String;
                break;
            case BYTE_STRING:
                if (!(obj instanceof r86)) {
                }
                this.a.f(pa6Var, obj);
                break;
            case ENUM:
                if (!(obj instanceof Integer)) {
                }
                this.a.f(pa6Var, obj);
                break;
            case MESSAGE:
                break;
            default:
                kj5.a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(pa6Var.zza()), pa6Var.o().zza(), obj.getClass().getName()});
                break;
        }
    }

    public final boolean j() {
        return this.b;
    }

    public final boolean k() {
        int iC = this.a.c();
        int i = 0;
        while (true) {
            mi6 mi6Var = this.a;
            if (i >= iC) {
                Iterator it = mi6Var.d().iterator();
                while (it.hasNext()) {
                    if (!n((Map$Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            }
            if (!n(mi6Var.g(i))) {
                return false;
            }
            i++;
        }
    }

    public final void m(Map$Entry map$Entry) {
        pa6 pa6Var = (pa6) map$Entry.getKey();
        Object value = map$Entry.getValue();
        pa6Var.r();
        if (pa6Var.q() != xk6.MESSAGE) {
            this.a.f(pa6Var, l(value));
            return;
        }
        Object objE = e(pa6Var);
        if (objE == null) {
            this.a.f(pa6Var, l(value));
        } else {
            this.a.f(pa6Var, pa6Var.s(((xe6) objE).f(), (xe6) value).S());
        }
    }

    public sa6() {
    }
}
