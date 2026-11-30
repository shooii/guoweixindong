package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class i92 implements h92 {
    public final List a;
    public final Map b;

    public i92(List list, Map map) {
        this.a = list;
        this.b = map;
    }

    @Override // defpackage.h92
    public dl2 a(String str) {
        return (dl2) this.b.get(str);
    }

    @Override // defpackage.h92
    public List b() {
        return this.a;
    }
}
