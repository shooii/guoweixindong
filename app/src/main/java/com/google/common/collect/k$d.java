package com.google.common.collect;

import defpackage.df0;
import defpackage.fw3;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k$d extends k implements Serializable {
    private static final k$d INSTANCE = new k$d();
    private static final long serialVersionUID = 0;

    public k$d() {
        super(true, null);
    }

    public static /* synthetic */ k$d access$200() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public long distance(Long l, Long l2) {
        long jLongValue = l2.longValue() - l.longValue();
        if (l2.longValue() > l.longValue() && jLongValue < 0) {
            return Long.MAX_VALUE;
        }
        if (l2.longValue() >= l.longValue() || jLongValue <= 0) {
            return jLongValue;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.k
    public Long maxValue() {
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.collect.k
    public Long minValue() {
        return Long.MIN_VALUE;
    }

    @CheckForNull
    public Long next(Long l) {
        long jLongValue = l.longValue();
        if (jLongValue == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue + 1);
    }

    public Long offset(Long l, long j) {
        df0.c(j, "distance");
        long jLongValue = l.longValue() + j;
        if (jLongValue < 0) {
            fw3.e(l.longValue() < 0, "overflow");
        }
        return Long.valueOf(jLongValue);
    }

    @CheckForNull
    public Long previous(Long l) {
        long jLongValue = l.longValue();
        if (jLongValue == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue - 1);
    }

    public String toString() {
        return "DiscreteDomain.longs()";
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ Comparable minValue() {
        return minValue();
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ Comparable maxValue() {
        return maxValue();
    }

    @Override // com.google.common.collect.k
    @CheckForNull
    public /* bridge */ /* synthetic */ Comparable previous(Comparable comparable) {
        return previous((Long) comparable);
    }

    @Override // com.google.common.collect.k
    @CheckForNull
    public /* bridge */ /* synthetic */ Comparable next(Comparable comparable) {
        return next((Long) comparable);
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ Comparable offset(Comparable comparable, long j) {
        return offset((Long) comparable, j);
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ long distance(Comparable comparable, Comparable comparable2) {
        return distance((Long) comparable, (Long) comparable2);
    }
}
