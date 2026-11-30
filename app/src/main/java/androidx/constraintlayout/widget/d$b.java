package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.t24;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$b {
    public static SparseIntArray r0;
    public int d;
    public int e;
    public int[] k0;
    public String l0;
    public String m0;
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;
    public int f = -1;
    public int g = -1;
    public float h = -1.0f;
    public boolean i = true;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int w = -1;
    public int x = -1;
    public float y = 0.5f;
    public float z = 0.5f;
    public String A = null;
    public int B = -1;
    public int C = 0;
    public float D = BitmapDescriptorFactory.HUE_RED;
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public int H = 0;
    public int I = 0;
    public int J = 0;
    public int K = 0;
    public int L = 0;
    public int M = 0;
    public int N = 0;
    public int O = Integer.MIN_VALUE;
    public int P = Integer.MIN_VALUE;
    public int Q = Integer.MIN_VALUE;
    public int R = Integer.MIN_VALUE;
    public int S = Integer.MIN_VALUE;
    public int T = Integer.MIN_VALUE;
    public int U = Integer.MIN_VALUE;
    public float V = -1.0f;
    public float W = -1.0f;
    public int X = 0;
    public int Y = 0;
    public int Z = 0;
    public int a0 = 0;
    public int b0 = 0;
    public int c0 = 0;
    public int d0 = 0;
    public int e0 = 0;
    public float f0 = 1.0f;
    public float g0 = 1.0f;
    public int h0 = -1;
    public int i0 = 0;
    public int j0 = -1;
    public boolean n0 = false;
    public boolean o0 = false;
    public boolean p0 = true;
    public int q0 = 0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        r0 = sparseIntArray;
        sparseIntArray.append(t24.M4, 24);
        r0.append(t24.N4, 25);
        r0.append(t24.P4, 28);
        r0.append(t24.Q4, 29);
        r0.append(t24.V4, 35);
        r0.append(t24.U4, 34);
        r0.append(t24.w4, 4);
        r0.append(t24.v4, 3);
        r0.append(t24.t4, 1);
        r0.append(t24.b5, 6);
        r0.append(t24.c5, 7);
        r0.append(t24.D4, 17);
        r0.append(t24.E4, 18);
        r0.append(t24.F4, 19);
        r0.append(t24.p4, 90);
        r0.append(t24.b4, 26);
        r0.append(t24.R4, 31);
        r0.append(t24.S4, 32);
        r0.append(t24.C4, 10);
        r0.append(t24.B4, 9);
        r0.append(t24.f5, 13);
        r0.append(t24.i5, 16);
        r0.append(t24.g5, 14);
        r0.append(t24.d5, 11);
        r0.append(t24.h5, 15);
        r0.append(t24.e5, 12);
        r0.append(t24.Y4, 38);
        r0.append(t24.K4, 37);
        r0.append(t24.J4, 39);
        r0.append(t24.X4, 40);
        r0.append(t24.I4, 20);
        r0.append(t24.W4, 36);
        r0.append(t24.A4, 5);
        r0.append(t24.L4, 91);
        r0.append(t24.T4, 91);
        r0.append(t24.O4, 91);
        r0.append(t24.u4, 91);
        r0.append(t24.s4, 91);
        r0.append(t24.e4, 23);
        r0.append(t24.g4, 27);
        r0.append(t24.i4, 30);
        r0.append(t24.j4, 8);
        r0.append(t24.f4, 33);
        r0.append(t24.h4, 2);
        r0.append(t24.c4, 22);
        r0.append(t24.d4, 21);
        r0.append(t24.Z4, 41);
        r0.append(t24.G4, 42);
        r0.append(t24.r4, 41);
        r0.append(t24.q4, 42);
        r0.append(t24.j5, 76);
        r0.append(t24.x4, 61);
        r0.append(t24.z4, 62);
        r0.append(t24.y4, 63);
        r0.append(t24.a5, 69);
        r0.append(t24.H4, 70);
        r0.append(t24.n4, 71);
        r0.append(t24.l4, 72);
        r0.append(t24.m4, 73);
        r0.append(t24.o4, 74);
        r0.append(t24.k4, 75);
    }

    public void a(d$b d_b) {
        this.a = d_b.a;
        this.d = d_b.d;
        this.b = d_b.b;
        this.e = d_b.e;
        this.f = d_b.f;
        this.g = d_b.g;
        this.h = d_b.h;
        this.i = d_b.i;
        this.j = d_b.j;
        this.k = d_b.k;
        this.l = d_b.l;
        this.m = d_b.m;
        this.n = d_b.n;
        this.o = d_b.o;
        this.p = d_b.p;
        this.q = d_b.q;
        this.r = d_b.r;
        this.s = d_b.s;
        this.t = d_b.t;
        this.u = d_b.u;
        this.v = d_b.v;
        this.w = d_b.w;
        this.x = d_b.x;
        this.y = d_b.y;
        this.z = d_b.z;
        this.A = d_b.A;
        this.B = d_b.B;
        this.C = d_b.C;
        this.D = d_b.D;
        this.E = d_b.E;
        this.F = d_b.F;
        this.G = d_b.G;
        this.H = d_b.H;
        this.I = d_b.I;
        this.J = d_b.J;
        this.K = d_b.K;
        this.L = d_b.L;
        this.M = d_b.M;
        this.N = d_b.N;
        this.O = d_b.O;
        this.P = d_b.P;
        this.Q = d_b.Q;
        this.R = d_b.R;
        this.S = d_b.S;
        this.T = d_b.T;
        this.U = d_b.U;
        this.V = d_b.V;
        this.W = d_b.W;
        this.X = d_b.X;
        this.Y = d_b.Y;
        this.Z = d_b.Z;
        this.a0 = d_b.a0;
        this.b0 = d_b.b0;
        this.c0 = d_b.c0;
        this.d0 = d_b.d0;
        this.e0 = d_b.e0;
        this.f0 = d_b.f0;
        this.g0 = d_b.g0;
        this.h0 = d_b.h0;
        this.i0 = d_b.i0;
        this.j0 = d_b.j0;
        this.m0 = d_b.m0;
        int[] iArr = d_b.k0;
        if (iArr == null || d_b.l0 != null) {
            this.k0 = null;
        } else {
            this.k0 = Arrays.copyOf(iArr, iArr.length);
        }
        this.l0 = d_b.l0;
        this.n0 = d_b.n0;
        this.o0 = d_b.o0;
        this.p0 = d_b.p0;
        this.q0 = d_b.q0;
    }

    public void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t24.a4);
        this.b = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = r0.get(index);
            switch (i2) {
                case 1:
                    this.r = d.a(typedArrayObtainStyledAttributes, index, this.r);
                    break;
                case 2:
                    this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                    break;
                case 3:
                    this.q = d.a(typedArrayObtainStyledAttributes, index, this.q);
                    break;
                case 4:
                    this.p = d.a(typedArrayObtainStyledAttributes, index, this.p);
                    break;
                case 5:
                    this.A = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                    break;
                case 7:
                    this.F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                    break;
                case 8:
                    this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                    break;
                case 9:
                    this.x = d.a(typedArrayObtainStyledAttributes, index, this.x);
                    break;
                case 10:
                    this.w = d.a(typedArrayObtainStyledAttributes, index, this.w);
                    break;
                case 11:
                    this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                    break;
                case 12:
                    this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                    break;
                case 13:
                    this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                    break;
                case 14:
                    this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                    break;
                case 15:
                    this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                    break;
                case 16:
                    this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                    break;
                case 17:
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                    break;
                case 18:
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                    break;
                case 19:
                    this.h = typedArrayObtainStyledAttributes.getFloat(index, this.h);
                    break;
                case 20:
                    this.y = typedArrayObtainStyledAttributes.getFloat(index, this.y);
                    break;
                case JSONToken.SET /* 21 */:
                    this.e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.e);
                    break;
                case JSONToken.TREE_SET /* 22 */:
                    this.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.d);
                    break;
                case JSONToken.UNDEFINED /* 23 */:
                    this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                    break;
                case JSONToken.SEMI /* 24 */:
                    this.j = d.a(typedArrayObtainStyledAttributes, index, this.j);
                    break;
                case JSONToken.DOT /* 25 */:
                    this.k = d.a(typedArrayObtainStyledAttributes, index, this.k);
                    break;
                case JSONToken.HEX /* 26 */:
                    this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                    break;
                case 27:
                    this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                    break;
                case 28:
                    this.l = d.a(typedArrayObtainStyledAttributes, index, this.l);
                    break;
                case 29:
                    this.m = d.a(typedArrayObtainStyledAttributes, index, this.m);
                    break;
                case 30:
                    this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                    break;
                case 31:
                    this.u = d.a(typedArrayObtainStyledAttributes, index, this.u);
                    break;
                case 32:
                    this.v = d.a(typedArrayObtainStyledAttributes, index, this.v);
                    break;
                case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
                    this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                    break;
                case 34:
                    this.o = d.a(typedArrayObtainStyledAttributes, index, this.o);
                    break;
                case 35:
                    this.n = d.a(typedArrayObtainStyledAttributes, index, this.n);
                    break;
                case 36:
                    this.z = typedArrayObtainStyledAttributes.getFloat(index, this.z);
                    break;
                case 37:
                    this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                    break;
                case 38:
                    this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                    break;
                case 39:
                    this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                    break;
                case 40:
                    this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                    break;
                case 41:
                    d.k(this, typedArrayObtainStyledAttributes, index, 0);
                    break;
                case 42:
                    d.k(this, typedArrayObtainStyledAttributes, index, 1);
                    break;
                default:
                    switch (i2) {
                        case 61:
                            this.B = d.a(typedArrayObtainStyledAttributes, index, this.B);
                            break;
                        case 62:
                            this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                            break;
                        case 63:
                            this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                            break;
                        default:
                            switch (i2) {
                                case 69:
                                    this.f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 70:
                                    this.g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case 72:
                                    this.h0 = typedArrayObtainStyledAttributes.getInt(index, this.h0);
                                    break;
                                case 73:
                                    this.i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.i0);
                                    break;
                                case 74:
                                    this.l0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 75:
                                    this.p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.p0);
                                    break;
                                case 76:
                                    this.q0 = typedArrayObtainStyledAttributes.getInt(index, this.q0);
                                    break;
                                case 77:
                                    this.s = d.a(typedArrayObtainStyledAttributes, index, this.s);
                                    break;
                                case 78:
                                    this.t = d.a(typedArrayObtainStyledAttributes, index, this.t);
                                    break;
                                case 79:
                                    this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                    break;
                                case 80:
                                    this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                    break;
                                case 81:
                                    this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                    break;
                                case 82:
                                    this.a0 = typedArrayObtainStyledAttributes.getInt(index, this.a0);
                                    break;
                                case 83:
                                    this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                    break;
                                case 84:
                                    this.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.b0);
                                    break;
                                case 85:
                                    this.e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.e0);
                                    break;
                                case 86:
                                    this.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.d0);
                                    break;
                                case 87:
                                    this.n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.n0);
                                    break;
                                case 88:
                                    this.o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.o0);
                                    break;
                                case 89:
                                    this.m0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 90:
                                    this.i = typedArrayObtainStyledAttributes.getBoolean(index, this.i);
                                    break;
                                case 91:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + r0.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + r0.get(index));
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
