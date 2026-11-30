package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h53$d {
    public boolean A;
    public boolean B;
    public String C;
    public Bundle D;
    public int E;
    public int F;
    public Notification G;
    public RemoteViews H;
    public RemoteViews I;
    public RemoteViews J;
    public String K;
    public int L;
    public String M;
    public long N;
    public int O;
    public int P;
    public boolean Q;
    public Notification R;
    public boolean S;
    public Object T;
    public ArrayList U;
    public Context a;
    public ArrayList b;
    public ArrayList c;
    public ArrayList d;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public PendingIntent h;
    public RemoteViews i;
    public IconCompat j;
    public CharSequence k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public h53$e p;
    public CharSequence q;
    public CharSequence r;
    public CharSequence[] s;
    public int t;
    public int u;
    public boolean v;
    public String w;
    public boolean x;
    public String y;
    public boolean z;

    public h53$d(Context context, String str) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.n = true;
        this.z = false;
        this.E = 0;
        this.F = 0;
        this.L = 0;
        this.O = 0;
        this.P = 0;
        Notification notification = new Notification();
        this.R = notification;
        this.a = context;
        this.K = str;
        notification.when = System.currentTimeMillis();
        this.R.audioStreamType = -1;
        this.m = 0;
        this.U = new ArrayList();
        this.Q = true;
    }

    public static CharSequence d(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public h53$d a(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        this.b.add(new h53$a(i, charSequence, pendingIntent));
        return this;
    }

    public Notification b() {
        return new i53(this).c();
    }

    public Bundle c() {
        Bundle bundle = this.D;
        if (bundle != null) {
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        this.D = bundle2;
        return bundle2;
    }

    public h53$d e(boolean z) {
        j(16, z);
        return this;
    }

    public h53$d f(String str) {
        this.K = str;
        return this;
    }

    public h53$d g(PendingIntent pendingIntent) {
        this.g = pendingIntent;
        return this;
    }

    public h53$d h(CharSequence charSequence) {
        this.f = d(charSequence);
        return this;
    }

    public h53$d i(CharSequence charSequence) {
        this.e = d(charSequence);
        return this;
    }

    public final void j(int i, boolean z) {
        Notification notification = this.R;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public h53$d k(boolean z) {
        this.z = z;
        return this;
    }

    public h53$d l(boolean z) {
        j(2, z);
        return this;
    }

    public h53$d m(int i) {
        this.m = i;
        return this;
    }

    public h53$d n(int i, int i2, boolean z) {
        this.t = i;
        this.u = i2;
        this.v = z;
        return this;
    }

    public h53$d o(int i) {
        this.R.icon = i;
        return this;
    }

    public h53$d p(h53$e h53_e) {
        if (this.p != h53_e) {
            this.p = h53_e;
            if (h53_e != null) {
                h53_e.g(this);
            }
        }
        return this;
    }

    public h53$d q(CharSequence charSequence) {
        this.R.tickerText = d(charSequence);
        return this;
    }

    public h53$d r(long j) {
        this.R.when = j;
        return this;
    }

    public h53$d(Context context) {
        this(context, null);
    }
}
