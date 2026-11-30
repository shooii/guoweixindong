package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mj4 implements wx2$a {
    public final List a;

    public mj4(List list) {
        this.a = list;
        fw3.d(!d(list));
    }

    public static boolean d(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j = ((mj4$a) list.get(0)).b;
        for (int i = 1; i < list.size(); i++) {
            if (((mj4$a) list.get(i)).a < j) {
                return true;
            }
            j = ((mj4$a) list.get(i)).b;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mj4.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((mj4) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.a;
    }
}
