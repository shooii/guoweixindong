package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
abstract class bb {
    static float j = 1.0f;
    private static Method p = null;
    private static Method q = null;
    private static boolean r = false;
    private static boolean s = false;
    bb$b a;
    int b = 0;
    Matrix c = new Matrix();
    Matrix d = new Matrix();
    PointF e = new PointF();
    PointF f = new PointF();
    PointF g = new PointF();
    float h = 1.0f;
    float i = 1.0f;
    boolean k = false;
    boolean l = false;
    boolean m = false;
    public int n = 0;
    public long o = 0;

    public static bb$a a(Context context, bb$b bb_b) {
        bb$a bb_a = new bb$a();
        bb_a.a = bb_b;
        return bb_a;
    }

    private static void b(MotionEvent motionEvent) {
        if (s) {
            return;
        }
        s = true;
        try {
            Class<?> cls = motionEvent.getClass();
            Class cls2 = Integer.TYPE;
            p = cls.getMethod("getX", cls2);
            Method method = motionEvent.getClass().getMethod("getY", cls2);
            q = method;
            if (p == null || method == null) {
                return;
            }
            r = true;
        } catch (Exception e) {
            cm.a(e, "MutiTouchGestureDetector", "checkSDKForMuti");
        }
    }

    public static /* synthetic */ Method c() {
        return q;
    }

    public static /* synthetic */ boolean a() {
        return r;
    }

    public static /* synthetic */ void a(MotionEvent motionEvent) {
        b(motionEvent);
    }

    public static /* synthetic */ Method b() {
        return p;
    }
}
