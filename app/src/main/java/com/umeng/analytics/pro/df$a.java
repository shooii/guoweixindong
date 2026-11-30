package com.umeng.analytics.pro;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class df$a implements Comparator {
    private df$a() {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        if (obj instanceof List) {
            return df.a((List) obj, (List) obj2);
        }
        if (obj instanceof Set) {
            return df.a((Set) obj, (Set) obj2);
        }
        if (obj instanceof Map) {
            return df.a((Map) obj, (Map) obj2);
        }
        return obj instanceof byte[] ? df.a((byte[]) obj, (byte[]) obj2) : df.a((Comparable) obj, (Comparable) obj2);
    }

    public /* synthetic */ df$a(df$1 df_1) {
        this();
    }
}
