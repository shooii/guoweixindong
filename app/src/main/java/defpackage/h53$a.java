package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h53$a {
    public final Bundle a;
    public IconCompat b;
    public final f54[] c;
    public final f54[] d;
    public boolean e;
    public boolean f;
    public final int g;
    public final boolean h;
    public int i;
    public CharSequence j;
    public PendingIntent k;
    public boolean l;

    public h53$a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, f54[] f54VarArr, f54[] f54VarArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
        this.f = true;
        this.b = iconCompat;
        if (iconCompat != null && iconCompat.e() == 2) {
            this.i = iconCompat.c();
        }
        this.j = h53$d.d(charSequence);
        this.k = pendingIntent;
        this.a = bundle == null ? new Bundle() : bundle;
        this.c = f54VarArr;
        this.d = f54VarArr2;
        this.e = z;
        this.g = i;
        this.f = z2;
        this.h = z3;
        this.l = z4;
    }

    public PendingIntent a() {
        return this.k;
    }

    public boolean b() {
        return this.e;
    }

    public Bundle c() {
        return this.a;
    }

    public IconCompat d() {
        int i;
        IconCompat iconCompat = this.b;
        if (iconCompat != null || (i = this.i) == 0) {
            return iconCompat;
        }
        IconCompat iconCompatB = IconCompat.b(null, "", i);
        this.b = iconCompatB;
        return iconCompatB;
    }

    public f54[] e() {
        return this.c;
    }

    public int f() {
        return this.g;
    }

    public boolean g() {
        return this.f;
    }

    public CharSequence h() {
        return this.j;
    }

    public boolean i() {
        return this.l;
    }

    public boolean j() {
        return this.h;
    }

    public h53$a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
    }

    public h53$a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        this(i != 0 ? IconCompat.b(null, "", i) : null, charSequence, pendingIntent);
    }
}
