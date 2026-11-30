package androidx.room;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$d {
    public final int[] a;
    public final String[] b;
    public final c$c c;
    public final Set d;

    public c$d(c$c c_c, int[] iArr, String[] strArr) {
        this.c = c_c;
        this.a = iArr;
        this.b = strArr;
        if (iArr.length != 1) {
            this.d = null;
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(strArr[0]);
        this.d = Collections.unmodifiableSet(hashSet);
    }

    public void a(Set set) {
        int length = this.a.length;
        Set hashSet = null;
        for (int i = 0; i < length; i++) {
            if (set.contains(Integer.valueOf(this.a[i]))) {
                if (length == 1) {
                    hashSet = this.d;
                } else {
                    if (hashSet == null) {
                        hashSet = new HashSet(length);
                    }
                    hashSet.add(this.b[i]);
                }
            }
        }
        if (hashSet != null) {
            this.c.b(hashSet);
        }
    }

    public void b(String[] strArr) {
        Set set = null;
        if (this.b.length == 1) {
            for (String str : strArr) {
                if (str.equalsIgnoreCase(this.b[0])) {
                    set = this.d;
                    break;
                }
            }
        } else {
            HashSet hashSet = new HashSet();
            for (String str2 : strArr) {
                for (String str3 : this.b) {
                    if (str3.equalsIgnoreCase(str2)) {
                        hashSet.add(str3);
                        break;
                    }
                }
            }
            if (hashSet.size() > 0) {
                set = hashSet;
            }
        }
        if (set != null) {
            this.c.b(set);
        }
    }
}
