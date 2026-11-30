package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.graphics.PointF;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class av {
    az$c p;
    public int a = 256;
    public int b = 256;
    float c = 1.0f;
    private double q = 116.39716d;
    private double r = 39.91669d;
    public double d = 156543.0339d;
    int e = 0;
    double f = -2.003750834E7d;
    double g = 2.003750834E7d;
    public int h = q.d;
    public int i = q.c;
    public float j = 10.0f;
    public double k = 0.0d;
    public w l = null;
    public w m = null;
    public Point n = null;
    public av$a o = null;
    private double s = 0.01745329251994329d;

    public av(az$c az_c) {
        this.p = az_c;
    }

    private double[] b(PointF pointF, PointF pointF2) {
        double d = this.k;
        w wVarB = b(pointF, this.l, this.n, d, this.o);
        w wVarB2 = b(pointF2, this.l, this.n, d, this.o);
        double dE = wVarB2.e() - wVarB.e();
        double dF = wVarB2.f() - wVarB.f();
        double dE2 = this.l.e() + dE;
        double dF2 = this.l.f() + dF;
        while (true) {
            av$a av_a = this.o;
            float f = av_a.a;
            if (dE2 >= f) {
                break;
            }
            dE2 += (double) (av_a.b - f);
        }
        while (true) {
            av$a av_a2 = this.o;
            float f2 = av_a2.b;
            if (dE2 <= f2) {
                break;
            }
            dE2 -= (double) (f2 - av_a2.a);
        }
        while (true) {
            av$a av_a3 = this.o;
            float f3 = av_a3.d;
            if (dF2 >= f3) {
                break;
            }
            dF2 += (double) (av_a3.c - f3);
        }
        while (true) {
            av$a av_a4 = this.o;
            float f4 = av_a4.c;
            if (dF2 <= f4) {
                return new double[]{dE2, dF2};
            }
            dF2 -= (double) (f4 - av_a4.d);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x007b  */
    /* JADX WARN: Code duplicated, block: B:16:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce A[Catch: Error -> 0x009d, TryCatch #0 {Error -> 0x009d, blocks: (B:14:0x0085, B:18:0x008e, B:21:0x00a0, B:25:0x00b1, B:26:0x00bf, B:27:0x00c4, B:28:0x00ca, B:30:0x00ce, B:34:0x00df, B:35:0x00ed, B:39:0x00fd), top: B:46:0x0085 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00de  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x011b A[LOOP:0: B:10:0x0072->B:45:0x011b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c4 A[EDGE_INSN: B:49:0x00c4->B:27:0x00c4 BREAK  A[LOOP:1: B:11:0x0077->B:26:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x010b A[SYNTHETIC] */
    public ArrayList<bs> a(w wVar, int i, int i2, int i3) {
        double d;
        int i4;
        int i5;
        double d2;
        PointF pointFA;
        ArrayList<bs> arrayList;
        int i6;
        int i7;
        int i8;
        boolean z;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        PointF pointFA2;
        int i14;
        PointF pointFA3;
        int i15;
        PointF pointFA4;
        int i16;
        PointF pointFA5;
        double d3 = this.k;
        double dE = wVar.e();
        double d4 = this.f;
        int i17 = this.a;
        int i18 = (int) ((dE - d4) / (((double) i17) * d3));
        double d5 = (((double) (i17 * i18)) * d3) + d4;
        int i19 = this.e;
        if (i19 == 0) {
            double dF = this.g - wVar.f();
            int i20 = this.a;
            i5 = (int) (dF / (((double) i20) * d3));
            d2 = this.g - (((double) (i20 * i5)) * d3);
        } else {
            if (i19 == 1) {
                double dF2 = wVar.f() - this.g;
                int i21 = this.a;
                i5 = (int) (dF2 / (((double) i21) * d3));
                d2 = ((double) ((i5 + 1) * i21)) * d3;
            } else {
                d = 0.0d;
                i4 = 0;
            }
            pointFA = a(new w(d, d5, false), wVar, this.n, d3);
            bs bsVar = new bs(i18, i4, b(), -1);
            bsVar.g = pointFA;
            arrayList = new ArrayList<>();
            arrayList.add(bsVar);
            i6 = 1;
            while (true) {
                i7 = i18 - i6;
                i8 = i7;
                z = false;
                while (true) {
                    i9 = i18 + i6;
                    if (i8 <= i9) {
                        break;
                    }
                    i15 = i4 + i6;
                    int i22 = i4;
                    int i23 = i18;
                    try {
                        pointFA4 = a(i8, i15, i23, i22, pointFA, i2, i3);
                        if (pointFA4 != null) {
                            if (!z) {
                                z = true;
                            }
                            bs bsVar2 = new bs(i8, i15, b(), -1);
                            bsVar2.g = pointFA4;
                            arrayList.add(bsVar2);
                        }
                        i16 = i22 - i6;
                        pointFA5 = a(i8, i16, i23, i22, pointFA, i2, i3);
                        if (pointFA5 == null) {
                            if (!z) {
                                z = true;
                            }
                            bs bsVar3 = new bs(i8, i16, b(), -1);
                            bsVar3.g = pointFA5;
                            arrayList.add(bsVar3);
                        }
                        i8++;
                        i18 = i23;
                        i4 = i22;
                    } catch (Error e) {
                        cm.a(e, "MapProjection", "getTilesInDomain");
                        return arrayList;
                    }
                }
                i10 = i4;
                i11 = i18;
                i12 = (i10 + i6) - 1;
                while (i12 > i10 - i6) {
                    i13 = i9;
                    pointFA2 = a(i13, i12, i11, i10, pointFA, i2, i3);
                    if (pointFA2 != null) {
                        if (!z) {
                            z = true;
                        }
                        bs bsVar4 = new bs(i13, i12, b(), -1);
                        bsVar4.g = pointFA2;
                        arrayList.add(bsVar4);
                    }
                    i14 = i7;
                    pointFA3 = a(i14, i12, i11, i10, pointFA, i2, i3);
                    if (pointFA3 == null) {
                        if (!z) {
                            z = true;
                        }
                        bs bsVar5 = new bs(i14, i12, b(), -1);
                        bsVar5.g = pointFA3;
                        arrayList.add(bsVar5);
                    }
                    i12--;
                    i7 = i14;
                    i9 = i13;
                }
                if (!z) {
                    return arrayList;
                }
                i6++;
                i18 = i11;
                i4 = i10;
            }
        }
        d = d2;
        i4 = i5;
        pointFA = a(new w(d, d5, false), wVar, this.n, d3);
        bs bsVar6 = new bs(i18, i4, b(), -1);
        bsVar6.g = pointFA;
        arrayList = new ArrayList<>();
        arrayList.add(bsVar6);
        i6 = 1;
        while (true) {
            i7 = i18 - i6;
            i8 = i7;
            z = false;
            while (true) {
                i9 = i18 + i6;
                if (i8 <= i9) {
                    break;
                    break;
                }
                i15 = i4 + i6;
                int i24 = i4;
                int i25 = i18;
                pointFA4 = a(i8, i15, i25, i24, pointFA, i2, i3);
                if (pointFA4 != null) {
                    if (!z) {
                        z = true;
                    }
                    bs bsVar7 = new bs(i8, i15, b(), -1);
                    bsVar7.g = pointFA4;
                    arrayList.add(bsVar7);
                }
                i16 = i24 - i6;
                pointFA5 = a(i8, i16, i25, i24, pointFA, i2, i3);
                if (pointFA5 == null) {
                    if (!z) {
                        z = true;
                    }
                    bs bsVar8 = new bs(i8, i16, b(), -1);
                    bsVar8.g = pointFA5;
                    arrayList.add(bsVar8);
                }
                i8++;
                i18 = i25;
                i4 = i24;
            }
            i10 = i4;
            i11 = i18;
            i12 = (i10 + i6) - 1;
            while (i12 > i10 - i6) {
                i13 = i9;
                pointFA2 = a(i13, i12, i11, i10, pointFA, i2, i3);
                if (pointFA2 != null) {
                    if (!z) {
                        z = true;
                    }
                    bs bsVar9 = new bs(i13, i12, b(), -1);
                    bsVar9.g = pointFA2;
                    arrayList.add(bsVar9);
                }
                i14 = i7;
                pointFA3 = a(i14, i12, i11, i10, pointFA, i2, i3);
                if (pointFA3 == null) {
                    if (!z) {
                        z = true;
                    }
                    bs bsVar10 = new bs(i14, i12, b(), -1);
                    bsVar10.g = pointFA3;
                    arrayList.add(bsVar10);
                }
                i12--;
                i7 = i14;
                i9 = i13;
            }
            if (!z) {
                return arrayList;
            }
            i6++;
            i18 = i11;
            i4 = i10;
        }
    }

    public w b(PointF pointF, w wVar, Point point, double d, av$a av_a) {
        az$c az_c = this.p;
        if (az_c == null || pointF == null || wVar == null || point == null || av_a == null) {
            return null;
        }
        PointF pointFC = az_c.g().c(pointF);
        float f = pointFC.x - point.x;
        float f2 = pointFC.y - point.y;
        double dE = wVar.e() + (((double) f) * d);
        double dF = wVar.f() - (((double) f2) * d);
        while (true) {
            float f3 = av_a.a;
            if (dE >= f3) {
                break;
            }
            dE += (double) (av_a.b - f3);
        }
        double d2 = dE;
        while (true) {
            float f4 = av_a.b;
            if (d2 <= f4) {
                break;
            }
            d2 -= (double) (f4 - av_a.a);
        }
        while (true) {
            float f5 = av_a.d;
            if (dF >= f5) {
                break;
            }
            dF += (double) (av_a.c - f5);
        }
        double d3 = dF;
        while (true) {
            float f6 = av_a.c;
            if (d3 > f6) {
                d3 -= (double) (f6 - av_a.d);
            } else {
                return new w(d3, d2, false);
            }
        }
    }

    public PointF b(w wVar, w wVar2, Point point, double d) {
        if (this.p == null || wVar == null || wVar2 == null || point == null) {
            return null;
        }
        return this.p.g().b(a(a(wVar), wVar2, point, d));
    }

    public int b() {
        float f = this.j;
        int i = (int) f;
        return ((double) (f - ((float) i))) < az.a ? i : i + 1;
    }

    public w b(w wVar) {
        if (wVar == null) {
            return null;
        }
        return new w((int) (((double) ((float) (((Math.atan(Math.exp((((double) ((float) ((wVar.f() * 180.0d) / 2.003750834E7d))) * 3.141592653589793d) / 180.0d)) * 2.0d) - 1.5707963267948966d) * 57.29577951308232d))) * 1000000.0d), (int) (((double) ((float) ((wVar.e() * 180.0d) / 2.003750834E7d))) * 1000000.0d));
    }

    public void a(Point point) {
        this.n = point;
    }

    public w a(w wVar) {
        if (wVar == null) {
            return null;
        }
        double dB = ((double) wVar.b()) / 1000000.0d;
        return new w(((Math.log(Math.tan(((dB + 90.0d) * 3.141592653589793d) / 360.0d)) / 0.017453292519943295d) * 2.003750834E7d) / 180.0d, ((((double) wVar.a()) / 1000000.0d) * 2.003750834E7d) / 180.0d, false);
    }

    public PointF a(w wVar, w wVar2, Point point, double d) {
        PointF pointF;
        Throwable th;
        if (wVar == null || wVar2 == null) {
            return null;
        }
        try {
            pointF = new PointF();
            try {
                pointF.x = (float) (((wVar.e() - wVar2.e()) / d) + ((double) point.x));
                pointF.y = (float) (((double) point.y) - ((wVar.f() - wVar2.f()) / d));
                return pointF;
            } catch (Throwable th2) {
                th = th2;
                cm.a(th, "MapProjection", "convertProjectionToScreen");
                return pointF;
            }
        } catch (Throwable th3) {
            pointF = null;
            th = th3;
        }
    }

    public w a(PointF pointF, w wVar, Point point, double d, av$a av_a) {
        return b(b(pointF, wVar, point, d, av_a));
    }

    public PointF a(int i, int i2) {
        double d;
        int i3 = this.a;
        double d2 = this.k;
        double d3 = (((double) (i * i3)) * d2) + this.f;
        int i4 = this.e;
        if (i4 == 0) {
            d = this.g - (((double) (i2 * i3)) * d2);
        } else {
            d = i4 == 1 ? ((double) ((i2 + 1) * i3)) * d2 : 0.0d;
        }
        return a(new w(d, d3, false), this.l, this.n, this.k);
    }

    public void a() {
        double d = (this.g * 2.0d) / ((double) this.a);
        this.d = d;
        float f = this.j;
        int i = (int) f;
        this.k = (d / ((double) (1 << i))) / ((double) ((f + 1.0f) - i));
        w wVarA = a(new w(this.r, this.q, true));
        this.l = wVarA;
        this.m = wVarA.g();
        this.n = new Point(this.p.c() / 2, this.p.d() / 2);
        av$a av_a = new av$a();
        this.o = av_a;
        av_a.a = -2.0037508E7f;
        av_a.b = 2.0037508E7f;
        av_a.c = 2.0037508E7f;
        av_a.d = -2.0037508E7f;
    }

    public PointF a(int i, int i2, int i3, int i4, PointF pointF, int i5, int i6) {
        PointF pointF2 = new PointF();
        int i7 = i - i3;
        int i8 = this.a;
        float f = (i7 * i8) + pointF.x;
        pointF2.x = f;
        int i9 = this.e;
        if (i9 == 0) {
            pointF2.y = ((i2 - i4) * i8) + pointF.y;
        } else if (i9 == 1) {
            pointF2.y = pointF.y - ((i2 - i4) * i8);
        }
        if (i8 + f <= BitmapDescriptorFactory.HUE_RED || f >= i5) {
            return null;
        }
        float f2 = pointF2.y;
        if (i8 + f2 <= BitmapDescriptorFactory.HUE_RED || f2 >= i6) {
            return null;
        }
        return pointF2;
    }

    public void a(PointF pointF, PointF pointF2, float f) {
        if (this.l == null) {
            return;
        }
        double[] dArrB = b(pointF, pointF2);
        this.l.b(dArrB[1]);
        this.l.a(dArrB[0]);
    }

    public w a(PointF pointF, PointF pointF2) {
        double[] dArrB = b(pointF, pointF2);
        w wVar = new w(this.l.b(), this.l.a());
        wVar.b(dArrB[1]);
        wVar.a(dArrB[0]);
        return wVar;
    }

    public float a(w wVar, w wVar2) {
        if (wVar == null || wVar2 == null) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        double dA = r.a(wVar.c());
        double dA2 = r.a(wVar.d());
        double dA3 = r.a(wVar2.c());
        double dA4 = r.a(wVar2.d());
        double d = this.s;
        double d2 = dA * d;
        double d3 = dA2 * d;
        double d4 = dA3 * d;
        double d5 = dA4 * d;
        double dSin = Math.sin(d2);
        double dSin2 = Math.sin(d3);
        double dCos = Math.cos(d2);
        double dCos2 = Math.cos(d3);
        double dSin3 = Math.sin(d4);
        double dSin4 = Math.sin(d5);
        double dCos3 = Math.cos(d4);
        double dCos4 = Math.cos(d5);
        double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
        double[] dArr2 = {dCos3 * dCos4, dCos4 * dSin3, dSin4};
        double d6 = dArr[0];
        double d7 = dArr2[0];
        double d8 = (d6 - d7) * (d6 - d7);
        double d9 = dArr[1];
        double d10 = dArr2[1];
        double d11 = d8 + ((d9 - d10) * (d9 - d10));
        double d12 = dArr[2];
        double d13 = dArr2[2];
        return (float) (Math.asin(Math.sqrt(d11 + ((d12 - d13) * (d12 - d13))) / 2.0d) * 1.27420015798544E7d);
    }
}
