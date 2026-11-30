package defpackage;

import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class iv4$a implements BiFunction {
    public boolean a = true;
    public final /* synthetic */ StringBuilder b;
    public final /* synthetic */ iv4 c;

    public iv4$a(iv4 iv4Var, StringBuilder sb) {
        this.c = iv4Var;
        this.b = sb;
    }

    public Boolean a(Long l, Integer num) {
        if (this.a) {
            this.a = false;
        } else {
            this.b.append(", ");
        }
        this.b.append(l);
        this.b.append("=");
        this.b.append(num);
        return Boolean.TRUE;
    }

    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
        return a((Long) obj, (Integer) obj2);
    }
}
