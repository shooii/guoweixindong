package com.huawei.hms.hatool;

import com.huawei.hms.framework.common.BundleUtil;
import java.util.Calendar;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p0$a {
    String a = UUID.randomUUID().toString().replace("-", "");
    boolean b;
    private long c;
    final /* synthetic */ p0 d;

    public p0$a(p0 p0Var, long j) {
        this.d = p0Var;
        this.a += BundleUtil.UNDERLINE_TAG + j;
        this.c = j;
        this.b = true;
        p0.a(p0Var, false);
    }

    private void b(long j) {
        v.c("hmsSdk", "getNewSession() session is flush!");
        String string = UUID.randomUUID().toString();
        this.a = string;
        this.a = string.replace("-", "");
        this.a += BundleUtil.UNDERLINE_TAG + j;
        this.c = j;
        this.b = true;
    }

    public void a(long j) {
        if (p0.a(this.d)) {
            p0.a(this.d, false);
            b(j);
        } else if (b(this.c, j) || a(this.c, j)) {
            b(j);
        } else {
            this.c = j;
            this.b = false;
        }
    }

    private boolean a(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
    }

    private boolean b(long j, long j2) {
        return j2 - j >= p0.b(this.d);
    }
}
