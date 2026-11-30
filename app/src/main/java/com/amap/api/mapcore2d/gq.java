package com.amap.api.mapcore2d;

import android.content.Context;
import cn.jpush.android.service.WakedResultReceiver;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gq {
    private static gq b;
    er a;
    private Context c;
    private int d = 0;
    private int e = gu.f;
    private boolean f = false;
    private int g = 0;

    private gq(Context context) {
        this.a = null;
        this.c = null;
        try {
            cw.a().a(context);
        } catch (Throwable unused) {
        }
        this.c = context;
        this.a = er.a();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x00bf A[Catch: all -> 0x00f8, TRY_ENTER, TryCatch #1 {all -> 0x00f8, blocks: (B:4:0x0014, B:13:0x00c5, B:15:0x00cc, B:17:0x00dd, B:19:0x00e3, B:21:0x00eb, B:11:0x00bf), top: B:28:0x0014 }] */
    public final gr a(Context context, byte[] bArr, String str) {
        String str2;
        try {
            HashMap map = new HashMap(16);
            gr grVar = new gr(context, gu.b());
            try {
                map.put("Content-Type", "application/octet-stream");
                map.put("Accept-Encoding", "gzip");
                map.put("gzipped", WakedResultReceiver.CONTEXT_KEY);
                map.put("Connection", "Keep-Alive");
                map.put("User-Agent", "AMAP_Location_SDK_Android 4.7.0");
                map.put("KEY", cq.f(context));
                map.put("enginever", "5.1");
                String strA = ct.a();
                String strA2 = ct.a(context, strA, "key=" + cq.f(context));
                map.put("ts", strA);
                map.put("scode", strA2);
                map.put("encr", WakedResultReceiver.CONTEXT_KEY);
                grVar.b(map);
                grVar.r();
                grVar.a(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "4.7.0", "loc", 3));
                grVar.q();
                grVar.b(str);
                grVar.b(gy.a(bArr));
                grVar.a(cy.a(context));
                HashMap map2 = new HashMap(16);
                map2.put("output", "bin");
                map2.put("policy", "3103");
                int i = this.g;
                if (i == 0) {
                    map2.remove("custom");
                } else {
                    if (i == 1) {
                        str2 = "language:cn";
                    } else if (i != 2) {
                        map2.remove("custom");
                    } else {
                        str2 = "language:en";
                    }
                    map2.put("custom", str2);
                }
                grVar.a(map2);
                grVar.a(this.e);
                grVar.b(this.e);
                if ((this.f || gy.e(context)) && str.startsWith("http:")) {
                    grVar.b(grVar.h().replace("https:", "https:"));
                }
                return grVar;
            } catch (Throwable unused) {
                return grVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static gq a(Context context) {
        gq gqVar = b;
        if (gqVar != null) {
            return gqVar;
        }
        gq gqVar2 = new gq(context);
        b = gqVar2;
        return gqVar2;
    }

    public final ey a(gr grVar) throws Throwable {
        long jB = gy.b();
        ey eyVarA = this.a.a(grVar, this.f || gy.e(this.c));
        this.d = Long.valueOf(gy.b() - jB).intValue();
        return eyVarA;
    }

    public final void a(long j, boolean z) {
        try {
            this.f = z;
            try {
                cw.a().a(z);
            } catch (Throwable unused) {
            }
            this.e = Long.valueOf(j).intValue();
            this.g = 0;
        } catch (Throwable th) {
            gu.a(th, "LocNetManager", "setOption");
        }
    }
}
