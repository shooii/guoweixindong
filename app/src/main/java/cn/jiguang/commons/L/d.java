package cn.jiguang.commons.L;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class d {
    private static volatile cn.jiguang.commons.p001c.g a;
    private static volatile long c;

    private static void a(Intent intent, cn.jiguang.commons.p001c.g gVar) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1 || intExtra2 <= 0) {
            gVar.a = -1;
        } else {
            gVar.a = Math.round((intExtra * 100.0f) / intExtra2);
        }
        gVar.c = intExtra2;
        int intExtra3 = intent.getIntExtra("status", -1);
        gVar.d = a(intExtra3);
        int intExtra4 = intent.getIntExtra("temperature", -1);
        if (intExtra4 == -1) {
            intExtra4 = -1;
        }
        gVar.e = intExtra4;
        int intExtra5 = intent.getIntExtra("voltage", -1);
        if (intExtra5 == -1) {
            intExtra5 = -1;
        }
        gVar.f = intExtra5;
        gVar.g = intExtra3 == 2 || intExtra3 == 5;
        int intExtra6 = intent.getIntExtra("plugged", -1);
        gVar.h = intExtra6 == 1 || intExtra6 == 2 || intExtra6 == 4;
        gVar.i = intExtra6;
    }

    public static cn.jiguang.commons.p001c.g c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (a != null && jCurrentTimeMillis - c < 5000) {
            return a;
        }
        cn.jiguang.commons.p001c.g gVarA = a();
        a = gVarA;
        c = jCurrentTimeMillis;
        return gVarA;
    }

    private static cn.jiguang.commons.p001c.g a() {
        String str;
        cn.jiguang.commons.p001c.g gVar = new cn.jiguang.commons.p001c.g();
        try {
            Context contextA = h.a();
            if (contextA == null) {
                str = "Context null, cannot get battery info";
            } else {
                Intent intentA = w.a(contextA, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), false);
                if (intentA != null) {
                    a(intentA, gVar);
                    return gVar;
                }
                str = "Failed to get battery status intent";
            }
            cn.jiguang.commons.w.a.f("BatteryUtils", str);
            return gVar;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("BatteryUtils", "Error fetching battery info: " + e.getMessage());
            return gVar;
        }
    }

    private static int a(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3 || i == 4) {
            return 1;
        }
        return i != 5 ? -1 : 3;
    }
}
