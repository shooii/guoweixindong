package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class wr2 implements vr2 {
    public final Map a;

    public wr2(Map map) {
        this.a = map;
    }

    @Override // defpackage.vr2
    public ek4 get(Class cls) {
        return (ek4) this.a.get(cls);
    }
}
