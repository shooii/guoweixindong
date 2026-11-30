package com.amap.api.mapcore2d;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eb$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    public eb$1(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            dt dtVar = new dt(this.a, ed.c());
            List<ee> listB = dtVar.b(ee.a(this.b), ee.class);
            if (listB == null || listB.size() <= 0) {
                return;
            }
            for (ee eeVar : listB) {
                if (!this.c.equalsIgnoreCase(eeVar.d())) {
                    eb.b(this.a, dtVar, eeVar.a());
                }
            }
        } catch (Throwable th) {
            eh.a(th, "FileManager", "clearUnSuitableV");
        }
    }
}
