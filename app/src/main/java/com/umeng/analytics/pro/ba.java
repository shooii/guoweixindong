package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ba {
    public static Handler a = null;
    public static final int b = 101;
    private static HandlerThread c = null;
    private static HashMap<Integer, ba$a> d = null;
    private static final int e = 256;

    private ba() {
    }

    public static void a(Context context, int i, int i2, ba$a ba_a, Object obj, long j) {
        if (context == null || ba_a == null) {
            return;
        }
        if (d == null) {
            d = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i2 / 100);
        if (!d.containsKey(numValueOf)) {
            d.put(numValueOf, ba_a);
        }
        if (c == null || a == null) {
            a();
        }
        try {
            Handler handler = a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i;
                messageObtainMessage.arg1 = i2;
                messageObtainMessage.obj = obj;
                a.sendMessageDelayed(messageObtainMessage, j);
            }
        } catch (Throwable unused) {
        }
    }

    private static void b(Message message) {
        int i = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i / 100);
        HashMap<Integer, ba$a> map = d;
        if (map == null) {
            return;
        }
        ba$a ba_a = map.containsKey(numValueOf) ? d.get(numValueOf) : null;
        if (ba_a != null) {
            ba_a.a(obj, i);
        }
    }

    public static /* synthetic */ void a(Message message) {
        b(message);
    }

    public static void a(Context context, int i, ba$a ba_a, Object obj) {
        a(context, 256, i, ba_a, obj, 0L);
    }

    public static void a(Context context, int i, ba$a ba_a, Object obj, long j) {
        a(context, 256, i, ba_a, obj, j);
    }

    private static synchronized void a() {
        try {
            if (c == null) {
                HandlerThread handlerThread = new HandlerThread("ck_dispatch");
                c = handlerThread;
                handlerThread.start();
                if (a == null) {
                    a = new ba$1(c.getLooper());
                }
            }
        } catch (Throwable unused) {
        }
    }
}
