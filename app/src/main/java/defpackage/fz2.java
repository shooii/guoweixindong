package defpackage;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class fz2 implements BiConsumer {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ rz2$d c;

    public /* synthetic */ fz2(String str, String str2, rz2$d rz2_d) {
        this.a = str;
        this.b = str2;
        this.c = rz2_d;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        rz2.t(this.a, this.b, this.c, (String) obj, (String) obj2);
    }
}
