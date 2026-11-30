package com.amap.api.mapcore2d;

import android.graphics.PointF;
import android.view.MotionEvent;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.utils.BluetoothUtils;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bb$a extends bb {
    float p;
    float q;
    float r;
    float s;
    long t = 0;
    int u = 0;
    int v = 0;
    private long w = 0;

    private float b(MotionEvent motionEvent) {
        float fFloatValue;
        float fFloatValue2 = BitmapDescriptorFactory.HUE_RED;
        try {
            fFloatValue = ((Float) bb.b().invoke(motionEvent, 0)).floatValue() - ((Float) bb.b().invoke(motionEvent, 1)).floatValue();
        } catch (IllegalAccessException e) {
            cm.a(e, "MutiTouchGestureDetector", "distance");
            fFloatValue = 0.0f;
        } catch (IllegalArgumentException e2) {
            cm.a(e2, "MutiTouchGestureDetector", "distance");
            fFloatValue = 0.0f;
        } catch (InvocationTargetException e3) {
            cm.a(e3, "MutiTouchGestureDetector", "distance");
            fFloatValue = 0.0f;
        }
        try {
            fFloatValue2 = ((Float) bb.c().invoke(motionEvent, 0)).floatValue() - ((Float) bb.c().invoke(motionEvent, 1)).floatValue();
        } catch (IllegalAccessException e4) {
            cm.a(e4, "MutiTouchGestureDetector", "distance");
        } catch (IllegalArgumentException e5) {
            cm.a(e5, "MutiTouchGestureDetector", "distance");
        } catch (InvocationTargetException e6) {
            cm.a(e6, "MutiTouchGestureDetector", "distance");
        }
        return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    public boolean a(MotionEvent motionEvent, int i, int i2) {
        int i3;
        this.u = i;
        this.v = i2;
        bb.a(motionEvent);
        if (!bb.a()) {
            return false;
        }
        int action = motionEvent.getAction() & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        if (action == 0) {
            this.t = motionEvent.getEventTime();
            this.p = motionEvent.getX();
            this.q = motionEvent.getY();
            this.d.set(this.c);
            this.e.set(this.p, this.q);
            this.b = 1;
            return false;
        }
        if (action == 1) {
            this.o = motionEvent.getEventTime();
            this.k = false;
            this.b = 0;
            return false;
        }
        if (action == 2) {
            int i4 = this.b;
            if (i4 == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.c.set(this.d);
                this.c.postTranslate(motionEvent.getX() - this.e.x, motionEvent.getY() - this.e.y);
                boolean zA = this.a.a(x - this.p, y - this.q);
                this.p = x;
                this.q = y;
                boolean zA2 = this.a.a(this.c) | zA;
                if (motionEvent.getEventTime() - this.t < 30) {
                    return true;
                }
                return zA2;
            }
            if (i4 == 2) {
                float fB = b(motionEvent);
                this.i = 1.0f;
                long eventTime = motionEvent.getEventTime();
                if (fB > 10.0f && Math.abs(fB - this.h) > 5.0f && eventTime - this.w > 10) {
                    this.w = eventTime;
                    this.i = fB / this.h;
                    bb.j = 1.0f;
                    this.h = fB;
                    a(this.g, motionEvent);
                    bb$b bb_b = this.a;
                    PointF pointF = this.g;
                    boolean zA3 = bb_b.a(pointF.x - this.r, pointF.y - this.s);
                    PointF pointF2 = this.g;
                    this.r = pointF2.x;
                    this.s = pointF2.y;
                    boolean zA4 = zA3 | this.a.a(this.i, this.f);
                    this.l = true;
                    return zA4;
                }
            }
        } else if (action == 3) {
            i3 = this.n - 1;
            this.n = i3;
            if (i3 < 0) {
                this.n = 0;
                i3 = 0;
            }
            if (i3 == 1) {
                this.m = true;
                this.b = 2;
            }
            if (i3 == 0) {
                a(this.f, motionEvent);
                this.l = false;
                this.m = false;
                if (this.k) {
                    boolean zB = this.a.b(this.i, this.f);
                    this.b = 0;
                    return zB;
                }
            }
        } else if (action == 5) {
            int i5 = this.n + 1;
            this.n = i5;
            if (i5 == 1) {
                this.m = true;
                bb.j = 1.0f;
                float fB2 = b(motionEvent);
                this.h = fB2;
                if (fB2 > 10.0f) {
                    this.c.reset();
                    this.d.reset();
                    this.d.set(this.c);
                    a(this.f, motionEvent);
                    this.b = 2;
                    this.k = true;
                    boolean zA5 = this.a.a(this.e);
                    PointF pointF3 = this.f;
                    this.r = pointF3.x;
                    this.s = pointF3.y;
                    return zA5;
                }
            }
        } else if (action == 6) {
            i3 = this.n - 1;
            this.n = i3;
            if (i3 < 0) {
                this.n = 0;
                i3 = 0;
            }
            if (i3 == 1) {
                this.m = true;
                this.b = 2;
            }
            if (i3 == 0) {
                a(this.f, motionEvent);
                this.l = false;
                this.m = false;
                if (this.k) {
                    boolean zB2 = this.a.b(this.i, this.f);
                    this.b = 0;
                    return zB2;
                }
            }
        }
        return false;
    }

    private void a(PointF pointF, MotionEvent motionEvent) {
        float fFloatValue;
        int i;
        float fFloatValue2 = BitmapDescriptorFactory.HUE_RED;
        try {
            fFloatValue = ((Float) bb.b().invoke(motionEvent, 0)).floatValue() + ((Float) bb.b().invoke(motionEvent, 1)).floatValue();
        } catch (IllegalAccessException e) {
            cm.a(e, "MutiTouchGestureDetector", "midPoint");
            fFloatValue = 0.0f;
        } catch (IllegalArgumentException e2) {
            cm.a(e2, "MutiTouchGestureDetector", "midPoint");
            fFloatValue = 0.0f;
        } catch (InvocationTargetException e3) {
            cm.a(e3, "MutiTouchGestureDetector", "midPoint");
            fFloatValue = 0.0f;
        }
        try {
            fFloatValue2 = ((Float) bb.c().invoke(motionEvent, 0)).floatValue() + ((Float) bb.c().invoke(motionEvent, 1)).floatValue();
        } catch (Throwable th) {
            cm.a(th, "MutiTouchGestureDetector", "midPoint");
        }
        int i2 = this.u;
        if (i2 != 0 && (i = this.v) != 0) {
            fFloatValue = i2;
            fFloatValue2 = i;
        }
        pointF.set(fFloatValue / 2.0f, fFloatValue2 / 2.0f);
    }
}
