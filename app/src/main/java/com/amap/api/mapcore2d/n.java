package com.amap.api.mapcore2d;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class n {
    private static n a = new n();
    private ArrayList<n$a> b = new ArrayList<>();

    public synchronized void a(n$a n_a) {
        if (n_a != null) {
            this.b.add(n_a);
        }
    }

    public synchronized void b() {
        ArrayList<n$a> arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            n$a n_a = arrayList.get(i);
            i++;
            n$a n_a2 = n_a;
            if (n_a2 != null) {
                n_a2.t();
            }
        }
    }

    public static n a() {
        return a;
    }

    public synchronized void b(n$a n_a) {
        if (n_a != null) {
            this.b.remove(n_a);
        }
    }
}
