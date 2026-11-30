package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender$SendIntentException;
import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant$HaKey;
import defpackage.bi3;
import defpackage.bi3$a;
import defpackage.ew3;
import defpackage.gb4;
import defpackage.hi0;
import defpackage.k1;
import defpackage.y06;
import defpackage.zf0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class Status extends k1 implements ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final hi0 d;
    public static final Status e = new Status(-1);
    public static final Status f = new Status(0);
    public static final Status g = new Status(14);
    public static final Status h = new Status(8);
    public static final Status i = new Status(15);
    public static final Status j = new Status(16);
    public static final Status l = new Status(17);
    public static final Status k = new Status(18);
    public static final Parcelable$Creator<Status> CREATOR = new y06();

    public Status(int i2, String str, PendingIntent pendingIntent, hi0 hi0Var) {
        this.a = i2;
        this.b = str;
        this.c = pendingIntent;
        this.d = hi0Var;
    }

    public hi0 a() {
        return this.d;
    }

    public PendingIntent b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public String d() {
        return this.b;
    }

    public boolean e() {
        return this.c != null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && bi3.a(this.b, status.b) && bi3.a(this.c, status.c) && bi3.a(this.d, status.d);
    }

    public boolean f() {
        return this.a <= 0;
    }

    public void g(Activity activity, int i2) throws IntentSender$SendIntentException {
        if (e()) {
            PendingIntent pendingIntent = this.c;
            ew3.k(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i2, null, 0, 0, 0);
        }
    }

    public final String h() {
        String str = this.b;
        return str != null ? str : zf0.a(this.a);
    }

    public int hashCode() {
        return bi3.b(Integer.valueOf(this.a), this.b, this.c, this.d);
    }

    public String toString() {
        bi3$a bi3_aC = bi3.c(this);
        bi3_aC.a(HiAnalyticsConstant$HaKey.BI_KEY_RESULT, h());
        bi3_aC.a("resolution", this.c);
        return bi3_aC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, c());
        gb4.n(parcel, 2, d(), false);
        gb4.m(parcel, 3, this.c, i2, false);
        gb4.m(parcel, 4, a(), i2, false);
        gb4.b(parcel, iA);
    }

    public Status(int i2) {
        this(i2, (String) null);
    }

    public Status(hi0 hi0Var, String str) {
        this(hi0Var, str, 17);
    }

    public Status(int i2, String str) {
        this(i2, str, (PendingIntent) null);
    }

    public Status(hi0 hi0Var, String str, int i2) {
        this(i2, str, hi0Var.c(), hi0Var);
    }

    public Status(int i2, String str, PendingIntent pendingIntent) {
        this(i2, str, pendingIntent, null);
    }
}
