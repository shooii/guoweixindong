package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dm5 extends gm5 {
    public Context c;
    public boolean d;
    public int e;
    public int f;
    public String b = "iKey";
    public int g = 0;

    public dm5(Context context, boolean z, int i, int i2, String str) {
        f(context, z, i, i2, str, 0);
    }

    @Override // defpackage.gm5
    public final void a(int i) {
        if (wq5.K(this.c) == 1) {
            return;
        }
        String strB = fr5.b(System.currentTimeMillis(), "yyyyMMdd");
        String strA = yj5.a(this.c, this.b);
        if (!TextUtils.isEmpty(strA)) {
            String[] strArrSplit = strA.split("\\|");
            if (strArrSplit == null || strArrSplit.length < 2) {
                yj5.g(this.c, this.b);
            } else if (strB.equals(strArrSplit[0])) {
                i += Integer.parseInt(strArrSplit[1]);
            }
        }
        yj5.d(this.c, this.b, strB + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i);
    }

    @Override // defpackage.gm5
    public final boolean c() {
        if (wq5.K(this.c) == 1) {
            return true;
        }
        if (!this.d) {
            return false;
        }
        String strA = yj5.a(this.c, this.b);
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !fr5.b(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f;
        }
        yj5.g(this.c, this.b);
        return true;
    }

    @Override // defpackage.gm5
    public final int d() {
        int i;
        if ((wq5.K(this.c) == 1 || (i = this.e) <= 0) && ((i = this.g) <= 0 || i >= Integer.MAX_VALUE)) {
            i = Integer.MAX_VALUE;
        }
        gm5 gm5Var = this.a;
        return gm5Var != null ? Math.max(i, gm5Var.d()) : i;
    }

    public final void f(Context context, boolean z, int i, int i2, String str, int i3) {
        this.c = context;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.b = str;
        this.g = i3;
    }

    public dm5(Context context, boolean z, int i, int i2, String str, int i3) {
        f(context, z, i, i2, str, i3);
    }
}
