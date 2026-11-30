package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cm {
    public static Handler a = null;
    public static final int b = 101;
    public static final int c = 102;
    public static final int d = 103;
    public static final int e = 104;
    public static final int f = 105;
    public static final int g = 106;
    public static final int h = 107;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 201;
    public static final int m = 202;
    public static final int n = 203;
    public static final int o = 204;
    public static final int p = 305;
    public static final int q = 306;
    private static HandlerThread r = null;
    private static HashMap<Integer, cm$a> s = null;
    private static final int t = 256;

    private cm() {
    }

    public static void a(Context context, int i2, int i3, cm$a cm_a, Object obj, long j2) {
        if (context == null || cm_a == null) {
            return;
        }
        if (s == null) {
            s = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i3 / 100);
        if (!s.containsKey(numValueOf)) {
            s.put(numValueOf, cm_a);
        }
        if (r == null || a == null) {
            a();
        }
        try {
            Handler handler = a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i2;
                messageObtainMessage.arg1 = i3;
                messageObtainMessage.obj = obj;
                a.sendMessageDelayed(messageObtainMessage, j2);
            }
        } catch (Throwable unused) {
        }
    }

    private static void b(Message message) {
        int i2 = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i2 / 100);
        HashMap<Integer, cm$a> map = s;
        if (map == null) {
            return;
        }
        cm$a cm_a = map.containsKey(numValueOf) ? s.get(numValueOf) : null;
        if (cm_a != null) {
            cm_a.a(obj, i2);
        }
    }

    public static /* synthetic */ void a(Message message) {
        b(message);
    }

    public static void a(Context context, int i2, cm$a cm_a, Object obj) {
        a(context, 256, i2, cm_a, obj, 0L);
    }

    public static void a(Context context, int i2, cm$a cm_a, Object obj, long j2) {
        a(context, 256, i2, cm_a, obj, j2);
    }

    private static synchronized void a() {
        try {
            if (r == null) {
                HandlerThread handlerThread = new HandlerThread("ncc_dispatch");
                r = handlerThread;
                handlerThread.start();
                if (a == null) {
                    a = new cm$1(r.getLooper());
                }
            }
        } catch (Throwable unused) {
        }
    }
}
