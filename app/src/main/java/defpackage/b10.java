package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class b10 implements se {
    public final /* synthetic */ y00$d a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int c;

    public /* synthetic */ b10(y00$d y00_d, List list, int i) {
        this.a = y00_d;
        this.b = list;
        this.c = i;
    }

    @Override // defpackage.se
    public final yl2 apply(Object obj) {
        return y00$d.b(this.a, this.b, this.c, (TotalCaptureResult) obj);
    }
}
