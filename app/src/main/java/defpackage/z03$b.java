package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class z03$b {
    public final String a;
    public final z03$b$b b;
    public z03$b$b c;
    public boolean d;
    public boolean e;

    public z03$b(String str) {
        z03$b$b z03_b_b = new z03$b$b();
        this.b = z03_b_b;
        this.c = z03_b_b;
        this.d = false;
        this.e = false;
        this.a = (String) fw3.n(str);
    }

    public static boolean i(Object obj) {
        if (obj instanceof CharSequence) {
            return ((CharSequence) obj).length() == 0;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        if (obj instanceof dn3) {
            return !((dn3) obj).isPresent();
        }
        return obj.getClass().isArray() && Array.getLength(obj) == 0;
    }

    public z03$b a(String str, int i) {
        return g(str, String.valueOf(i));
    }

    public z03$b b(String str, Object obj) {
        return e(str, obj);
    }

    public final z03$b$b c() {
        z03$b$b z03_b_b = new z03$b$b();
        this.c.c = z03_b_b;
        this.c = z03_b_b;
        return z03_b_b;
    }

    public final z03$b d(Object obj) {
        c().b = obj;
        return this;
    }

    public final z03$b e(String str, Object obj) {
        z03$b$b z03_b_bC = c();
        z03_b_bC.b = obj;
        z03_b_bC.a = (String) fw3.n(str);
        return this;
    }

    public final z03$b$a f() {
        z03$b$a z03_b_a = new z03$b$a(null);
        this.c.c = z03_b_a;
        this.c = z03_b_a;
        return z03_b_a;
    }

    public final z03$b g(String str, Object obj) {
        z03$b$a z03_b_aF = f();
        z03_b_aF.b = obj;
        z03_b_aF.a = (String) fw3.n(str);
        return this;
    }

    public z03$b h(Object obj) {
        return d(obj);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    public String toString() {
        String str;
        boolean z = this.d;
        boolean z2 = this.e;
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        String str2 = "";
        for (z03$b$b z03_b_b = this.b.c; z03_b_b != null; z03_b_b = z03_b_b.c) {
            Object obj = z03_b_b.b;
            if (z03_b_b instanceof z03$b$a) {
                sb.append(str2);
                str = z03_b_b.a;
                if (str != null) {
                    sb.append(str);
                    sb.append('=');
                }
                if (obj == null && obj.getClass().isArray()) {
                    String strDeepToString = Arrays.deepToString(new Object[]{obj});
                    sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                } else {
                    sb.append(obj);
                }
                str2 = ", ";
            } else if (obj == null) {
                if (!z) {
                    sb.append(str2);
                    str = z03_b_b.a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null) {
                        sb.append(obj);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                }
            } else if (!z2 || !i(obj)) {
                sb.append(str2);
                str = z03_b_b.a;
                if (str != null) {
                    sb.append(str);
                    sb.append('=');
                }
                if (obj == null) {
                    sb.append(obj);
                } else {
                    sb.append(obj);
                }
                str2 = ", ";
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ z03$b(String str, z03$a z03_a) {
        this(str);
    }
}
