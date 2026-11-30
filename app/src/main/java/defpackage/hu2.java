package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.location.AMapLocation;
import com.google.common.collect.p;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hu2 {
    public static final hu2 J = new hu2$b().K();
    public static final String K = f85.A0(0);
    public static final String L = f85.A0(1);
    public static final String M = f85.A0(2);
    public static final String N = f85.A0(3);
    public static final String O = f85.A0(4);
    public static final String P = f85.A0(5);
    public static final String Q = f85.A0(6);
    public static final String R = f85.A0(8);
    public static final String S = f85.A0(9);
    public static final String T = f85.A0(10);
    public static final String U = f85.A0(11);
    public static final String V = f85.A0(12);
    public static final String W = f85.A0(13);
    public static final String X = f85.A0(14);
    public static final String Y = f85.A0(15);
    public static final String Z = f85.A0(16);
    public static final String a0 = f85.A0(17);
    public static final String b0 = f85.A0(18);
    public static final String c0 = f85.A0(19);
    public static final String d0 = f85.A0(20);
    public static final String e0 = f85.A0(21);
    public static final String f0 = f85.A0(22);
    public static final String g0 = f85.A0(23);
    public static final String h0 = f85.A0(24);
    public static final String i0 = f85.A0(25);
    public static final String j0 = f85.A0(26);
    public static final String k0 = f85.A0(27);
    public static final String l0 = f85.A0(28);
    public static final String m0 = f85.A0(29);
    public static final String n0 = f85.A0(30);
    public static final String o0 = f85.A0(31);
    public static final String p0 = f85.A0(32);
    public static final String q0 = f85.A0(33);
    public static final String r0 = f85.A0(34);
    public static final String s0 = f85.A0(1000);
    public final CharSequence A;
    public final Integer B;
    public final Integer C;
    public final CharSequence D;
    public final CharSequence E;
    public final CharSequence F;
    public final Integer G;
    public final Bundle H;
    public final p I;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Long h;
    public final byte[] i;
    public final Integer j;
    public final Uri k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final Boolean o;
    public final Boolean p;
    public final Integer q;
    public final Integer r;
    public final Integer s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final CharSequence x;
    public final CharSequence y;
    public final CharSequence z;

    public hu2(hu2$b hu2_b) {
        Boolean boolA = hu2$b.a(hu2_b);
        Integer numL = hu2$b.l(hu2_b);
        Integer numW = hu2$b.w(hu2_b);
        if (boolA != null) {
            if (!boolA.booleanValue()) {
                numL = -1;
            } else if (numL == null || numL.intValue() == -1) {
                numL = Integer.valueOf(numW != null ? b(numW.intValue()) : 0);
            }
        } else if (numL != null) {
            boolean z = numL.intValue() != -1;
            boolA = Boolean.valueOf(z);
            if (z && numW == null) {
                numW = Integer.valueOf(c(numL.intValue()));
            }
        }
        this.a = hu2$b.E(hu2_b);
        this.b = hu2$b.F(hu2_b);
        this.c = hu2$b.G(hu2_b);
        this.d = hu2$b.H(hu2_b);
        this.e = hu2$b.I(hu2_b);
        this.f = hu2$b.J(hu2_b);
        this.g = hu2$b.b(hu2_b);
        this.h = hu2$b.c(hu2_b);
        hu2$b.d(hu2_b);
        hu2$b.e(hu2_b);
        this.i = hu2$b.f(hu2_b);
        this.j = hu2$b.g(hu2_b);
        this.k = hu2$b.h(hu2_b);
        this.l = hu2$b.i(hu2_b);
        this.m = hu2$b.j(hu2_b);
        this.n = numL;
        this.o = boolA;
        this.p = hu2$b.k(hu2_b);
        this.q = hu2$b.m(hu2_b);
        this.r = hu2$b.m(hu2_b);
        this.s = hu2$b.n(hu2_b);
        this.t = hu2$b.o(hu2_b);
        this.u = hu2$b.p(hu2_b);
        this.v = hu2$b.q(hu2_b);
        this.w = hu2$b.r(hu2_b);
        this.x = hu2$b.s(hu2_b);
        this.y = hu2$b.t(hu2_b);
        this.z = hu2$b.u(hu2_b);
        this.A = hu2$b.v(hu2_b);
        this.B = hu2$b.x(hu2_b);
        this.C = hu2$b.y(hu2_b);
        this.D = hu2$b.z(hu2_b);
        this.E = hu2$b.A(hu2_b);
        this.F = hu2$b.B(hu2_b);
        this.G = numW;
        this.I = hu2$b.C(hu2_b);
        this.H = hu2$b.D(hu2_b);
    }

    public static int b(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 31:
            case 32:
            case AMapLocation.ERROR_CODE_NO_COMPENSATION_CACHE /* 33 */:
            case 34:
            case 35:
                return 1;
            case 20:
            case JSONToken.HEX /* 26 */:
            case 27:
            case 28:
            case 29:
            case 30:
            default:
                return 0;
            case JSONToken.SET /* 21 */:
                return 2;
            case JSONToken.TREE_SET /* 22 */:
                return 3;
            case JSONToken.UNDEFINED /* 23 */:
                return 4;
            case JSONToken.SEMI /* 24 */:
                return 5;
            case JSONToken.DOT /* 25 */:
                return 6;
        }
    }

    public static int c(int i) {
        switch (i) {
            case 1:
                return 0;
            case 2:
                return 21;
            case 3:
                return 22;
            case 4:
                return 23;
            case 5:
                return 24;
            case 6:
                return 25;
            default:
                return 20;
        }
    }

    public hu2$b a() {
        return new hu2$b(this, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hu2.class == obj.getClass()) {
            hu2 hu2Var = (hu2) obj;
            if (TextUtils.equals(this.a, hu2Var.a) && TextUtils.equals(this.b, hu2Var.b) && TextUtils.equals(this.c, hu2Var.c) && TextUtils.equals(this.d, hu2Var.d) && TextUtils.equals(this.e, hu2Var.e) && TextUtils.equals(this.f, hu2Var.f) && TextUtils.equals(this.g, hu2Var.g) && Objects.equals(this.h, hu2Var.h) && Arrays.equals(this.i, hu2Var.i) && Objects.equals(this.j, hu2Var.j) && Objects.equals(this.k, hu2Var.k) && Objects.equals(this.l, hu2Var.l) && Objects.equals(this.m, hu2Var.m) && Objects.equals(this.n, hu2Var.n) && Objects.equals(this.o, hu2Var.o) && Objects.equals(this.p, hu2Var.p) && Objects.equals(this.r, hu2Var.r) && Objects.equals(this.s, hu2Var.s) && Objects.equals(this.t, hu2Var.t) && Objects.equals(this.u, hu2Var.u) && Objects.equals(this.v, hu2Var.v) && Objects.equals(this.w, hu2Var.w) && TextUtils.equals(this.x, hu2Var.x) && TextUtils.equals(this.z, hu2Var.z) && TextUtils.equals(this.A, hu2Var.A) && Objects.equals(this.B, hu2Var.B) && Objects.equals(this.C, hu2Var.C) && TextUtils.equals(this.D, hu2Var.D) && TextUtils.equals(this.E, hu2Var.E) && TextUtils.equals(this.F, hu2Var.F) && Objects.equals(this.G, hu2Var.G) && Objects.equals(this.I, hu2Var.I)) {
                if ((this.H == null) == (hu2Var.H == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, null, null, Integer.valueOf(Arrays.hashCode(this.i)), this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, Boolean.valueOf(this.H == null), this.I);
    }

    public /* synthetic */ hu2(hu2$b hu2_b, hu2$a hu2_a) {
        this(hu2_b);
    }
}
