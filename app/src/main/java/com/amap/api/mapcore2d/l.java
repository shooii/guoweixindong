package com.amap.api.mapcore2d;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class l {
    private static l a = new l();
    private ArrayList<l$a> b = new ArrayList<>();

    public void a(l$a l_a) {
        if (l_a != null) {
            this.b.add(l_a);
        }
    }

    public void b() {
        ArrayList<l$a> arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            l$a l_a = arrayList.get(i);
            i++;
            l$a l_a2 = l_a;
            if (l_a2 != null) {
                l_a2.v();
            }
        }
    }

    public static l a() {
        return a;
    }

    public void b(l$a l_a) {
        if (l_a != null) {
            this.b.remove(l_a);
        }
    }
}
