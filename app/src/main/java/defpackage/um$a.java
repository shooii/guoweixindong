package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class um$a implements Parcelable {
    public static final Parcelable$Creator<um$a> CREATOR = new um$a$a();
    public int a;
    public Integer b;
    public Integer c;
    public int d;
    public int e;
    public int f;
    public Locale g;
    public CharSequence h;
    public int i;
    public int j;
    public Integer k;
    public Boolean l;
    public Integer m;
    public Integer n;
    public Integer o;
    public Integer p;
    public Integer q;
    public Integer r;

    public um$a(Parcel parcel) {
        this.d = 255;
        this.e = -2;
        this.f = -2;
        this.l = Boolean.TRUE;
        this.a = parcel.readInt();
        this.b = (Integer) parcel.readSerializable();
        this.c = (Integer) parcel.readSerializable();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.h = parcel.readString();
        this.i = parcel.readInt();
        this.k = (Integer) parcel.readSerializable();
        this.m = (Integer) parcel.readSerializable();
        this.n = (Integer) parcel.readSerializable();
        this.o = (Integer) parcel.readSerializable();
        this.p = (Integer) parcel.readSerializable();
        this.q = (Integer) parcel.readSerializable();
        this.r = (Integer) parcel.readSerializable();
        this.l = (Boolean) parcel.readSerializable();
        this.g = (Locale) parcel.readSerializable();
    }

    public static /* synthetic */ Boolean A(um$a um_a) {
        return um_a.l;
    }

    public static /* synthetic */ Boolean B(um$a um_a, Boolean bool) {
        um_a.l = bool;
        return bool;
    }

    public static /* synthetic */ int C(um$a um_a) {
        return um_a.f;
    }

    public static /* synthetic */ int D(um$a um_a, int i) {
        um_a.f = i;
        return i;
    }

    public static /* synthetic */ int E(um$a um_a) {
        return um_a.e;
    }

    public static /* synthetic */ int F(um$a um_a, int i) {
        um_a.e = i;
        return i;
    }

    public static /* synthetic */ Integer G(um$a um_a) {
        return um_a.b;
    }

    public static /* synthetic */ Integer H(um$a um_a, Integer num) {
        um_a.b = num;
        return num;
    }

    public static /* synthetic */ Integer I(um$a um_a) {
        return um_a.c;
    }

    public static /* synthetic */ Integer J(um$a um_a, Integer num) {
        um_a.c = num;
        return num;
    }

    public static /* synthetic */ int a(um$a um_a) {
        return um_a.a;
    }

    public static /* synthetic */ int b(um$a um_a, int i) {
        um_a.a = i;
        return i;
    }

    public static /* synthetic */ int c(um$a um_a) {
        return um_a.d;
    }

    public static /* synthetic */ Integer d(um$a um_a) {
        return um_a.k;
    }

    public static /* synthetic */ Integer e(um$a um_a, Integer num) {
        um_a.k = num;
        return num;
    }

    public static /* synthetic */ int f(um$a um_a, int i) {
        um_a.d = i;
        return i;
    }

    public static /* synthetic */ Integer g(um$a um_a) {
        return um_a.m;
    }

    public static /* synthetic */ Integer h(um$a um_a, Integer num) {
        um_a.m = num;
        return num;
    }

    public static /* synthetic */ Integer i(um$a um_a) {
        return um_a.n;
    }

    public static /* synthetic */ Integer j(um$a um_a, Integer num) {
        um_a.n = num;
        return num;
    }

    public static /* synthetic */ Integer k(um$a um_a) {
        return um_a.o;
    }

    public static /* synthetic */ Integer l(um$a um_a, Integer num) {
        um_a.o = num;
        return num;
    }

    public static /* synthetic */ Integer m(um$a um_a) {
        return um_a.p;
    }

    public static /* synthetic */ Integer n(um$a um_a, Integer num) {
        um_a.p = num;
        return num;
    }

    public static /* synthetic */ Integer o(um$a um_a) {
        return um_a.q;
    }

    public static /* synthetic */ Integer p(um$a um_a, Integer num) {
        um_a.q = num;
        return num;
    }

    public static /* synthetic */ Integer q(um$a um_a) {
        return um_a.r;
    }

    public static /* synthetic */ Integer r(um$a um_a, Integer num) {
        um_a.r = num;
        return num;
    }

    public static /* synthetic */ Locale s(um$a um_a) {
        return um_a.g;
    }

    public static /* synthetic */ Locale t(um$a um_a, Locale locale) {
        um_a.g = locale;
        return locale;
    }

    public static /* synthetic */ CharSequence u(um$a um_a) {
        return um_a.h;
    }

    public static /* synthetic */ CharSequence v(um$a um_a, CharSequence charSequence) {
        um_a.h = charSequence;
        return charSequence;
    }

    public static /* synthetic */ int w(um$a um_a) {
        return um_a.i;
    }

    public static /* synthetic */ int x(um$a um_a, int i) {
        um_a.i = i;
        return i;
    }

    public static /* synthetic */ int y(um$a um_a) {
        return um_a.j;
    }

    public static /* synthetic */ int z(um$a um_a, int i) {
        um_a.j = i;
        return i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeSerializable(this.b);
        parcel.writeSerializable(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        CharSequence charSequence = this.h;
        parcel.writeString(charSequence == null ? null : charSequence.toString());
        parcel.writeInt(this.i);
        parcel.writeSerializable(this.k);
        parcel.writeSerializable(this.m);
        parcel.writeSerializable(this.n);
        parcel.writeSerializable(this.o);
        parcel.writeSerializable(this.p);
        parcel.writeSerializable(this.q);
        parcel.writeSerializable(this.r);
        parcel.writeSerializable(this.l);
        parcel.writeSerializable(this.g);
    }

    public um$a() {
        this.d = 255;
        this.e = -2;
        this.f = -2;
        this.l = Boolean.TRUE;
    }
}
