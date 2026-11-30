package com.google.common.collect;

import defpackage.df0;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e0$d extends e0$a implements Serializable {
    private static final long serialVersionUID = 0;
    private final int count;
    private final Object element;

    public e0$d(Object obj, int i) {
        this.element = obj;
        this.count = i;
        df0.b(i, "count");
    }

    @Override // com.google.common.collect.d0$a
    public final int getCount() {
        return this.count;
    }

    @Override // com.google.common.collect.d0$a
    public final Object getElement() {
        return this.element;
    }

    @CheckForNull
    public e0$d nextInBucket() {
        return null;
    }
}
