package com.amap.api.col.s;

import android.content.Context;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cq$1 extends el {
    final /* synthetic */ Context a;

    public cq$1(Context context) {
        this.a = context;
    }

    @Override // com.amap.api.col.s.el
    public final void a() {
        try {
            ct.b(this.a);
            ct.d(this.a);
            ct.c(this.a);
            dt.a(this.a);
            dr.a(this.a);
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            cs.c(th, "Lg", "proL");
        }
    }
}
