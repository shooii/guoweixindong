package com.google.common.collect;

import java.util.Map$Entry;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final enum z$i$b extends z$i {
    public z$i$b(String str, int i) {
        super(str, i, null);
    }

    @Override // com.google.common.collect.z$i, defpackage.uv1
    @CheckForNull
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return apply((Map$Entry<?, ?>) obj);
    }

    @CheckForNull
    public Object apply(Map$Entry<?, ?> map$Entry) {
        return map$Entry.getValue();
    }
}
