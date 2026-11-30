package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class zo5$a implements Comparator {
    public final /* synthetic */ zo5 a;

    public zo5$a(zo5 zo5Var) {
        this.a = zo5Var;
    }

    public final int a(String str, String str2) {
        return zo5.a(((zo5$c) zo5.b(this.a).get(str2)).c, ((zo5$c) zo5.b(this.a).get(str)).c);
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return a((String) obj, (String) obj2);
    }
}
