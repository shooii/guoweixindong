package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class r25 {
    public final List a = new ArrayList();

    public synchronized i74 a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return c65.b();
        }
        for (r25$a r25_a : this.a) {
            if (r25_a.a(cls, cls2)) {
                return r25_a.c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (r25$a r25_a : this.a) {
            if (r25_a.a(cls, cls2) && !arrayList.contains(r25_a.b)) {
                arrayList.add(r25_a.b);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, i74 i74Var) {
        this.a.add(new r25$a(cls, cls2, i74Var));
    }
}
