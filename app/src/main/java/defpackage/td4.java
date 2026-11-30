package defpackage;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class td4 extends qv4 {
    public long b;
    public long[] c;
    public long[] d;

    public td4() {
        super(new c21());
        this.b = -9223372036854775807L;
        this.c = new long[0];
        this.d = new long[0];
    }

    public static Boolean g(op3 op3Var) {
        return Boolean.valueOf(op3Var.Q() == 1);
    }

    public static Object h(op3 op3Var, int i) {
        if (i == 0) {
            return j(op3Var);
        }
        if (i == 1) {
            return g(op3Var);
        }
        if (i == 2) {
            return n(op3Var);
        }
        if (i == 3) {
            return l(op3Var);
        }
        if (i == 8) {
            return k(op3Var);
        }
        if (i == 10) {
            return m(op3Var);
        }
        if (i != 11) {
            return null;
        }
        return i(op3Var);
    }

    public static Date i(op3 op3Var) {
        Date date = new Date((long) j(op3Var).doubleValue());
        op3Var.g0(2);
        return date;
    }

    public static Double j(op3 op3Var) {
        return Double.valueOf(Double.longBitsToDouble(op3Var.J()));
    }

    public static HashMap k(op3 op3Var) {
        int iU = op3Var.U();
        HashMap map = new HashMap(iU);
        for (int i = 0; i < iU; i++) {
            String strN = n(op3Var);
            Object objH = h(op3Var, o(op3Var));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    public static HashMap l(op3 op3Var) {
        HashMap map = new HashMap();
        while (true) {
            String strN = n(op3Var);
            int iO = o(op3Var);
            if (iO == 9) {
                return map;
            }
            Object objH = h(op3Var, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    public static ArrayList m(op3 op3Var) {
        int iU = op3Var.U();
        ArrayList arrayList = new ArrayList(iU);
        for (int i = 0; i < iU; i++) {
            Object objH = h(op3Var, o(op3Var));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    public static String n(op3 op3Var) {
        int iY = op3Var.Y();
        int iG = op3Var.g();
        op3Var.g0(iY);
        return new String(op3Var.f(), iG, iY);
    }

    public static int o(op3 op3Var) {
        return op3Var.Q();
    }

    @Override // defpackage.qv4
    public boolean b(op3 op3Var) {
        return true;
    }

    @Override // defpackage.qv4
    public boolean c(op3 op3Var, long j) {
        if (o(op3Var) != 2 || !"onMetaData".equals(n(op3Var)) || op3Var.a() == 0 || o(op3Var) != 8) {
            return false;
        }
        HashMap mapK = k(op3Var);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapK.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.c = new long[size];
                this.d = new long[size];
                for (int i = 0; i < size; i++) {
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.c = new long[0];
                        this.d = new long[0];
                        break;
                    }
                    this.c[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.d[i] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.b;
    }

    public long[] e() {
        return this.d;
    }

    public long[] f() {
        return this.c;
    }
}
