package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b74 {
    public final List a = new ArrayList();
    public final Map b = new HashMap();

    public synchronized void a(String str, a74 a74Var, Class cls, Class cls2) {
        c(str).add(new b74$a(cls, cls2, a74Var));
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            List<b74$a> list = (List) this.b.get((String) it.next());
            if (list != null) {
                for (b74$a b74_a : list) {
                    if (b74_a.a(cls, cls2)) {
                        arrayList.add(b74_a.c);
                    }
                }
            }
        }
        return arrayList;
    }

    public final synchronized List c(String str) {
        List arrayList;
        try {
            if (!this.a.contains(str)) {
                this.a.add(str);
            }
            arrayList = (List) this.b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized List d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            List<b74$a> list = (List) this.b.get((String) it.next());
            if (list != null) {
                for (b74$a b74_a : list) {
                    if (b74_a.a(cls, cls2) && !arrayList.contains(b74_a.b)) {
                        arrayList.add(b74_a.b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List list) {
        try {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.a.add((String) it.next());
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                String str = (String) obj;
                if (!list.contains(str)) {
                    this.a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
