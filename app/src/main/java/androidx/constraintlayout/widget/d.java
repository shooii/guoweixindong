package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$MarginLayoutParams;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.co0;
import defpackage.j14;
import defpackage.t13;
import defpackage.t24;
import defpackage.tl5;
import defpackage.y51;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public static final int[] f = {0, 4, 8};
    public static SparseIntArray g = new SparseIntArray();
    public static SparseIntArray h = new SparseIntArray();
    public String a = "";
    public int b = 0;
    public HashMap c = new HashMap();
    public boolean d = true;
    public HashMap e = new HashMap();

    static {
        g.append(t24.h0, 25);
        g.append(t24.i0, 26);
        g.append(t24.k0, 29);
        g.append(t24.l0, 30);
        g.append(t24.r0, 36);
        g.append(t24.q0, 35);
        g.append(t24.O, 4);
        g.append(t24.N, 3);
        g.append(t24.J, 1);
        g.append(t24.L, 91);
        g.append(t24.K, 92);
        g.append(t24.A0, 6);
        g.append(t24.B0, 7);
        g.append(t24.V, 17);
        g.append(t24.W, 18);
        g.append(t24.X, 19);
        g.append(t24.F, 99);
        g.append(t24.b, 27);
        g.append(t24.m0, 32);
        g.append(t24.n0, 33);
        g.append(t24.U, 10);
        g.append(t24.T, 9);
        g.append(t24.E0, 13);
        g.append(t24.H0, 16);
        g.append(t24.F0, 14);
        g.append(t24.C0, 11);
        g.append(t24.G0, 15);
        g.append(t24.D0, 12);
        g.append(t24.u0, 40);
        g.append(t24.f0, 39);
        g.append(t24.e0, 41);
        g.append(t24.t0, 42);
        g.append(t24.d0, 20);
        g.append(t24.s0, 37);
        g.append(t24.S, 5);
        g.append(t24.g0, 87);
        g.append(t24.p0, 87);
        g.append(t24.j0, 87);
        g.append(t24.M, 87);
        g.append(t24.I, 87);
        g.append(t24.g, 24);
        g.append(t24.i, 28);
        g.append(t24.u, 31);
        g.append(t24.v, 8);
        g.append(t24.h, 34);
        g.append(t24.j, 2);
        g.append(t24.e, 23);
        g.append(t24.f, 21);
        g.append(t24.v0, 95);
        g.append(t24.Y, 96);
        g.append(t24.d, 22);
        g.append(t24.k, 43);
        g.append(t24.x, 44);
        g.append(t24.s, 45);
        g.append(t24.t, 46);
        g.append(t24.r, 60);
        g.append(t24.p, 47);
        g.append(t24.q, 48);
        g.append(t24.l, 49);
        g.append(t24.m, 50);
        g.append(t24.n, 51);
        g.append(t24.o, 52);
        g.append(t24.w, 53);
        g.append(t24.w0, 54);
        g.append(t24.Z, 55);
        g.append(t24.x0, 56);
        g.append(t24.a0, 57);
        g.append(t24.y0, 58);
        g.append(t24.b0, 59);
        g.append(t24.P, 61);
        g.append(t24.R, 62);
        g.append(t24.Q, 63);
        g.append(t24.y, 64);
        g.append(t24.R0, 65);
        g.append(t24.E, 66);
        g.append(t24.S0, 67);
        g.append(t24.K0, 79);
        g.append(t24.c, 38);
        g.append(t24.J0, 68);
        g.append(t24.z0, 69);
        g.append(t24.c0, 70);
        g.append(t24.I0, 97);
        g.append(t24.C, 71);
        g.append(t24.A, 72);
        g.append(t24.B, 73);
        g.append(t24.D, 74);
        g.append(t24.z, 75);
        g.append(t24.L0, 76);
        g.append(t24.o0, 77);
        g.append(t24.T0, 78);
        g.append(t24.H, 80);
        g.append(t24.G, 81);
        g.append(t24.M0, 82);
        g.append(t24.Q0, 83);
        g.append(t24.P0, 84);
        g.append(t24.O0, 85);
        g.append(t24.N0, 86);
        h.append(t24.u3, 6);
        h.append(t24.u3, 7);
        h.append(t24.p2, 27);
        h.append(t24.x3, 13);
        h.append(t24.A3, 16);
        h.append(t24.y3, 14);
        h.append(t24.v3, 11);
        h.append(t24.z3, 15);
        h.append(t24.w3, 12);
        h.append(t24.o3, 40);
        h.append(t24.h3, 39);
        h.append(t24.g3, 41);
        h.append(t24.n3, 42);
        h.append(t24.f3, 20);
        h.append(t24.m3, 37);
        h.append(t24.Z2, 5);
        h.append(t24.i3, 87);
        h.append(t24.l3, 87);
        h.append(t24.j3, 87);
        h.append(t24.W2, 87);
        h.append(t24.V2, 87);
        h.append(t24.u2, 24);
        h.append(t24.w2, 28);
        h.append(t24.I2, 31);
        h.append(t24.J2, 8);
        h.append(t24.v2, 34);
        h.append(t24.x2, 2);
        h.append(t24.s2, 23);
        h.append(t24.t2, 21);
        h.append(t24.p3, 95);
        h.append(t24.a3, 96);
        h.append(t24.r2, 22);
        h.append(t24.y2, 43);
        h.append(t24.L2, 44);
        h.append(t24.G2, 45);
        h.append(t24.H2, 46);
        h.append(t24.F2, 60);
        h.append(t24.D2, 47);
        h.append(t24.E2, 48);
        h.append(t24.z2, 49);
        h.append(t24.A2, 50);
        h.append(t24.B2, 51);
        h.append(t24.C2, 52);
        h.append(t24.K2, 53);
        h.append(t24.q3, 54);
        h.append(t24.b3, 55);
        h.append(t24.r3, 56);
        h.append(t24.c3, 57);
        h.append(t24.s3, 58);
        h.append(t24.d3, 59);
        h.append(t24.Y2, 62);
        h.append(t24.X2, 63);
        h.append(t24.M2, 64);
        h.append(t24.L3, 65);
        h.append(t24.S2, 66);
        h.append(t24.M3, 67);
        h.append(t24.D3, 79);
        h.append(t24.q2, 38);
        h.append(t24.E3, 98);
        h.append(t24.C3, 68);
        h.append(t24.t3, 69);
        h.append(t24.e3, 70);
        h.append(t24.Q2, 71);
        h.append(t24.O2, 72);
        h.append(t24.P2, 73);
        h.append(t24.R2, 74);
        h.append(t24.N2, 75);
        h.append(t24.F3, 76);
        h.append(t24.k3, 77);
        h.append(t24.N3, 78);
        h.append(t24.U2, 80);
        h.append(t24.T2, 81);
        h.append(t24.G3, 82);
        h.append(t24.K3, 83);
        h.append(t24.J3, 84);
        h.append(t24.I3, 85);
        h.append(t24.H3, 86);
        h.append(t24.B3, 97);
    }

    public static /* synthetic */ int a(TypedArray typedArray, int i, int i2) {
        return j(typedArray, i, i2);
    }

    public static /* synthetic */ int[] b() {
        return f;
    }

    public static int j(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:25:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0042  */
    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x004f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static void k(Object obj, TypedArray typedArray, int i, int i2) {
        int dimensionPixelSize;
        boolean z;
        d$a$a d_a_a;
        d$b d_b;
        ConstraintLayout$b constraintLayout$b;
        if (obj == null) {
            return;
        }
        int i3 = typedArray.peekValue(i).type;
        if (i3 == 3) {
            l(obj, typedArray.getString(i), i2);
            return;
        }
        int i4 = 0;
        if (i3 != 5) {
            dimensionPixelSize = typedArray.getInt(i, 0);
            if (dimensionPixelSize == -4) {
                z = true;
                i4 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z = false;
            }
            if (obj instanceof ConstraintLayout$b) {
                constraintLayout$b = (ConstraintLayout$b) obj;
                if (i2 == 0) {
                    ((ViewGroup$MarginLayoutParams) constraintLayout$b).width = i4;
                    constraintLayout$b.a0 = z;
                    return;
                } else {
                    ((ViewGroup$MarginLayoutParams) constraintLayout$b).height = i4;
                    constraintLayout$b.b0 = z;
                    return;
                }
            }
            if (obj instanceof d$b) {
                d_b = (d$b) obj;
                if (i2 == 0) {
                    d_b.d = i4;
                    d_b.n0 = z;
                    return;
                } else {
                    d_b.e = i4;
                    d_b.o0 = z;
                    return;
                }
            }
            if (obj instanceof d$a$a) {
                d_a_a = (d$a$a) obj;
                if (i2 == 0) {
                    d_a_a.b(23, i4);
                    d_a_a.d(80, z);
                } else {
                    d_a_a.b(21, i4);
                    d_a_a.d(81, z);
                }
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
        i4 = dimensionPixelSize;
        z = false;
        if (obj instanceof ConstraintLayout$b) {
            constraintLayout$b = (ConstraintLayout$b) obj;
            if (i2 == 0) {
                ((ViewGroup$MarginLayoutParams) constraintLayout$b).width = i4;
                constraintLayout$b.a0 = z;
                return;
            } else {
                ((ViewGroup$MarginLayoutParams) constraintLayout$b).height = i4;
                constraintLayout$b.b0 = z;
                return;
            }
        }
        if (obj instanceof d$b) {
            d_b = (d$b) obj;
            if (i2 == 0) {
                d_b.d = i4;
                d_b.n0 = z;
                return;
            } else {
                d_b.e = i4;
                d_b.o0 = z;
                return;
            }
        }
        if (obj instanceof d$a$a) {
            d_a_a = (d$a$a) obj;
            if (i2 == 0) {
                d_a_a.b(23, i4);
                d_a_a.d(80, z);
            } else {
                d_a_a.b(21, i4);
                d_a_a.d(81, z);
            }
        }
    }

    public static void l(Object obj, String str, int i) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout$b) {
                    ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) obj;
                    if (i == 0) {
                        ((ViewGroup$MarginLayoutParams) constraintLayout$b).width = 0;
                    } else {
                        ((ViewGroup$MarginLayoutParams) constraintLayout$b).height = 0;
                    }
                    m(constraintLayout$b, strTrim2);
                    return;
                }
                if (obj instanceof d$b) {
                    ((d$b) obj).A = strTrim2;
                    return;
                } else {
                    if (obj instanceof d$a$a) {
                        ((d$a$a) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f2 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout$b) {
                        ConstraintLayout$b constraintLayout$b2 = (ConstraintLayout$b) obj;
                        if (i == 0) {
                            ((ViewGroup$MarginLayoutParams) constraintLayout$b2).width = 0;
                            constraintLayout$b2.L = f2;
                            return;
                        } else {
                            ((ViewGroup$MarginLayoutParams) constraintLayout$b2).height = 0;
                            constraintLayout$b2.M = f2;
                            return;
                        }
                    }
                    if (obj instanceof d$b) {
                        d$b d_b = (d$b) obj;
                        if (i == 0) {
                            d_b.d = 0;
                            d_b.W = f2;
                            return;
                        } else {
                            d_b.e = 0;
                            d_b.V = f2;
                            return;
                        }
                    }
                    if (obj instanceof d$a$a) {
                        d$a$a d_a_a = (d$a$a) obj;
                        if (i == 0) {
                            d_a_a.b(23, 0);
                            d_a_a.a(39, f2);
                            return;
                        } else {
                            d_a_a.b(21, 0);
                            d_a_a.a(40, f2);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout$b) {
                        ConstraintLayout$b constraintLayout$b3 = (ConstraintLayout$b) obj;
                        if (i == 0) {
                            ((ViewGroup$MarginLayoutParams) constraintLayout$b3).width = 0;
                            constraintLayout$b3.V = fMax;
                            constraintLayout$b3.P = 2;
                            return;
                        } else {
                            ((ViewGroup$MarginLayoutParams) constraintLayout$b3).height = 0;
                            constraintLayout$b3.W = fMax;
                            constraintLayout$b3.Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof d$b) {
                        d$b d_b2 = (d$b) obj;
                        if (i == 0) {
                            d_b2.d = 0;
                            d_b2.f0 = fMax;
                            d_b2.Z = 2;
                            return;
                        } else {
                            d_b2.e = 0;
                            d_b2.g0 = fMax;
                            d_b2.a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof d$a$a) {
                        d$a$a d_a_a2 = (d$a$a) obj;
                        if (i == 0) {
                            d_a_a2.b(23, 0);
                            d_a_a2.b(54, 2);
                        } else {
                            d_a_a2.b(21, 0);
                            d_a_a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void m(ConstraintLayout$b constraintLayout$b, String str) {
        float fAbs = Float.NaN;
        int i = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i2 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i = 1;
                }
                i2 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i2);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i2, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > BitmapDescriptorFactory.HUE_RED && f3 > BitmapDescriptorFactory.HUE_RED) {
                            fAbs = i == 1 ? Math.abs(f3 / f2) : Math.abs(f2 / f3);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        constraintLayout$b.I = str;
        constraintLayout$b.J = fAbs;
        constraintLayout$b.K = i;
    }

    public static void o(Context context, d$a d_a, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        d$a$a d_a_a = new d$a$a();
        d_a.h = d_a_a;
        d_a.d.a = false;
        d_a.e.b = false;
        d_a.c.a = false;
        d_a.f.a = false;
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            switch (h.get(index)) {
                case 2:
                    d_a_a.b(2, typedArray.getDimensionPixelSize(index, d_a.e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case JSONToken.DOT /* 25 */:
                case JSONToken.HEX /* 26 */:
                case 29:
                case 30:
                case 32:
                case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + g.get(index));
                    break;
                case 5:
                    d_a_a.c(5, typedArray.getString(index));
                    break;
                case 6:
                    d_a_a.b(6, typedArray.getDimensionPixelOffset(index, d_a.e.E));
                    break;
                case 7:
                    d_a_a.b(7, typedArray.getDimensionPixelOffset(index, d_a.e.F));
                    break;
                case 8:
                    d_a_a.b(8, typedArray.getDimensionPixelSize(index, d_a.e.L));
                    break;
                case 11:
                    d_a_a.b(11, typedArray.getDimensionPixelSize(index, d_a.e.R));
                    break;
                case 12:
                    d_a_a.b(12, typedArray.getDimensionPixelSize(index, d_a.e.S));
                    break;
                case 13:
                    d_a_a.b(13, typedArray.getDimensionPixelSize(index, d_a.e.O));
                    break;
                case 14:
                    d_a_a.b(14, typedArray.getDimensionPixelSize(index, d_a.e.Q));
                    break;
                case 15:
                    d_a_a.b(15, typedArray.getDimensionPixelSize(index, d_a.e.T));
                    break;
                case 16:
                    d_a_a.b(16, typedArray.getDimensionPixelSize(index, d_a.e.P));
                    break;
                case 17:
                    d_a_a.b(17, typedArray.getDimensionPixelOffset(index, d_a.e.f));
                    break;
                case 18:
                    d_a_a.b(18, typedArray.getDimensionPixelOffset(index, d_a.e.g));
                    break;
                case 19:
                    d_a_a.a(19, typedArray.getFloat(index, d_a.e.h));
                    break;
                case 20:
                    d_a_a.a(20, typedArray.getFloat(index, d_a.e.y));
                    break;
                case JSONToken.SET /* 21 */:
                    d_a_a.b(21, typedArray.getLayoutDimension(index, d_a.e.e));
                    break;
                case JSONToken.TREE_SET /* 22 */:
                    d_a_a.b(22, f[typedArray.getInt(index, d_a.c.b)]);
                    break;
                case JSONToken.UNDEFINED /* 23 */:
                    d_a_a.b(23, typedArray.getLayoutDimension(index, d_a.e.d));
                    break;
                case JSONToken.SEMI /* 24 */:
                    d_a_a.b(24, typedArray.getDimensionPixelSize(index, d_a.e.H));
                    break;
                case 27:
                    d_a_a.b(27, typedArray.getInt(index, d_a.e.G));
                    break;
                case 28:
                    d_a_a.b(28, typedArray.getDimensionPixelSize(index, d_a.e.I));
                    break;
                case 31:
                    d_a_a.b(31, typedArray.getDimensionPixelSize(index, d_a.e.M));
                    break;
                case 34:
                    d_a_a.b(34, typedArray.getDimensionPixelSize(index, d_a.e.J));
                    break;
                case 37:
                    d_a_a.a(37, typedArray.getFloat(index, d_a.e.z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, d_a.a);
                    d_a.a = resourceId;
                    d_a_a.b(38, resourceId);
                    break;
                case 39:
                    d_a_a.a(39, typedArray.getFloat(index, d_a.e.W));
                    break;
                case 40:
                    d_a_a.a(40, typedArray.getFloat(index, d_a.e.V));
                    break;
                case 41:
                    d_a_a.b(41, typedArray.getInt(index, d_a.e.X));
                    break;
                case 42:
                    d_a_a.b(42, typedArray.getInt(index, d_a.e.Y));
                    break;
                case 43:
                    d_a_a.a(43, typedArray.getFloat(index, d_a.c.d));
                    break;
                case 44:
                    d_a_a.d(44, true);
                    d_a_a.a(44, typedArray.getDimension(index, d_a.f.n));
                    break;
                case 45:
                    d_a_a.a(45, typedArray.getFloat(index, d_a.f.c));
                    break;
                case 46:
                    d_a_a.a(46, typedArray.getFloat(index, d_a.f.d));
                    break;
                case 47:
                    d_a_a.a(47, typedArray.getFloat(index, d_a.f.e));
                    break;
                case 48:
                    d_a_a.a(48, typedArray.getFloat(index, d_a.f.f));
                    break;
                case 49:
                    d_a_a.a(49, typedArray.getDimension(index, d_a.f.g));
                    break;
                case 50:
                    d_a_a.a(50, typedArray.getDimension(index, d_a.f.h));
                    break;
                case 51:
                    d_a_a.a(51, typedArray.getDimension(index, d_a.f.j));
                    break;
                case 52:
                    d_a_a.a(52, typedArray.getDimension(index, d_a.f.k));
                    break;
                case 53:
                    d_a_a.a(53, typedArray.getDimension(index, d_a.f.l));
                    break;
                case 54:
                    d_a_a.b(54, typedArray.getInt(index, d_a.e.Z));
                    break;
                case 55:
                    d_a_a.b(55, typedArray.getInt(index, d_a.e.a0));
                    break;
                case 56:
                    d_a_a.b(56, typedArray.getDimensionPixelSize(index, d_a.e.b0));
                    break;
                case 57:
                    d_a_a.b(57, typedArray.getDimensionPixelSize(index, d_a.e.c0));
                    break;
                case 58:
                    d_a_a.b(58, typedArray.getDimensionPixelSize(index, d_a.e.d0));
                    break;
                case 59:
                    d_a_a.b(59, typedArray.getDimensionPixelSize(index, d_a.e.e0));
                    break;
                case 60:
                    d_a_a.a(60, typedArray.getFloat(index, d_a.f.b));
                    break;
                case 62:
                    d_a_a.b(62, typedArray.getDimensionPixelSize(index, d_a.e.C));
                    break;
                case 63:
                    d_a_a.a(63, typedArray.getFloat(index, d_a.e.D));
                    break;
                case 64:
                    d_a_a.b(64, j(typedArray, index, d_a.d.b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        d_a_a.c(65, typedArray.getString(index));
                    } else {
                        d_a_a.c(65, y51.c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    d_a_a.b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    d_a_a.a(67, typedArray.getFloat(index, d_a.d.i));
                    break;
                case 68:
                    d_a_a.a(68, typedArray.getFloat(index, d_a.c.e));
                    break;
                case 69:
                    d_a_a.a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    d_a_a.a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    d_a_a.b(72, typedArray.getInt(index, d_a.e.h0));
                    break;
                case 73:
                    d_a_a.b(73, typedArray.getDimensionPixelSize(index, d_a.e.i0));
                    break;
                case 74:
                    d_a_a.c(74, typedArray.getString(index));
                    break;
                case 75:
                    d_a_a.d(75, typedArray.getBoolean(index, d_a.e.p0));
                    break;
                case 76:
                    d_a_a.b(76, typedArray.getInt(index, d_a.d.e));
                    break;
                case 77:
                    d_a_a.c(77, typedArray.getString(index));
                    break;
                case 78:
                    d_a_a.b(78, typedArray.getInt(index, d_a.c.c));
                    break;
                case 79:
                    d_a_a.a(79, typedArray.getFloat(index, d_a.d.g));
                    break;
                case 80:
                    d_a_a.d(80, typedArray.getBoolean(index, d_a.e.n0));
                    break;
                case 81:
                    d_a_a.d(81, typedArray.getBoolean(index, d_a.e.o0));
                    break;
                case 82:
                    d_a_a.b(82, typedArray.getInteger(index, d_a.d.c));
                    break;
                case 83:
                    d_a_a.b(83, j(typedArray, index, d_a.f.i));
                    break;
                case 84:
                    d_a_a.b(84, typedArray.getInteger(index, d_a.d.k));
                    break;
                case 85:
                    d_a_a.a(85, typedArray.getFloat(index, d_a.d.j));
                    break;
                case 86:
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        d_a.d.n = typedArray.getResourceId(index, -1);
                        d_a_a.b(89, d_a.d.n);
                        d$c d_c = d_a.d;
                        if (d_c.n != -1) {
                            d_c.m = -2;
                            d_a_a.b(88, -2);
                        }
                    } else {
                        d$c d_c2 = d_a.d;
                        if (i2 == 3) {
                            d_c2.l = typedArray.getString(index);
                            d_a_a.c(90, d_a.d.l);
                            int iIndexOf = d_a.d.l.indexOf("/");
                            d$c d_c3 = d_a.d;
                            if (iIndexOf > 0) {
                                d_c3.n = typedArray.getResourceId(index, -1);
                                d_a_a.b(89, d_a.d.n);
                                d_a.d.m = -2;
                                d_a_a.b(88, -2);
                            } else {
                                d_c3.m = -1;
                                d_a_a.b(88, -1);
                            }
                        } else {
                            d_c2.m = typedArray.getInteger(index, d_c2.n);
                            d_a_a.b(88, d_a.d.m);
                        }
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + g.get(index));
                    break;
                case 93:
                    d_a_a.b(93, typedArray.getDimensionPixelSize(index, d_a.e.N));
                    break;
                case 94:
                    d_a_a.b(94, typedArray.getDimensionPixelSize(index, d_a.e.U));
                    break;
                case 95:
                    k(d_a_a, typedArray, index, 0);
                    break;
                case 96:
                    k(d_a_a, typedArray, index, 1);
                    break;
                case 97:
                    d_a_a.b(97, typedArray.getInt(index, d_a.e.q0));
                    break;
                case 98:
                    if (t13.y) {
                        int resourceId2 = typedArray.getResourceId(index, d_a.a);
                        d_a.a = resourceId2;
                        if (resourceId2 == -1) {
                            d_a.b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        d_a.b = typedArray.getString(index);
                    } else {
                        d_a.a = typedArray.getResourceId(index, d_a.a);
                    }
                    break;
                case 99:
                    d_a_a.d(99, typedArray.getBoolean(index, d_a.e.i));
                    break;
            }
        }
    }

    public void c(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.e.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.e.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + co0.a(childAt));
            } else {
                if (this.d && id == -1) {
                    tl5.a("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1) {
                    if (this.e.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        d$a d_a = (d$a) this.e.get(Integer.valueOf(id));
                        if (d_a != null) {
                            if (childAt instanceof a) {
                                d_a.e.j0 = 1;
                                a aVar = (a) childAt;
                                aVar.setId(id);
                                aVar.setType(d_a.e.h0);
                                aVar.setMargin(d_a.e.i0);
                                aVar.setAllowsGoneWidget(d_a.e.p0);
                                d$b d_b = d_a.e;
                                int[] iArr = d_b.k0;
                                if (iArr != null) {
                                    aVar.setReferencedIds(iArr);
                                } else {
                                    String str = d_b.l0;
                                    if (str != null) {
                                        d_b.k0 = f(aVar, str);
                                        aVar.setReferencedIds(d_a.e.k0);
                                    }
                                }
                            }
                            ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) childAt.getLayoutParams();
                            constraintLayout$b.a();
                            d_a.b(constraintLayout$b);
                            if (z) {
                                b.c(childAt, d_a.g);
                            }
                            childAt.setLayoutParams(constraintLayout$b);
                            d$d d_d = d_a.c;
                            if (d_d.c == 0) {
                                childAt.setVisibility(d_d.b);
                            }
                            childAt.setAlpha(d_a.c.d);
                            childAt.setRotation(d_a.f.b);
                            childAt.setRotationX(d_a.f.c);
                            childAt.setRotationY(d_a.f.d);
                            childAt.setScaleX(d_a.f.e);
                            childAt.setScaleY(d_a.f.f);
                            d$e d_e = d_a.f;
                            if (d_e.i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(d_a.f.i);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(d_e.g)) {
                                    childAt.setPivotX(d_a.f.g);
                                }
                                if (!Float.isNaN(d_a.f.h)) {
                                    childAt.setPivotY(d_a.f.h);
                                }
                            }
                            childAt.setTranslationX(d_a.f.j);
                            childAt.setTranslationY(d_a.f.k);
                            childAt.setTranslationZ(d_a.f.l);
                            d$e d_e2 = d_a.f;
                            if (d_e2.m) {
                                childAt.setElevation(d_e2.n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            d$a d_a2 = (d$a) this.e.get(num);
            if (d_a2 != null) {
                if (d_a2.e.j0 == 1) {
                    a aVar2 = new a(constraintLayout.getContext());
                    aVar2.setId(num.intValue());
                    d$b d_b2 = d_a2.e;
                    int[] iArr2 = d_b2.k0;
                    if (iArr2 != null) {
                        aVar2.setReferencedIds(iArr2);
                    } else {
                        String str2 = d_b2.l0;
                        if (str2 != null) {
                            d_b2.k0 = f(aVar2, str2);
                            aVar2.setReferencedIds(d_a2.e.k0);
                        }
                    }
                    aVar2.setType(d_a2.e.h0);
                    aVar2.setMargin(d_a2.e.i0);
                    ConstraintLayout$b constraintLayout$bD = constraintLayout.d();
                    aVar2.m();
                    d_a2.b(constraintLayout$bD);
                    constraintLayout.addView(aVar2, constraintLayout$bD);
                }
                if (d_a2.e.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout$b constraintLayout$bD2 = constraintLayout.d();
                    d_a2.b(constraintLayout$bD2);
                    constraintLayout.addView(guideline, constraintLayout$bD2);
                }
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = constraintLayout.getChildAt(i2);
            if (childAt2 instanceof c) {
                ((c) childAt2).d(constraintLayout);
            }
        }
    }

    public void d(Context context, int i) {
        e((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    public void e(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.e.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout$b constraintLayout$b = (ConstraintLayout$b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.d && id == -1) {
                tl5.a("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!this.e.containsKey(Integer.valueOf(id))) {
                this.e.put(Integer.valueOf(id), new d$a());
            }
            d$a d_a = (d$a) this.e.get(Integer.valueOf(id));
            if (d_a != null) {
                d_a.g = b.a(this.c, childAt);
                d$a.a(d_a, id, constraintLayout$b);
                d_a.c.b = childAt.getVisibility();
                d_a.c.d = childAt.getAlpha();
                d_a.f.b = childAt.getRotation();
                d_a.f.c = childAt.getRotationX();
                d_a.f.d = childAt.getRotationY();
                d_a.f.e = childAt.getScaleX();
                d_a.f.f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    d$e d_e = d_a.f;
                    d_e.g = pivotX;
                    d_e.h = pivotY;
                }
                d_a.f.j = childAt.getTranslationX();
                d_a.f.k = childAt.getTranslationY();
                d_a.f.l = childAt.getTranslationZ();
                d$e d_e2 = d_a.f;
                if (d_e2.m) {
                    d_e2.n = childAt.getElevation();
                }
                if (childAt instanceof a) {
                    a aVar = (a) childAt;
                    d_a.e.p0 = aVar.getAllowsGoneWidget();
                    d_a.e.k0 = aVar.getReferencedIds();
                    d_a.e.h0 = aVar.getType();
                    d_a.e.i0 = aVar.getMargin();
                }
            }
        }
    }

    public final int[] f(View view, String str) {
        int iIntValue;
        Object objF;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = j14.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objF = ((ConstraintLayout) view.getParent()).f(0, strTrim)) != null && (objF instanceof Integer)) {
                iIntValue = ((Integer) objF).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public final d$a g(Context context, AttributeSet attributeSet, boolean z) {
        d$a d_a = new d$a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? t24.o2 : t24.a);
        n(context, d_a, typedArrayObtainStyledAttributes, z);
        typedArrayObtainStyledAttributes.recycle();
        return d_a;
    }

    public void h(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    d$a d_aG = g(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        d_aG.e.a = true;
                    }
                    this.e.put(Integer.valueOf(d_aG.a), d_aG);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void i(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            d$a d_aG = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (d_aG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                d_aG.e.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (d_aG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                d_aG.d.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                d_aG = g(context, Xml.asAttributeSet(xmlPullParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (d_aG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                d_aG.c.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (d_aG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                d_aG.f.b(context, Xml.asAttributeSet(xmlPullParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                d_aG = g(context, Xml.asAttributeSet(xmlPullParser), false);
                                d$b d_b = d_aG.e;
                                d_b.a = true;
                                d_b.b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                d_aG = g(context, Xml.asAttributeSet(xmlPullParser), false);
                                d_aG.e.j0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                d_aG = g(context, Xml.asAttributeSet(xmlPullParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (d_aG == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                    }
                    b.b(context, xmlPullParser, d_aG.g);
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.e.put(Integer.valueOf(d_aG.a), d_aG);
                    d_aG = null;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public final void n(Context context, d$a d_a, TypedArray typedArray, boolean z) {
        if (z) {
            o(context, d_a, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index != t24.c && t24.u != index && t24.v != index) {
                d_a.d.a = true;
                d_a.e.b = true;
                d_a.c.a = true;
                d_a.f.a = true;
            }
            switch (g.get(index)) {
                case 1:
                    d$b d_b = d_a.e;
                    d_b.r = j(typedArray, index, d_b.r);
                    break;
                case 2:
                    d$b d_b2 = d_a.e;
                    d_b2.K = typedArray.getDimensionPixelSize(index, d_b2.K);
                    break;
                case 3:
                    d$b d_b3 = d_a.e;
                    d_b3.q = j(typedArray, index, d_b3.q);
                    break;
                case 4:
                    d$b d_b4 = d_a.e;
                    d_b4.p = j(typedArray, index, d_b4.p);
                    break;
                case 5:
                    d_a.e.A = typedArray.getString(index);
                    break;
                case 6:
                    d$b d_b5 = d_a.e;
                    d_b5.E = typedArray.getDimensionPixelOffset(index, d_b5.E);
                    break;
                case 7:
                    d$b d_b6 = d_a.e;
                    d_b6.F = typedArray.getDimensionPixelOffset(index, d_b6.F);
                    break;
                case 8:
                    d$b d_b7 = d_a.e;
                    d_b7.L = typedArray.getDimensionPixelSize(index, d_b7.L);
                    break;
                case 9:
                    d$b d_b8 = d_a.e;
                    d_b8.x = j(typedArray, index, d_b8.x);
                    break;
                case 10:
                    d$b d_b9 = d_a.e;
                    d_b9.w = j(typedArray, index, d_b9.w);
                    break;
                case 11:
                    d$b d_b10 = d_a.e;
                    d_b10.R = typedArray.getDimensionPixelSize(index, d_b10.R);
                    break;
                case 12:
                    d$b d_b11 = d_a.e;
                    d_b11.S = typedArray.getDimensionPixelSize(index, d_b11.S);
                    break;
                case 13:
                    d$b d_b12 = d_a.e;
                    d_b12.O = typedArray.getDimensionPixelSize(index, d_b12.O);
                    break;
                case 14:
                    d$b d_b13 = d_a.e;
                    d_b13.Q = typedArray.getDimensionPixelSize(index, d_b13.Q);
                    break;
                case 15:
                    d$b d_b14 = d_a.e;
                    d_b14.T = typedArray.getDimensionPixelSize(index, d_b14.T);
                    break;
                case 16:
                    d$b d_b15 = d_a.e;
                    d_b15.P = typedArray.getDimensionPixelSize(index, d_b15.P);
                    break;
                case 17:
                    d$b d_b16 = d_a.e;
                    d_b16.f = typedArray.getDimensionPixelOffset(index, d_b16.f);
                    break;
                case 18:
                    d$b d_b17 = d_a.e;
                    d_b17.g = typedArray.getDimensionPixelOffset(index, d_b17.g);
                    break;
                case 19:
                    d$b d_b18 = d_a.e;
                    d_b18.h = typedArray.getFloat(index, d_b18.h);
                    break;
                case 20:
                    d$b d_b19 = d_a.e;
                    d_b19.y = typedArray.getFloat(index, d_b19.y);
                    break;
                case JSONToken.SET /* 21 */:
                    d$b d_b20 = d_a.e;
                    d_b20.e = typedArray.getLayoutDimension(index, d_b20.e);
                    break;
                case JSONToken.TREE_SET /* 22 */:
                    d$d d_d = d_a.c;
                    d_d.b = typedArray.getInt(index, d_d.b);
                    d$d d_d2 = d_a.c;
                    d_d2.b = f[d_d2.b];
                    break;
                case JSONToken.UNDEFINED /* 23 */:
                    d$b d_b21 = d_a.e;
                    d_b21.d = typedArray.getLayoutDimension(index, d_b21.d);
                    break;
                case JSONToken.SEMI /* 24 */:
                    d$b d_b22 = d_a.e;
                    d_b22.H = typedArray.getDimensionPixelSize(index, d_b22.H);
                    break;
                case JSONToken.DOT /* 25 */:
                    d$b d_b23 = d_a.e;
                    d_b23.j = j(typedArray, index, d_b23.j);
                    break;
                case JSONToken.HEX /* 26 */:
                    d$b d_b24 = d_a.e;
                    d_b24.k = j(typedArray, index, d_b24.k);
                    break;
                case 27:
                    d$b d_b25 = d_a.e;
                    d_b25.G = typedArray.getInt(index, d_b25.G);
                    break;
                case 28:
                    d$b d_b26 = d_a.e;
                    d_b26.I = typedArray.getDimensionPixelSize(index, d_b26.I);
                    break;
                case 29:
                    d$b d_b27 = d_a.e;
                    d_b27.l = j(typedArray, index, d_b27.l);
                    break;
                case 30:
                    d$b d_b28 = d_a.e;
                    d_b28.m = j(typedArray, index, d_b28.m);
                    break;
                case 31:
                    d$b d_b29 = d_a.e;
                    d_b29.M = typedArray.getDimensionPixelSize(index, d_b29.M);
                    break;
                case 32:
                    d$b d_b30 = d_a.e;
                    d_b30.u = j(typedArray, index, d_b30.u);
                    break;
                case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                    d$b d_b31 = d_a.e;
                    d_b31.v = j(typedArray, index, d_b31.v);
                    break;
                case 34:
                    d$b d_b32 = d_a.e;
                    d_b32.J = typedArray.getDimensionPixelSize(index, d_b32.J);
                    break;
                case 35:
                    d$b d_b33 = d_a.e;
                    d_b33.o = j(typedArray, index, d_b33.o);
                    break;
                case 36:
                    d$b d_b34 = d_a.e;
                    d_b34.n = j(typedArray, index, d_b34.n);
                    break;
                case 37:
                    d$b d_b35 = d_a.e;
                    d_b35.z = typedArray.getFloat(index, d_b35.z);
                    break;
                case 38:
                    d_a.a = typedArray.getResourceId(index, d_a.a);
                    break;
                case 39:
                    d$b d_b36 = d_a.e;
                    d_b36.W = typedArray.getFloat(index, d_b36.W);
                    break;
                case 40:
                    d$b d_b37 = d_a.e;
                    d_b37.V = typedArray.getFloat(index, d_b37.V);
                    break;
                case 41:
                    d$b d_b38 = d_a.e;
                    d_b38.X = typedArray.getInt(index, d_b38.X);
                    break;
                case 42:
                    d$b d_b39 = d_a.e;
                    d_b39.Y = typedArray.getInt(index, d_b39.Y);
                    break;
                case 43:
                    d$d d_d3 = d_a.c;
                    d_d3.d = typedArray.getFloat(index, d_d3.d);
                    break;
                case 44:
                    d$e d_e = d_a.f;
                    d_e.m = true;
                    d_e.n = typedArray.getDimension(index, d_e.n);
                    break;
                case 45:
                    d$e d_e2 = d_a.f;
                    d_e2.c = typedArray.getFloat(index, d_e2.c);
                    break;
                case 46:
                    d$e d_e3 = d_a.f;
                    d_e3.d = typedArray.getFloat(index, d_e3.d);
                    break;
                case 47:
                    d$e d_e4 = d_a.f;
                    d_e4.e = typedArray.getFloat(index, d_e4.e);
                    break;
                case 48:
                    d$e d_e5 = d_a.f;
                    d_e5.f = typedArray.getFloat(index, d_e5.f);
                    break;
                case 49:
                    d$e d_e6 = d_a.f;
                    d_e6.g = typedArray.getDimension(index, d_e6.g);
                    break;
                case 50:
                    d$e d_e7 = d_a.f;
                    d_e7.h = typedArray.getDimension(index, d_e7.h);
                    break;
                case 51:
                    d$e d_e8 = d_a.f;
                    d_e8.j = typedArray.getDimension(index, d_e8.j);
                    break;
                case 52:
                    d$e d_e9 = d_a.f;
                    d_e9.k = typedArray.getDimension(index, d_e9.k);
                    break;
                case 53:
                    d$e d_e10 = d_a.f;
                    d_e10.l = typedArray.getDimension(index, d_e10.l);
                    break;
                case 54:
                    d$b d_b40 = d_a.e;
                    d_b40.Z = typedArray.getInt(index, d_b40.Z);
                    break;
                case 55:
                    d$b d_b41 = d_a.e;
                    d_b41.a0 = typedArray.getInt(index, d_b41.a0);
                    break;
                case 56:
                    d$b d_b42 = d_a.e;
                    d_b42.b0 = typedArray.getDimensionPixelSize(index, d_b42.b0);
                    break;
                case 57:
                    d$b d_b43 = d_a.e;
                    d_b43.c0 = typedArray.getDimensionPixelSize(index, d_b43.c0);
                    break;
                case 58:
                    d$b d_b44 = d_a.e;
                    d_b44.d0 = typedArray.getDimensionPixelSize(index, d_b44.d0);
                    break;
                case 59:
                    d$b d_b45 = d_a.e;
                    d_b45.e0 = typedArray.getDimensionPixelSize(index, d_b45.e0);
                    break;
                case 60:
                    d$e d_e11 = d_a.f;
                    d_e11.b = typedArray.getFloat(index, d_e11.b);
                    break;
                case 61:
                    d$b d_b46 = d_a.e;
                    d_b46.B = j(typedArray, index, d_b46.B);
                    break;
                case 62:
                    d$b d_b47 = d_a.e;
                    d_b47.C = typedArray.getDimensionPixelSize(index, d_b47.C);
                    break;
                case 63:
                    d$b d_b48 = d_a.e;
                    d_b48.D = typedArray.getFloat(index, d_b48.D);
                    break;
                case 64:
                    d$c d_c = d_a.d;
                    d_c.b = j(typedArray, index, d_c.b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        d_a.d.d = typedArray.getString(index);
                    } else {
                        d_a.d.d = y51.c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    d_a.d.f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    d$c d_c2 = d_a.d;
                    d_c2.i = typedArray.getFloat(index, d_c2.i);
                    break;
                case 68:
                    d$d d_d4 = d_a.c;
                    d_d4.e = typedArray.getFloat(index, d_d4.e);
                    break;
                case 69:
                    d_a.e.f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    d_a.e.g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    d$b d_b49 = d_a.e;
                    d_b49.h0 = typedArray.getInt(index, d_b49.h0);
                    break;
                case 73:
                    d$b d_b50 = d_a.e;
                    d_b50.i0 = typedArray.getDimensionPixelSize(index, d_b50.i0);
                    break;
                case 74:
                    d_a.e.l0 = typedArray.getString(index);
                    break;
                case 75:
                    d$b d_b51 = d_a.e;
                    d_b51.p0 = typedArray.getBoolean(index, d_b51.p0);
                    break;
                case 76:
                    d$c d_c3 = d_a.d;
                    d_c3.e = typedArray.getInt(index, d_c3.e);
                    break;
                case 77:
                    d_a.e.m0 = typedArray.getString(index);
                    break;
                case 78:
                    d$d d_d5 = d_a.c;
                    d_d5.c = typedArray.getInt(index, d_d5.c);
                    break;
                case 79:
                    d$c d_c4 = d_a.d;
                    d_c4.g = typedArray.getFloat(index, d_c4.g);
                    break;
                case 80:
                    d$b d_b52 = d_a.e;
                    d_b52.n0 = typedArray.getBoolean(index, d_b52.n0);
                    break;
                case 81:
                    d$b d_b53 = d_a.e;
                    d_b53.o0 = typedArray.getBoolean(index, d_b53.o0);
                    break;
                case 82:
                    d$c d_c5 = d_a.d;
                    d_c5.c = typedArray.getInteger(index, d_c5.c);
                    break;
                case 83:
                    d$e d_e12 = d_a.f;
                    d_e12.i = j(typedArray, index, d_e12.i);
                    break;
                case 84:
                    d$c d_c6 = d_a.d;
                    d_c6.k = typedArray.getInteger(index, d_c6.k);
                    break;
                case 85:
                    d$c d_c7 = d_a.d;
                    d_c7.j = typedArray.getFloat(index, d_c7.j);
                    break;
                case 86:
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        d_a.d.n = typedArray.getResourceId(index, -1);
                        d$c d_c8 = d_a.d;
                        if (d_c8.n != -1) {
                            d_c8.m = -2;
                        }
                    } else if (i2 == 3) {
                        d_a.d.l = typedArray.getString(index);
                        int iIndexOf = d_a.d.l.indexOf("/");
                        d$c d_c9 = d_a.d;
                        if (iIndexOf > 0) {
                            d_c9.n = typedArray.getResourceId(index, -1);
                            d_a.d.m = -2;
                        } else {
                            d_c9.m = -1;
                        }
                    } else {
                        d$c d_c10 = d_a.d;
                        d_c10.m = typedArray.getInteger(index, d_c10.n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + g.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + g.get(index));
                    break;
                case 91:
                    d$b d_b54 = d_a.e;
                    d_b54.s = j(typedArray, index, d_b54.s);
                    break;
                case 92:
                    d$b d_b55 = d_a.e;
                    d_b55.t = j(typedArray, index, d_b55.t);
                    break;
                case 93:
                    d$b d_b56 = d_a.e;
                    d_b56.N = typedArray.getDimensionPixelSize(index, d_b56.N);
                    break;
                case 94:
                    d$b d_b57 = d_a.e;
                    d_b57.U = typedArray.getDimensionPixelSize(index, d_b57.U);
                    break;
                case 95:
                    k(d_a.e, typedArray, index, 0);
                    break;
                case 96:
                    k(d_a.e, typedArray, index, 1);
                    break;
                case 97:
                    d$b d_b58 = d_a.e;
                    d_b58.q0 = typedArray.getInt(index, d_b58.q0);
                    break;
            }
        }
        d$b d_b59 = d_a.e;
        if (d_b59.l0 != null) {
            d_b59.k0 = null;
        }
    }
}
