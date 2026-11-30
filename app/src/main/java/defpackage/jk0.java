package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jk0 {
    public final Map a = new HashMap();
    public final List b = new ArrayList();

    public static jk0 g(jk0 jk0Var, long j) {
        return jk0Var.e("exo_len", j);
    }

    public static jk0 h(jk0 jk0Var, Uri uri) {
        return uri == null ? jk0Var.d("exo_redir") : jk0Var.f("exo_redir", uri.toString());
    }

    public final jk0 a(String str, Object obj) {
        this.a.put((String) fw3.n(str), fw3.n(obj));
        this.b.remove(str);
        return this;
    }

    public Map b() {
        HashMap map = new HashMap(this.a);
        for (Map$Entry map$Entry : map.entrySet()) {
            Object value = map$Entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                map$Entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public List c() {
        return Collections.unmodifiableList(new ArrayList(this.b));
    }

    public jk0 d(String str) {
        this.b.add(str);
        this.a.remove(str);
        return this;
    }

    public jk0 e(String str, long j) {
        return a(str, Long.valueOf(j));
    }

    public jk0 f(String str, String str2) {
        return a(str, str2);
    }
}
