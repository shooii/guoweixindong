package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout$Alignment;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vl0 {
    public final CharSequence a;
    public final Layout$Alignment b;
    public final Layout$Alignment c;
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;
    public final int r;
    public static final vl0 s = new vl0$b().o("").a();
    public static final String t = f85.A0(0);
    public static final String u = f85.A0(17);
    public static final String v = f85.A0(1);
    public static final String w = f85.A0(2);
    public static final String x = f85.A0(3);
    public static final String y = f85.A0(18);
    public static final String z = f85.A0(4);
    public static final String A = f85.A0(5);
    public static final String B = f85.A0(6);
    public static final String C = f85.A0(7);
    public static final String D = f85.A0(8);
    public static final String E = f85.A0(9);
    public static final String F = f85.A0(10);
    public static final String G = f85.A0(11);
    public static final String H = f85.A0(12);
    public static final String I = f85.A0(13);
    public static final String J = f85.A0(14);
    public static final String K = f85.A0(15);
    public static final String L = f85.A0(16);
    public static final String M = f85.A0(19);

    public vl0(CharSequence charSequence, Layout$Alignment layout$Alignment, Layout$Alignment layout$Alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z2, int i5, int i6, float f6, int i7) {
        if (charSequence == null) {
            fw3.n(bitmap);
        } else {
            fw3.d(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.b = layout$Alignment;
        this.c = layout$Alignment2;
        this.d = bitmap;
        this.e = f;
        this.f = i;
        this.g = i2;
        this.h = f2;
        this.i = i3;
        this.j = f4;
        this.k = f5;
        this.l = z2;
        this.m = i5;
        this.n = i4;
        this.o = f3;
        this.p = i6;
        this.q = f6;
        this.r = i7;
    }

    public static vl0 b(Bundle bundle) {
        vl0$b vl0_b = new vl0$b();
        CharSequence charSequence = bundle.getCharSequence(t);
        if (charSequence != null) {
            vl0_b.o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(u);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                int size = parcelableArrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = parcelableArrayList.get(i);
                    i++;
                    qm0.c((Bundle) obj, spannableStringValueOf);
                }
                vl0_b.o(spannableStringValueOf);
            }
        }
        Layout$Alignment layout$Alignment = (Layout$Alignment) bundle.getSerializable(v);
        if (layout$Alignment != null) {
            vl0_b.p(layout$Alignment);
        }
        Layout$Alignment layout$Alignment2 = (Layout$Alignment) bundle.getSerializable(w);
        if (layout$Alignment2 != null) {
            vl0_b.j(layout$Alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(x);
        if (bitmap != null) {
            vl0_b.f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(y);
            if (byteArray != null) {
                vl0_b.f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = z;
        if (bundle.containsKey(str)) {
            String str2 = A;
            if (bundle.containsKey(str2)) {
                vl0_b.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = B;
        if (bundle.containsKey(str3)) {
            vl0_b.i(bundle.getInt(str3));
        }
        String str4 = C;
        if (bundle.containsKey(str4)) {
            vl0_b.k(bundle.getFloat(str4));
        }
        String str5 = D;
        if (bundle.containsKey(str5)) {
            vl0_b.l(bundle.getInt(str5));
        }
        String str6 = F;
        if (bundle.containsKey(str6)) {
            String str7 = E;
            if (bundle.containsKey(str7)) {
                vl0_b.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = G;
        if (bundle.containsKey(str8)) {
            vl0_b.n(bundle.getFloat(str8));
        }
        String str9 = H;
        if (bundle.containsKey(str9)) {
            vl0_b.g(bundle.getFloat(str9));
        }
        String str10 = I;
        if (bundle.containsKey(str10)) {
            vl0_b.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(J, false)) {
            vl0_b.b();
        }
        String str11 = K;
        if (bundle.containsKey(str11)) {
            vl0_b.r(bundle.getInt(str11));
        }
        String str12 = L;
        if (bundle.containsKey(str12)) {
            vl0_b.m(bundle.getFloat(str12));
        }
        String str13 = M;
        if (bundle.containsKey(str13)) {
            vl0_b.t(bundle.getInt(str13));
        }
        return vl0_b.a();
    }

    public vl0$b a() {
        return new vl0$b(this, null);
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(t, charSequence);
            CharSequence charSequence2 = this.a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<? extends Parcelable> arrayListA = qm0.a((Spanned) charSequence2);
                if (!arrayListA.isEmpty()) {
                    bundle.putParcelableArrayList(u, arrayListA);
                }
            }
        }
        bundle.putSerializable(v, this.b);
        bundle.putSerializable(w, this.c);
        bundle.putFloat(z, this.e);
        bundle.putInt(A, this.f);
        bundle.putInt(B, this.g);
        bundle.putFloat(C, this.h);
        bundle.putInt(D, this.i);
        bundle.putInt(E, this.n);
        bundle.putFloat(F, this.o);
        bundle.putFloat(G, this.j);
        bundle.putFloat(H, this.k);
        bundle.putBoolean(J, this.l);
        bundle.putInt(I, this.m);
        bundle.putInt(K, this.p);
        bundle.putFloat(L, this.q);
        bundle.putInt(M, this.r);
        return bundle;
    }

    public Bundle d() {
        Bundle bundleC = c();
        if (this.d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            fw3.s(this.d.compress(Bitmap$CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleC.putByteArray(y, byteArrayOutputStream.toByteArray());
        }
        return bundleC;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vl0.class == obj.getClass()) {
            vl0 vl0Var = (vl0) obj;
            if (TextUtils.equals(this.a, vl0Var.a) && this.b == vl0Var.b && this.c == vl0Var.c) {
                Bitmap bitmap = this.d;
                Bitmap bitmap2 = vl0Var.d;
                if (bitmap != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) {
                    if (this.e == vl0Var.e && this.f == vl0Var.f && this.g == vl0Var.g && this.h == vl0Var.h && this.i == vl0Var.i && this.j == vl0Var.j && this.k == vl0Var.k && this.l == vl0Var.l && this.m == vl0Var.m && this.n == vl0Var.n && this.o == vl0Var.o && this.p == vl0Var.p && this.q == vl0Var.q && this.r == vl0Var.r) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Float.valueOf(this.h), Integer.valueOf(this.i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q), Integer.valueOf(this.r));
    }

    public /* synthetic */ vl0(CharSequence charSequence, Layout$Alignment layout$Alignment, Layout$Alignment layout$Alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z2, int i5, int i6, float f6, int i7, vl0$a vl0_a) {
        this(charSequence, layout$Alignment, layout$Alignment2, bitmap, f, i, i2, f2, i3, i4, f3, f4, f5, z2, i5, i6, f6, i7);
    }
}
