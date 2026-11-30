package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class oi1$b {
    public final String a;
    public Map b = null;

    public oi1$b(String str) {
        this.a = str;
    }

    public oi1 a() {
        return new oi1(this.a, this.b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.b)), null);
    }

    public oi1$b b(Annotation annotation) {
        Map map = this.b;
        if (map == null) {
            map = new HashMap();
            this.b = map;
        }
        map.put(annotation.annotationType(), annotation);
        return this;
    }
}
