package com.amap.api.mapcore2d;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bm {
    private static bm a = new bm();
    private ArrayList<bm$a> b = new ArrayList<>();

    public synchronized void a(bm$a bm_a) {
        if (bm_a != null) {
            this.b.remove(bm_a);
        }
    }

    public synchronized void b() {
        ArrayList<bm$a> arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            bm$a bm_a = arrayList.get(i);
            i++;
            bm$a bm_a2 = bm_a;
            if (bm_a2 != null) {
                bm_a2.u();
            }
        }
    }

    public static bm a() {
        return a;
    }
}
