package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class wq5$a extends km5 {
    public final /* synthetic */ Context b;

    public wq5$a(Context context) {
        this.b = context;
    }

    @Override // defpackage.km5
    public final void a() {
        try {
            Map mapB = wq5.f.b();
            String strA = wq5.f.a(wq5.D(this.b), "", "", wq5.R());
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            al5.b();
            String strA2 = wq5.f.a(this.b, new String(al5.c(wq5.f.a(strA.getBytes(), mapB)).a));
            if (TextUtils.isEmpty(strA2)) {
                return;
            }
            wq5.b = strA2;
        } catch (Throwable unused) {
        }
    }
}
