package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sl5 extends am5 {
    public Context c;
    public String d;
    public ok5 e;
    public Object[] f;

    public sl5(Context context, am5 am5Var, ok5 ok5Var, String str, Object... objArr) {
        super(am5Var);
        this.c = context;
        this.d = str;
        this.e = ok5Var;
        this.f = objArr;
    }

    @Override // defpackage.am5
    public final byte[] b(byte[] bArr) {
        String strF = fr5.f(bArr);
        if (TextUtils.isEmpty(strF)) {
            return null;
        }
        return fr5.n("{\"pinfo\":\"" + fr5.f(this.e.b(fr5.n(d()))) + "\",\"els\":[" + strF + "]}");
    }

    public final String d() {
        try {
            return String.format(fr5.t(this.d), this.f);
        } catch (Throwable th) {
            th.printStackTrace();
            ak5.l(th, "ofm", "gpj");
            return "";
        }
    }
}
