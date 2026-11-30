package com.amap.api.maps2d;

import android.content.Context;
import com.amap.api.mapcore2d.cp;
import com.amap.api.mapcore2d.cs;
import com.amap.api.mapcore2d.da$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AMapUtils$a extends Thread {
    String a;
    Context b;

    public AMapUtils$a(String str, Context context) {
        this.a = str;
        if (context != null) {
            this.b = context.getApplicationContext();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (this.b != null) {
            try {
                cs.a(this.b, new da$a(this.a, "6.0.0", "AMAP_SDK_Android_2DMap_6.0.0").a(new String[]{"com.amap.api.maps"}).a());
                interrupt();
            } catch (cp e) {
                e.printStackTrace();
            }
        }
    }
}
