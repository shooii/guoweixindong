package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.bw5;
import defpackage.ew3;
import defpackage.gb4;
import defpackage.k1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class Scope extends k1 implements ReflectedParcelable {
    public static final Parcelable$Creator<Scope> CREATOR = new bw5();
    public final int a;
    public final String b;

    public Scope(int i, String str) {
        ew3.f(str, "scopeUri must not be null or empty");
        this.a = i;
        this.b = str;
    }

    public String a() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.b.equals(((Scope) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, i2);
        gb4.n(parcel, 2, a(), false);
        gb4.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
