package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk0$g implements fk0$f {
    public final ClipData a;
    public final int b;
    public final int c;
    public final Uri d;
    public final Bundle e;

    public fk0$g(fk0$d fk0_d) {
        this.a = (ClipData) hw3.g(fk0_d.a);
        this.b = hw3.c(fk0_d.b, 0, 5, "source");
        this.c = hw3.f(fk0_d.c, 1);
        this.d = fk0_d.d;
        this.e = fk0_d.e;
    }

    @Override // defpackage.fk0$f
    public ContentInfo a() {
        return null;
    }

    @Override // defpackage.fk0$f
    public int b() {
        return this.b;
    }

    @Override // defpackage.fk0$f
    public ClipData c() {
        return this.a;
    }

    @Override // defpackage.fk0$f
    public int getFlags() {
        return this.c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
        sb.append(this.a.getDescription());
        sb.append(", source=");
        sb.append(fk0.e(this.b));
        sb.append(", flags=");
        sb.append(fk0.a(this.c));
        if (this.d == null) {
            str = "";
        } else {
            str = ", hasLinkUri(" + this.d.toString().length() + ")";
        }
        sb.append(str);
        sb.append(this.e != null ? ", hasExtras" : "");
        sb.append("}");
        return sb.toString();
    }
}
