package androidx.media3.exoplayer;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h$c {
    public final int a;
    public final Map b;
    public b c;
    public final /* synthetic */ h d;

    public h$c(h hVar, int i) {
        this.d = hVar;
        this.a = i;
        this.b = new HashMap();
        this.c = b.b;
    }

    public static /* synthetic */ void a(h$c h_c, b bVar) {
        h_c.c(bVar);
    }

    public final b b(b bVar, List list) {
        b$b b_bC = bVar.c();
        HashSet hashSet = new HashSet(list);
        for (String str : bVar.e()) {
            if (!hashSet.contains(str)) {
                b_bC.b(str);
            }
        }
        return b_bC.a();
    }

    public final void c(b bVar) {
        for (Map$Entry map$Entry : new HashMap(this.b).entrySet()) {
            ch5.a(map$Entry.getKey());
            List list = (List) map$Entry.getValue();
            if (!b(bVar, list).equals(b(this.c, list))) {
                throw null;
            }
        }
        this.c = bVar;
    }

    public /* synthetic */ h$c(h hVar, int i, h$a h_a) {
        this(hVar, i);
    }
}
