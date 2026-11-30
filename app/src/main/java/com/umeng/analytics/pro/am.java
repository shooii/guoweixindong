package com.umeng.analytics.pro;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class am {
    private String a;
    private boolean e = false;
    private int d = -1;
    private int c = -1;
    private int b = -1;

    public am(String str) {
        this.a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            boolean zContains = this.a.contains("-");
            String str = this.a;
            if (!zContains) {
                this.d = Integer.valueOf(str).intValue();
                this.e = false;
                return;
            }
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length == 2) {
                this.b = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                this.c = iIntValue;
                if (this.b < 1) {
                    this.b = 1;
                }
                if (iIntValue > 24) {
                    this.c = 24;
                }
            }
            this.e = true;
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i) {
        int i2;
        if (this.e) {
            int i3 = this.b;
            return i3 != -1 && (i2 = this.c) != -1 && i >= i3 && i <= i2;
        }
        int i4 = this.d;
        return i4 != -1 && i == i4;
    }
}
