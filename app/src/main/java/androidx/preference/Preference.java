package androidx.preference;

import android.R$attr;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.View$OnClickListener;
import defpackage.e55;
import defpackage.g04;
import defpackage.lw3;
import defpackage.ow3;
import defpackage.u14;
import defpackage.x24;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Preference implements Comparable<Preference> {
    public List A;
    public Preference$b B;
    public final View$OnClickListener C;
    public final Context a;
    public int b;
    public int c;
    public CharSequence d;
    public CharSequence e;
    public int f;
    public String g;
    public Intent h;
    public String i;
    public boolean j;
    public boolean k;
    public boolean l;
    public String m;
    public Object n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        this.b = Integer.MAX_VALUE;
        this.c = 0;
        this.j = true;
        this.k = true;
        this.l = true;
        this.o = true;
        this.p = true;
        this.q = true;
        this.r = true;
        this.s = true;
        this.u = true;
        this.x = true;
        this.y = u14.a;
        this.C = new Preference$a(this);
        this.a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.H, i, i2);
        this.f = e55.l(typedArrayObtainStyledAttributes, x24.f0, x24.I, 0);
        this.g = e55.m(typedArrayObtainStyledAttributes, x24.i0, x24.O);
        this.d = e55.n(typedArrayObtainStyledAttributes, x24.q0, x24.M);
        this.e = e55.n(typedArrayObtainStyledAttributes, x24.p0, x24.P);
        this.b = e55.d(typedArrayObtainStyledAttributes, x24.k0, x24.Q, Integer.MAX_VALUE);
        this.i = e55.m(typedArrayObtainStyledAttributes, x24.e0, x24.V);
        this.y = e55.l(typedArrayObtainStyledAttributes, x24.j0, x24.L, u14.a);
        this.z = e55.l(typedArrayObtainStyledAttributes, x24.r0, x24.R, 0);
        this.j = e55.b(typedArrayObtainStyledAttributes, x24.d0, x24.K, true);
        this.k = e55.b(typedArrayObtainStyledAttributes, x24.m0, x24.N, true);
        this.l = e55.b(typedArrayObtainStyledAttributes, x24.l0, x24.J, true);
        this.m = e55.m(typedArrayObtainStyledAttributes, x24.b0, x24.S);
        int i3 = x24.Y;
        this.r = e55.b(typedArrayObtainStyledAttributes, i3, i3, this.k);
        int i4 = x24.Z;
        this.s = e55.b(typedArrayObtainStyledAttributes, i4, i4, this.k);
        if (typedArrayObtainStyledAttributes.hasValue(x24.a0)) {
            this.n = A(typedArrayObtainStyledAttributes, x24.a0);
        } else if (typedArrayObtainStyledAttributes.hasValue(x24.T)) {
            this.n = A(typedArrayObtainStyledAttributes, x24.T);
        }
        this.x = e55.b(typedArrayObtainStyledAttributes, x24.n0, x24.U, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(x24.o0);
        this.t = zHasValue;
        if (zHasValue) {
            this.u = e55.b(typedArrayObtainStyledAttributes, x24.o0, x24.W, true);
        }
        this.v = e55.b(typedArrayObtainStyledAttributes, x24.g0, x24.X, false);
        int i5 = x24.h0;
        this.q = e55.b(typedArrayObtainStyledAttributes, i5, i5, true);
        int i6 = x24.c0;
        this.w = e55.b(typedArrayObtainStyledAttributes, i6, i6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public Object A(TypedArray typedArray, int i) {
        return null;
    }

    public void B(Preference preference, boolean z) {
        if (this.p == z) {
            this.p = !z;
            x(I());
            w();
        }
    }

    public void C() {
        if (u() && v()) {
            y();
            k();
            if (this.h != null) {
                c().startActivity(this.h);
            }
        }
    }

    public void D(View view) {
        C();
    }

    public boolean E(boolean z) {
        if (!J()) {
            return false;
        }
        if (z == g(!z)) {
            return true;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public boolean F(int i) {
        if (!J()) {
            return false;
        }
        if (i == h(~i)) {
            return true;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public boolean G(String str) {
        if (!J()) {
            return false;
        }
        Object obj = null;
        if (TextUtils.equals(str, i(null))) {
            return true;
        }
        j();
        obj.getClass();
        throw null;
    }

    public final void H(Preference$b preference$b) {
        this.B = preference$b;
        w();
    }

    public boolean I() {
        return !u();
    }

    public boolean J() {
        return false;
    }

    public boolean a(Object obj) {
        return true;
    }

    public int b(Preference preference) {
        int i = this.b;
        int i2 = preference.b;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.d;
        CharSequence charSequence2 = preference.d;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.d.toString());
    }

    public Context c() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Preference preference) {
        return b(preference);
    }

    public StringBuilder d() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequenceN = n();
        if (!TextUtils.isEmpty(charSequenceN)) {
            sb.append(charSequenceN);
            sb.append(' ');
        }
        CharSequence charSequenceL = l();
        if (!TextUtils.isEmpty(charSequenceL)) {
            sb.append(charSequenceL);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb;
    }

    public String e() {
        return this.i;
    }

    public Intent f() {
        return this.h;
    }

    public boolean g(boolean z) {
        if (!J()) {
            return z;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public int h(int i) {
        if (!J()) {
            return i;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public String i(String str) {
        if (!J()) {
            return str;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public lw3 j() {
        return null;
    }

    public ow3 k() {
        return null;
    }

    public CharSequence l() {
        return m() != null ? m().a(this) : this.e;
    }

    public final Preference$b m() {
        return this.B;
    }

    public CharSequence n() {
        return this.d;
    }

    public boolean t() {
        return !TextUtils.isEmpty(this.g);
    }

    public String toString() {
        return d().toString();
    }

    public boolean u() {
        return this.j && this.o && this.p;
    }

    public boolean v() {
        return this.k;
    }

    public void x(boolean z) {
        List list = this.A;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((Preference) list.get(i)).z(this, z);
        }
    }

    public void z(Preference preference, boolean z) {
        if (this.o == z) {
            this.o = !z;
            x(I());
            w();
        }
    }

    public void w() {
    }

    public void y() {
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e55.a(context, g04.g, R$attr.preferenceStyle));
    }
}
