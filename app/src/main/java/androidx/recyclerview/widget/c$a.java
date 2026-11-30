package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a implements Runnable {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ c b;

    public c$a(c cVar, ArrayList arrayList) {
        this.b = cVar;
        this.a = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            c$j c_j = (c$j) obj;
            this.b.S(c_j.a, c_j.b, c_j.c, c_j.d, c_j.e);
        }
        this.a.clear();
        this.b.m.remove(this.a);
    }
}
