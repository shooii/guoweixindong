package defpackage;

import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x45 {
    public static final Map d;
    public final String a;
    public final Class[] b;
    public sy2 c = null;

    static {
        HashMap map = new HashMap();
        map.put("int", "I");
        map.put("boolean", "Z");
        map.put("byte", "B");
        map.put("char", "C");
        map.put("short", "S");
        map.put("float", "F");
        map.put("long", "J");
        map.put("double", "D");
        d = map;
    }

    public x45(String str, Class[] clsArr) {
        this.a = str;
        this.b = clsArr;
    }

    public final boolean a(u45 u45Var, String str) {
        String strC = u45Var.c();
        StringBuilder sb = new StringBuilder();
        while (strC.endsWith("[]")) {
            sb.append('[');
            strC = strC.substring(0, strC.length() - 2);
        }
        if (sb.length() != 0) {
            Map map = d;
            if (map.containsKey(strC)) {
                sb.append((String) map.get(strC));
                strC = sb.toString();
            } else {
                sb.append('L');
                sb.append(strC);
                sb.append(';');
                strC = sb.toString();
            }
        }
        return strC.equals(str);
    }

    public String[] b() {
        sy2 sy2Var = this.c;
        return (sy2Var == null || !sy2Var.e) ? new String[0] : sy2Var.a().split(",");
    }

    public sy2 c(int i, String str, String str2) {
        if (this.c != null || !str.equals(this.a)) {
            return null;
        }
        u45[] u45VarArrA = u45.a(str2);
        int i2 = 0;
        for (u45 u45Var : u45VarArrA) {
            String strC = u45Var.c();
            if ("long".equals(strC) || "double".equals(strC)) {
                i2++;
            }
        }
        if (u45VarArrA.length != this.b.length) {
            return null;
        }
        for (int i3 = 0; i3 < u45VarArrA.length; i3++) {
            if (!a(u45VarArrA[i3], this.b[i3].getName())) {
                return null;
            }
        }
        sy2 sy2Var = new sy2(!Modifier.isStatic(i) ? 1 : 0, u45VarArrA.length + i2);
        this.c = sy2Var;
        return sy2Var;
    }
}
