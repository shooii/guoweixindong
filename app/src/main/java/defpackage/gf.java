package defpackage;

import android.media.AudioAttributes;
import android.media.AudioAttributes$Builder;
import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gf {
    public static final gf i = new gf$d().a();
    public static final String j = f85.A0(0);
    public static final String k = f85.A0(1);
    public static final String l = f85.A0(2);
    public static final String m = f85.A0(3);
    public static final String n = f85.A0(4);
    public static final String o = f85.A0(5);
    public static final String p = f85.A0(6);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public AudioAttributes h;

    public gf(int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = z;
        this.g = z2;
    }

    public AudioAttributes a() {
        AudioAttributes audioAttributes = this.h;
        if (audioAttributes != null) {
            return audioAttributes;
        }
        AudioAttributes$Builder usage = new AudioAttributes$Builder().setContentType(this.a).setFlags(this.b).setUsage(this.c);
        gf$b.b(usage, this.d);
        gf$b.a(usage, this.g);
        if (Build$VERSION.SDK_INT >= 32) {
            gf$c.b(usage, this.e);
            gf$c.a(usage, this.f);
        }
        AudioAttributes audioAttributesBuild = usage.build();
        this.h = audioAttributesBuild;
        return audioAttributesBuild;
    }

    public int b() {
        if ((this.b & 1) == 1) {
            return 1;
        }
        switch (this.c) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gf.class == obj.getClass()) {
            gf gfVar = (gf) obj;
            if (this.a == gfVar.a && this.b == gfVar.b && this.c == gfVar.c && this.d == gfVar.d && this.e == gfVar.e && this.f == gfVar.f && this.g == gfVar.g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0);
    }

    public /* synthetic */ gf(int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, gf$a gf_a) {
        this(i2, i3, i4, i5, i6, z, z2);
    }
}
