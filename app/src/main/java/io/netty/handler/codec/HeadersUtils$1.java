package io.netty.handler.codec;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HeadersUtils$1 extends AbstractList<String> {
    final /* synthetic */ List val$allNames;

    public HeadersUtils$1(List list) {
        this.val$allNames = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i) {
        Object obj = this.val$allNames.get(i);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.val$allNames.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }
}
