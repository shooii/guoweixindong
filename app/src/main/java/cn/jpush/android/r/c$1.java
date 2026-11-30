package cn.jpush.android.r;

import java.util.Comparator;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$1 implements Comparator<Map$Entry<String, cn.jpush.android.t.b>> {
    public int a(Map$Entry<String, cn.jpush.android.t.b> map$Entry, Map$Entry<String, cn.jpush.android.t.b> map$Entry2) {
        if (map$Entry2.getValue().c > map$Entry.getValue().c) {
            return 1;
        }
        return map$Entry2.getValue().c < map$Entry.getValue().c ? -1 : 0;
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(Map$Entry<String, cn.jpush.android.t.b> map$Entry, Map$Entry<String, cn.jpush.android.t.b> map$Entry2) {
        return a(map$Entry, map$Entry2);
    }
}
