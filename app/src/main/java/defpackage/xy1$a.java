package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xy1$a {
    public final Object a;
    public List b;
    public xy1$a c;
    public xy1$a d;

    public xy1$a(Object obj) {
        this.d = this;
        this.c = this;
        this.a = obj;
    }

    public void a(Object obj) {
        List arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        arrayList.add(obj);
    }

    public Object b() {
        int iC = c();
        if (iC > 0) {
            return this.b.remove(iC - 1);
        }
        return null;
    }

    public int c() {
        List list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public xy1$a() {
        this(null);
    }
}
