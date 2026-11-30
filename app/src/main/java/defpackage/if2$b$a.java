package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class if2$b$a {
    public final oe2$a a;
    public final Object b;
    public final /* synthetic */ if2$b c;

    public if2$b$a(if2$b if2_b, oe2$a oe2_a, Object obj) {
        this.c = if2_b;
        this.a = oe2_a;
        this.b = obj;
    }

    public void a(Object obj) {
        ri1 fieldReader;
        if (obj instanceof Map) {
            for (Map$Entry map$Entry : ((Map) obj).entrySet()) {
                if (this.c.a.equals(map$Entry.getKey())) {
                    map$Entry.setValue(this.b);
                    this.a.h = true;
                } else {
                    Object value = map$Entry.getValue();
                    if (value != null) {
                        a(value);
                    }
                }
            }
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return;
        }
        Class<?> cls = obj.getClass();
        w63 w63VarP = ce2.i().p(cls);
        if ((w63VarP instanceof m83) && (fieldReader = w63VarP.getFieldReader(this.c.b)) != null) {
            fieldReader.c(obj, this.b);
            this.a.h = true;
        } else {
            Iterator it2 = ce2.j().h(cls).getFieldWriters().iterator();
            while (it2.hasNext()) {
                a(((gm1) it2.next()).a(obj));
            }
        }
    }
}
