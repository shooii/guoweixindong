package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class tn5 {
    public static long a(int i, int i2) {
        return (((long) i2) & 4294967295L) | ((((long) i) & 4294967295L) << 32);
    }

    public static synchronized short b(long j) {
        return sn5.a().b(j);
    }

    public static synchronized void c(List list) {
        tn5$a tn5_a;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        xn5 xn5Var = (xn5) it.next();
                        if (xn5Var instanceof ao5) {
                            ao5 ao5Var = (ao5) xn5Var;
                            tn5_a = new tn5$a(ao5Var.j, ao5Var.k, ao5Var.c);
                        } else if (xn5Var instanceof bo5) {
                            bo5 bo5Var = (bo5) xn5Var;
                            tn5_a = new tn5$a(bo5Var.j, bo5Var.k, bo5Var.c);
                        } else if (xn5Var instanceof co5) {
                            co5 co5Var = (co5) xn5Var;
                            tn5_a = new tn5$a(co5Var.j, co5Var.k, co5Var.c);
                        } else if (xn5Var instanceof yn5) {
                            yn5 yn5Var = (yn5) xn5Var;
                            tn5_a = new tn5$a(yn5Var.k, yn5Var.l, yn5Var.c);
                        }
                        arrayList.add(tn5_a);
                    }
                    sn5.a().d(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized short d(long j) {
        return sn5.a().g(j);
    }

    public static synchronized void e(List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ho5 ho5Var = (ho5) it.next();
                        arrayList.add(new tn5$b(ho5Var.a, ho5Var.c));
                    }
                    sn5.a().h(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
