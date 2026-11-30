package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class kq5$b extends ThreadLocal {
    public static Charset a() {
        return Charset.forName("UTF-8");
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        return a();
    }
}
