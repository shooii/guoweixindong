package androidx.emoji2.text;

import defpackage.hw3;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c$c {
    public final c$g a;
    public boolean b;
    public boolean c;
    public int[] d;
    public Set e;
    public boolean f;
    public int g = -16711936;
    public int h = 0;
    public c$d i = new b();

    public c$c(c$g c_g) {
        hw3.h(c_g, "metadataLoader cannot be null.");
        this.a = c_g;
    }

    public final c$g a() {
        return this.a;
    }

    public c$c b(int i) {
        this.h = i;
        return this;
    }
}
