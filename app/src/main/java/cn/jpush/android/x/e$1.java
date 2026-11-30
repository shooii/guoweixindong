package cn.jpush.android.x;

import java.util.Comparator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$1 implements Comparator<e$a> {
    final /* synthetic */ e a;

    public e$1(e eVar) {
        this.a = eVar;
    }

    public int a(e$a e_a, e$a e_a2) {
        if (e$a.a(e_a) < e$a.a(e_a2)) {
            return -1;
        }
        return e$a.a(e_a) == e$a.a(e_a2) ? 0 : 1;
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(e$a e_a, e$a e_a2) {
        return a(e_a, e_a2);
    }
}
