package defpackage;

import java.awt.Color;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ml$a implements Function {
    public static final long a = wq1.a("rgb");
    public static final long b = wq1.a("r");
    public static final long c = wq1.a("g");
    public static final long d = wq1.a("b");

    public Color a(Map map) {
        Integer num = (Integer) map.get(Long.valueOf(a));
        if (num != null) {
            return new Color(num.intValue());
        }
        return new Color(((Integer) map.get(Long.valueOf(b))).intValue(), ((Integer) map.get(Long.valueOf(c))).intValue(), ((Integer) map.get(Long.valueOf(d))).intValue());
    }

    @Override // java.util.function.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((Map) obj);
    }
}
