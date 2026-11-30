package cn.jiguang.commons.J;

import java.util.Comparator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$d implements Comparator {
    final /* synthetic */ d a;

    private d$d(d dVar) {
        this.a = dVar;
    }

    public int a(Long l, Long l2) {
        if (l.longValue() == l2.longValue()) {
            return 0;
        }
        return l.longValue() > l2.longValue() ? 1 : -1;
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(Object obj, Object obj2) {
        return a((Long) obj, (Long) obj2);
    }

    public /* synthetic */ d$d(d dVar, d$a d_a) {
        this(dVar);
    }
}
