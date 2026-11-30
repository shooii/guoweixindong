package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class k {
    final boolean supportsFastOffset;

    public k(boolean z) {
        this.supportsFastOffset = z;
    }

    public static k bigIntegers() {
        return k$b.access$300();
    }

    public static k integers() {
        return k$c.access$000();
    }

    public static k longs() {
        return k$d.access$200();
    }

    public abstract long distance(Comparable comparable, Comparable comparable2);

    public Comparable maxValue() {
        throw new NoSuchElementException();
    }

    public Comparable minValue() {
        throw new NoSuchElementException();
    }

    public abstract Comparable next(Comparable comparable);

    public abstract Comparable offset(Comparable comparable, long j);

    public abstract Comparable previous(Comparable comparable);

    public k() {
        this(false);
    }

    public /* synthetic */ k(boolean z, k$a k_a) {
        this(z);
    }
}
