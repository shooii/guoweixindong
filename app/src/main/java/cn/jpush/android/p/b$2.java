package cn.jpush.android.p;

import cn.jpush.android.d.d;
import java.util.Comparator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 implements Comparator<d> {
    final /* synthetic */ b a;

    public b$2(b bVar) {
        this.a = bVar;
    }

    public int a(d dVar, d dVar2) {
        int i = dVar.bu - dVar2.bu;
        if (i != 0) {
            return i > 0 ? -1 : 1;
        }
        return dVar.bO - dVar2.bO > 0 ? -1 : 1;
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(d dVar, d dVar2) {
        return a(dVar, dVar2);
    }
}
