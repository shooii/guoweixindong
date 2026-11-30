package cn.jpush.android.s;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.View$OnTouchListener;
import android.view.ViewConfiguration;
import android.view.ViewGroup$LayoutParams;
import cn.jpush.android.helper.Logger;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b implements View$OnTouchListener {
    private int a;
    private int b;
    private int c;
    private long d;
    private View e;
    private b$a f;
    private int g = 1;
    private int h = 1;
    private float i;
    private float j;
    private boolean k;
    private int l;
    private Object m;
    private VelocityTracker n;
    private float o;
    private float p;
    private int q;

    public b(cn.jpush.android.u.b bVar, Object obj, int i, b$a b_a) {
        View viewE = bVar.e();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(viewE.getContext());
        this.a = viewConfiguration.getScaledTouchSlop();
        this.b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.d = 500L;
        this.e = viewE;
        this.q = i;
        this.m = obj;
        this.f = b_a;
    }

    private void a(float f, float f2, AnimatorListenerAdapter animatorListenerAdapter) {
        try {
            float fA = a();
            float f3 = f - fA;
            float alpha = this.e.getAlpha();
            float f4 = f2 - alpha;
            Logger.i("InAppSWTouchListener", "animateTo, beginTranslation: " + fA + ", translationDiff: " + f3 + ", beginAlpha: , alphaDiff: " + f4);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(this.d);
                valueAnimatorOfFloat.addUpdateListener(new b$2(this, fA, f3, alpha, f4));
                if (animatorListenerAdapter != null) {
                    valueAnimatorOfFloat.addListener(animatorListenerAdapter);
                }
                valueAnimatorOfFloat.start();
            }
        } catch (Throwable th) {
            Logger.w("InAppSWTouchListener", "[animateTo] failed" + th.getMessage());
        }
    }

    private void c() {
        try {
            View view = this.e;
            if (view != null) {
                ViewGroup$LayoutParams layoutParams = view.getLayoutParams();
                this.e.getHeight();
                int width = this.e.getWidth();
                ValueAnimator duration = ValueAnimator.ofInt(width, 1).setDuration(this.d);
                duration.addListener(new b$3(this, layoutParams, width));
                duration.addUpdateListener(new b$4(this, layoutParams));
                duration.start();
            }
        } catch (Throwable th) {
            Logger.w("InAppSWTouchListener", "[performDismiss] failed." + th.getMessage());
        }
    }

    public static /* synthetic */ Object d(b bVar) {
        return bVar.m;
    }

    public void b() {
        a(BitmapDescriptorFactory.HUE_RED, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0083 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x000c, B:8:0x0018, B:16:0x0029, B:19:0x002f, B:68:0x0124, B:20:0x003c, B:21:0x0040, B:24:0x0046, B:26:0x0064, B:28:0x0071, B:37:0x0083, B:42:0x008d, B:43:0x00ae, B:45:0x00b2, B:47:0x00d5, B:50:0x00db, B:52:0x00fa, B:60:0x010a, B:64:0x0115, B:66:0x0119, B:67:0x011c, B:61:0x010e, B:63:0x0112, B:69:0x0128, B:71:0x0138, B:73:0x0140), top: B:77:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:3:0x0001, B:5:0x000c, B:8:0x0018, B:16:0x0029, B:19:0x002f, B:68:0x0124, B:20:0x003c, B:21:0x0040, B:24:0x0046, B:26:0x0064, B:28:0x0071, B:37:0x0083, B:42:0x008d, B:43:0x00ae, B:45:0x00b2, B:47:0x00d5, B:50:0x00db, B:52:0x00fa, B:60:0x010a, B:64:0x0115, B:66:0x0119, B:67:0x011c, B:61:0x010e, B:63:0x0112, B:69:0x0128, B:71:0x0138, B:73:0x0140), top: B:77:0x0001 }] */
    @Override // android.view.View$OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        int i;
        VelocityTracker velocityTracker;
        try {
            motionEvent.offsetLocation(BitmapDescriptorFactory.HUE_RED, this.p);
            if (this.h < 2) {
                this.h = this.e.getHeight();
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.i = motionEvent.getRawX();
                this.j = motionEvent.getRawY();
                b$a b_a = this.f;
                if (b_a != null && b_a.a(this.m)) {
                    VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
                    this.n = velocityTrackerObtain;
                    velocityTrackerObtain.addMovement(motionEvent);
                }
                return false;
            }
            boolean z2 = true;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    VelocityTracker velocityTracker2 = this.n;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                        float rawX = motionEvent.getRawX() - this.i;
                        float rawY = motionEvent.getRawY() - this.j;
                        if (Math.abs(rawY) > this.a && Math.abs(rawX) < Math.abs(rawY) / 2.0f) {
                            int i2 = this.q;
                            if (i2 == 0) {
                                if (rawY <= BitmapDescriptorFactory.HUE_RED) {
                                    this.k = true;
                                    i = this.a;
                                    if (rawY <= BitmapDescriptorFactory.HUE_RED) {
                                        i = -i;
                                    }
                                    this.l = i;
                                    this.e.getParent().requestDisallowInterceptTouchEvent(true);
                                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                                    motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                                    this.e.onTouchEvent(motionEventObtain);
                                    motionEventObtain.recycle();
                                    if (this.k) {
                                        this.p = rawY;
                                        a(rawY - this.l);
                                        b(Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, 1.0f - ((Math.abs(rawY) * 2.0f) / this.h))));
                                        return true;
                                    }
                                }
                            } else if (i2 != 1 || rawY >= BitmapDescriptorFactory.HUE_RED) {
                                this.k = true;
                                i = this.a;
                                if (rawY <= BitmapDescriptorFactory.HUE_RED) {
                                    i = -i;
                                }
                                this.l = i;
                                this.e.getParent().requestDisallowInterceptTouchEvent(true);
                                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                                motionEventObtain2.setAction((motionEvent.getActionIndex() << 8) | 3);
                                this.e.onTouchEvent(motionEventObtain2);
                                motionEventObtain2.recycle();
                                if (this.k) {
                                    this.p = rawY;
                                    a(rawY - this.l);
                                    b(Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, 1.0f - ((Math.abs(rawY) * 2.0f) / this.h))));
                                    return true;
                                }
                            }
                        } else if (this.k) {
                            this.p = rawY;
                            a(rawY - this.l);
                            b(Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, 1.0f - ((Math.abs(rawY) * 2.0f) / this.h))));
                            return true;
                        }
                    }
                } else if (actionMasked == 3 && (velocityTracker = this.n) != null) {
                    velocityTracker.recycle();
                    this.n = null;
                    this.o = BitmapDescriptorFactory.HUE_RED;
                    this.p = BitmapDescriptorFactory.HUE_RED;
                    this.i = BitmapDescriptorFactory.HUE_RED;
                    this.j = BitmapDescriptorFactory.HUE_RED;
                    this.k = false;
                }
            } else if (this.n != null) {
                float rawY2 = motionEvent.getRawY() - this.i;
                this.n.addMovement(motionEvent);
                this.n.computeCurrentVelocity(1000);
                if (Math.abs(rawY2) <= this.h / 2 || !this.k) {
                    z = false;
                    z2 = false;
                } else {
                    z = rawY2 < BitmapDescriptorFactory.HUE_RED;
                }
                if (z2) {
                    a(z);
                } else if (this.k) {
                    b();
                }
                VelocityTracker velocityTracker3 = this.n;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                }
                this.n = null;
                this.o = BitmapDescriptorFactory.HUE_RED;
                this.p = BitmapDescriptorFactory.HUE_RED;
                this.i = BitmapDescriptorFactory.HUE_RED;
                this.j = BitmapDescriptorFactory.HUE_RED;
                this.k = false;
            }
            return false;
        } catch (Throwable th) {
            Logger.w("InAppSWTouchListener", "onTouch error." + th.getMessage());
        }
    }

    public static /* synthetic */ b$a b(b bVar) {
        return bVar.f;
    }

    public void b(float f) {
        this.e.setAlpha(f);
    }

    public static /* synthetic */ View c(b bVar) {
        return bVar.e;
    }

    public void a(float f) {
        this.e.setTranslationY(f);
    }

    public float a() {
        return this.e.getTranslationY();
    }

    public static /* synthetic */ void a(b bVar) {
        bVar.c();
    }

    public void a(boolean z) {
        int i = this.h;
        if (z) {
            i = -i;
        }
        Logger.d("InAppSWTouchListener", "[startDismissAnimationY] dismissTop: " + z + ", viewHeight: " + this.h);
        a((float) i, BitmapDescriptorFactory.HUE_RED, new b$1(this));
    }
}
