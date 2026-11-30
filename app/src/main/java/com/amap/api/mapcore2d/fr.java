package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fr extends fu {
    private Context b;
    private boolean c;
    private int d;
    private int e;

    public fr(Context context, boolean z, int i, int i2) {
        this.b = context;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override // com.amap.api.mapcore2d.fu
    public void a(int i) {
        if (cu.r(this.b) == 1) {
            return;
        }
        String strA = db.a(System.currentTimeMillis(), "yyyyMMdd");
        String strA2 = dm.a(this.b, "iKey");
        if (!TextUtils.isEmpty(strA2)) {
            String[] strArrSplit = strA2.split("\\|");
            if (strArrSplit == null || strArrSplit.length < 2) {
                dm.b(this.b, "iKey");
            } else if (strA.equals(strArrSplit[0])) {
                i += Integer.parseInt(strArrSplit[1]);
            }
        }
        dm.a(this.b, "iKey", strA + "|" + i);
    }

    @Override // com.amap.api.mapcore2d.fu
    public int b() {
        int i;
        if (cu.r(this.b) == 1 || (i = this.d) <= 0) {
            i = Integer.MAX_VALUE;
        }
        fu fuVar = this.a;
        return fuVar != null ? Math.max(i, fuVar.b()) : i;
    }

    @Override // com.amap.api.mapcore2d.fu
    public boolean a() {
        if (cu.r(this.b) == 1) {
            return true;
        }
        if (!this.c) {
            return false;
        }
        String strA = dm.a(this.b, "iKey");
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !db.a(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.e;
        }
        dm.b(this.b, "iKey");
        return true;
    }
}
