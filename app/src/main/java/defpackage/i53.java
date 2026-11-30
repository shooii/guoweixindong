package defpackage;

import android.app.Notification;
import android.app.Notification$Action$Builder;
import android.app.Notification$Builder;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i53 implements g53 {
    public final Context a;
    public final Notification$Builder b;
    public final h53$d c;
    public RemoteViews d;
    public RemoteViews e;
    public final List f = new ArrayList();
    public final Bundle g = new Bundle();
    public int h;
    public RemoteViews i;

    public i53(h53$d h53_d) {
        int i;
        this.c = h53_d;
        Context context = h53_d.a;
        this.a = context;
        Notification$Builder notification$BuilderA = i53$e.a(context, h53_d.K);
        this.b = notification$BuilderA;
        Notification notification = h53_d.R;
        notification$BuilderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, h53_d.i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(h53_d.e).setContentText(h53_d.f).setContentInfo(h53_d.k).setContentIntent(h53_d.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(h53_d.h, (notification.flags & 128) != 0).setNumber(h53_d.l).setProgress(h53_d.t, h53_d.u, h53_d.v);
        IconCompat iconCompat = h53_d.j;
        i53$c.b(notification$BuilderA, iconCompat == null ? null : iconCompat.k(context));
        notification$BuilderA.setSubText(h53_d.q).setUsesChronometer(h53_d.o).setPriority(h53_d.m);
        ArrayList arrayList = h53_d.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            b((h53$a) obj);
        }
        Bundle bundle = h53_d.D;
        if (bundle != null) {
            this.g.putAll(bundle);
        }
        this.d = h53_d.H;
        this.e = h53_d.I;
        this.b.setShowWhen(h53_d.n);
        i53$a.i(this.b, h53_d.z);
        i53$a.g(this.b, h53_d.w);
        i53$a.j(this.b, h53_d.y);
        i53$a.h(this.b, h53_d.x);
        this.h = h53_d.O;
        i53$b.b(this.b, h53_d.C);
        i53$b.c(this.b, h53_d.E);
        i53$b.f(this.b, h53_d.F);
        i53$b.d(this.b, h53_d.G);
        i53$b.e(this.b, notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = h53_d.U;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                i53$b.a(this.b, (String) obj2);
            }
        }
        this.i = h53_d.J;
        if (h53_d.d.size() > 0) {
            Bundle bundle2 = h53_d.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i4 = 0; i4 < h53_d.d.size(); i4++) {
                bundle4.putBundle(Integer.toString(i4), j53.a((h53$a) h53_d.d.get(i4)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            h53_d.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj3 = h53_d.T;
        if (obj3 != null) {
            i53$c.c(this.b, obj3);
        }
        this.b.setExtras(h53_d.D);
        i53$d.e(this.b, h53_d.s);
        RemoteViews remoteViews = h53_d.H;
        if (remoteViews != null) {
            i53$d.c(this.b, remoteViews);
        }
        RemoteViews remoteViews2 = h53_d.I;
        if (remoteViews2 != null) {
            i53$d.b(this.b, remoteViews2);
        }
        RemoteViews remoteViews3 = h53_d.J;
        if (remoteViews3 != null) {
            i53$d.d(this.b, remoteViews3);
        }
        i53$e.b(this.b, h53_d.L);
        i53$e.e(this.b, h53_d.r);
        i53$e.f(this.b, h53_d.M);
        i53$e.g(this.b, h53_d.N);
        i53$e.d(this.b, h53_d.O);
        if (h53_d.B) {
            i53$e.c(this.b, h53_d.A);
        }
        if (!TextUtils.isEmpty(h53_d.K)) {
            this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it = h53_d.c.iterator();
        if (it.hasNext()) {
            ch5.a(it.next());
            throw null;
        }
        i53$g.a(this.b, h53_d.Q);
        i53$g.b(this.b, h53$c.a(null));
        if (Build$VERSION.SDK_INT >= 31 && (i = h53_d.P) != 0) {
            i53$h.b(this.b, i);
        }
        if (h53_d.S) {
            if (this.c.x) {
                this.h = 2;
            } else {
                this.h = 1;
            }
            this.b.setVibrate(null);
            this.b.setSound(null);
            int i5 = notification.defaults & (-4);
            notification.defaults = i5;
            this.b.setDefaults(i5);
            if (TextUtils.isEmpty(this.c.w)) {
                i53$a.g(this.b, "silent");
            }
            i53$e.d(this.b, this.h);
        }
    }

    @Override // defpackage.g53
    public Notification$Builder a() {
        return this.b;
    }

    public final void b(h53$a h53_a) {
        IconCompat iconCompatD = h53_a.d();
        Notification$Action$Builder notification$Action$BuilderA = i53$c.a(iconCompatD != null ? iconCompatD.j() : null, h53_a.h(), h53_a.a());
        if (h53_a.e() != null) {
            for (RemoteInput remoteInput : f54.b(h53_a.e())) {
                i53$a.c(notification$Action$BuilderA, remoteInput);
            }
        }
        Bundle bundle = h53_a.c() != null ? new Bundle(h53_a.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", h53_a.b());
        i53$d.a(notification$Action$BuilderA, h53_a.b());
        bundle.putInt("android.support.action.semanticAction", h53_a.f());
        i53$f.b(notification$Action$BuilderA, h53_a.f());
        i53$g.c(notification$Action$BuilderA, h53_a.j());
        if (Build$VERSION.SDK_INT >= 31) {
            i53$h.a(notification$Action$BuilderA, h53_a.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", h53_a.g());
        i53$a.b(notification$Action$BuilderA, bundle);
        i53$a.a(this.b, i53$a.d(notification$Action$BuilderA));
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsF;
        RemoteViews remoteViewsD;
        h53$e h53_e = this.c.p;
        if (h53_e != null) {
            h53_e.b(this);
        }
        RemoteViews remoteViewsE = h53_e != null ? h53_e.e(this) : null;
        Notification notificationD = d();
        if (remoteViewsE != null) {
            notificationD.contentView = remoteViewsE;
        } else {
            RemoteViews remoteViews = this.c.H;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (h53_e != null && (remoteViewsD = h53_e.d(this)) != null) {
            notificationD.bigContentView = remoteViewsD;
        }
        if (h53_e != null && (remoteViewsF = this.c.p.f(this)) != null) {
            notificationD.headsUpContentView = remoteViewsF;
        }
        if (h53_e != null && (bundleA = h53.a(notificationD)) != null) {
            h53_e.a(bundleA);
        }
        return notificationD;
    }

    public Notification d() {
        return this.b.build();
    }
}
