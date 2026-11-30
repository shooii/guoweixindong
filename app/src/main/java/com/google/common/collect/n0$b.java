package com.google.common.collect;

import defpackage.nj5;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class n0$b {
    public final Field a;

    public n0$b(Field field) {
        this.a = field;
        field.setAccessible(true);
    }

    public void a(Object obj, int i) {
        try {
            this.a.set(obj, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            nj5.a(e);
        }
    }

    public void b(Object obj, Object obj2) {
        try {
            this.a.set(obj, obj2);
        } catch (IllegalAccessException e) {
            nj5.a(e);
        }
    }

    public /* synthetic */ n0$b(Field field, n0$a n0_a) {
        this(field);
    }
}
