package com.umeng.ccg;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c {
    public static final int A = 316;
    public static final int B = 401;
    public static final int C = 402;
    private static HandlerThread D = null;
    private static HashMap<Integer, c$a> E = null;
    private static final int F = 256;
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
    public static final int p = 301;
    public static final int q = 302;
    public static final int r = 303;
    public static final int s = 304;
    public static final int t = 305;
    public static final int u = 310;
    public static final int v = 311;
    public static final int w = 312;
    public static final int x = 313;
    public static final int y = 314;
    public static final int z = 315;

    private c() {
    }

    public static void a(Context context, int i2, int i3, c$a c_a, Object obj, long j2) {
        if (context == null || c_a == null) {
            return;
        }
        if (E == null) {
            E = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i3 / 100);
        if (!E.containsKey(numValueOf)) {
            E.put(numValueOf, c_a);
        }
        if (D == null || a == null) {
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
        HashMap<Integer, c$a> map = E;
        if (map == null) {
            return;
        }
        c$a c_a = map.containsKey(numValueOf) ? E.get(numValueOf) : null;
        if (c_a != null) {
            c_a.a(obj, i2);
        }
    }

    public static /* synthetic */ void a(Message message) {
        b(message);
    }

    public static void a(Context context, int i2, c$a c_a, Object obj) {
        a(context, 256, i2, c_a, obj, 0L);
    }

    public static void a(Context context, int i2, c$a c_a, Object obj, long j2) {
        a(context, 256, i2, c_a, obj, j2);
    }

    private static synchronized void a() {
        try {
            if (D == null) {
                HandlerThread handlerThread = new HandlerThread("ccg_dispatch");
                D = handlerThread;
                handlerThread.start();
                if (a == null) {
                    a = new c$1(D.getLooper());
                }
            }
        } catch (Throwable unused) {
        }
    }
}
