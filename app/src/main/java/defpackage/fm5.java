package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fm5 extends gm5 {
    public int b;
    public long c;
    public String d;
    public Context e;

    public fm5(Context context, int i, String str, gm5 gm5Var) {
        super(gm5Var);
        this.b = i;
        this.d = str;
        this.e = context;
    }

    @Override // defpackage.gm5
    public final void b(boolean z) {
        super.b(z);
        if (z) {
            String str = this.d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.c = jCurrentTimeMillis;
            yj5.d(this.e, str, String.valueOf(jCurrentTimeMillis));
        }
    }

    @Override // defpackage.gm5
    public final boolean c() {
        if (this.c == 0) {
            String strA = yj5.a(this.e, this.d);
            this.c = TextUtils.isEmpty(strA) ? 0L : Long.parseLong(strA);
        }
        return System.currentTimeMillis() - this.c >= ((long) this.b);
    }
}
