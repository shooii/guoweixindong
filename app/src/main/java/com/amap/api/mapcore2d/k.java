package com.amap.api.mapcore2d;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class k {
    private static float I = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static final float[] J = new float[101];
    private static final float[] K = new float[101];
    private static float O;
    private static float P;
    private float A;
    private float B;
    private boolean C;
    private Interpolator D;
    private boolean E;
    private float F;
    private int G;
    private float H;
    private float L;
    private final float M;
    private float N;
    private int a;
    private int b;
    private int c;
    private float d;
    private float e;
    private float f;
    private int g;
    private int h;
    private float i;
    private float j;
    private float k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private float r;
    private float s;
    private float t;
    private long u;
    private long v;
    private float w;
    private float x;
    private float y;
    private float z;

    static {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11 = BitmapDescriptorFactory.HUE_RED;
        int i = 0;
        float f12 = 0.0f;
        while (true) {
            float f13 = 1.0f;
            if (i >= 100) {
                float[] fArr = J;
                K[100] = 1.0f;
                fArr[100] = 1.0f;
                O = 8.0f;
                P = 1.0f;
                P = 1.0f / a(1.0f);
                return;
            }
            float f14 = i / 100.0f;
            float f15 = 1.0f;
            while (true) {
                f = ((f15 - f11) / 2.0f) + f11;
                f2 = f13 - f;
                f3 = f * 3.0f * f2;
                f4 = f * f * f;
                float f16 = (((f2 * 0.175f) + (f * 0.35000002f)) * f3) + f4;
                f5 = f13;
                f6 = f14;
                if (Math.abs(f16 - f14) < 1.0E-5d) {
                    break;
                }
                if (f16 > f6) {
                    f15 = f;
                } else {
                    f11 = f;
                }
                f13 = f5;
                f14 = f6;
            }
            J[i] = (f3 * ((f2 * 0.5f) + f)) + f4;
            float f17 = f5;
            while (true) {
                f7 = ((f17 - f12) / 2.0f) + f12;
                f8 = f5 - f7;
                f9 = f7 * 3.0f * f8;
                f10 = f7 * f7 * f7;
                float f18 = (((f8 * 0.5f) + f7) * f9) + f10;
                if (Math.abs(f18 - f6) < 1.0E-5d) {
                    break;
                } else if (f18 > f6) {
                    f17 = f7;
                } else {
                    f12 = f7;
                }
            }
            K[i] = (f9 * ((f8 * 0.175f) + (f7 * 0.35000002f))) + f10;
            i++;
        }
    }

    private k(Context context, Interpolator interpolator, boolean z) {
        this.H = ViewConfiguration.getScrollFriction();
        this.C = true;
        this.D = interpolator;
        this.M = context.getResources().getDisplayMetrics().density * 160.0f;
        this.L = b(ViewConfiguration.getScrollFriction());
        this.E = z;
        this.N = b(0.84f);
    }

    public static float a(float f) {
        float f2 = f * O;
        return (f2 < 1.0f ? f2 - (1.0f - ((float) Math.exp(-f2))) : 0.36787945f + ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f)) * P;
    }

    private float b(float f) {
        return this.M * 386.0878f * f;
    }

    public final int c() {
        return this.q;
    }

    public final float d() {
        return this.r;
    }

    public final float e() {
        return this.s;
    }

    public final float f() {
        return this.t;
    }

    public boolean g() {
        float f;
        float f2;
        if (this.C) {
            return false;
        }
        int iCurrentAnimationTimeMillis = (int) (AnimationUtils.currentAnimationTimeMillis() - this.u);
        long j = iCurrentAnimationTimeMillis;
        long j2 = this.v;
        if (j < j2) {
            int i = this.a;
            if (i == 1) {
                float f3 = iCurrentAnimationTimeMillis / j2;
                int i2 = (int) (f3 * 100.0f);
                if (i2 < 100) {
                    float f4 = i2 / 100.0f;
                    int i3 = i2 + 1;
                    float[] fArr = J;
                    float f5 = fArr[i2];
                    f2 = (fArr[i3] - f5) / ((i3 / 100.0f) - f4);
                    f = f5 + ((f3 - f4) * f2);
                } else {
                    f = 1.0f;
                    f2 = BitmapDescriptorFactory.HUE_RED;
                }
                this.F = ((f2 * this.G) / j2) * 1000.0f;
                int i4 = this.b;
                int iRound = i4 + Math.round((this.g - i4) * f);
                this.p = iRound;
                int iMin = Math.min(iRound, this.m);
                this.p = iMin;
                this.p = Math.max(iMin, this.l);
                int i5 = this.c;
                int iRound2 = i5 + Math.round(f * (this.h - i5));
                this.q = iRound2;
                int iMin2 = Math.min(iRound2, this.o);
                this.q = iMin2;
                int iMax = Math.max(iMin2, this.n);
                this.q = iMax;
                if (this.p == this.g && iMax == this.h) {
                    this.C = true;
                }
            } else if (i == 2) {
                float f6 = iCurrentAnimationTimeMillis * this.w;
                Interpolator interpolator = this.D;
                float fA = interpolator == null ? a(f6) : interpolator.getInterpolation(f6);
                this.p = this.b + Math.round(this.x * fA);
                this.q = this.c + Math.round(this.y * fA);
                this.r = this.d + (this.z * fA);
                this.s = this.e + (this.A * fA);
                this.t = this.f + (fA * this.B);
            }
        } else {
            this.p = this.g;
            this.q = this.h;
            this.r = this.i;
            this.s = this.j;
            this.t = this.k;
            this.C = true;
        }
        return true;
    }

    public final int h() {
        return this.a;
    }

    public final int b() {
        return this.p;
    }

    public final void a(boolean z) {
        this.C = z;
    }

    public final boolean a() {
        return this.C;
    }

    private k(Context context, Interpolator interpolator) {
        this(context, interpolator, context.getApplicationInfo().targetSdkVersion >= 11);
    }

    public k(Context context) {
        this(context, null);
    }
}
