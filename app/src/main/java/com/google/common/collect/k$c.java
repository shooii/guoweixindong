package com.google.common.collect;

import defpackage.df0;
import defpackage.qc2;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k$c extends k implements Serializable {
    private static final k$c INSTANCE = new k$c();
    private static final long serialVersionUID = 0;

    public k$c() {
        super(true, null);
    }

    public static /* synthetic */ k$c access$000() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public long distance(Integer num, Integer num2) {
        return ((long) num2.intValue()) - ((long) num.intValue());
    }

    @Override // com.google.common.collect.k
    public Integer maxValue() {
        return Integer.MAX_VALUE;
    }

    @Override // com.google.common.collect.k
    public Integer minValue() {
        return Integer.MIN_VALUE;
    }

    @CheckForNull
    public Integer next(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(iIntValue + 1);
    }

    public Integer offset(Integer num, long j) {
        df0.c(j, "distance");
        return Integer.valueOf(qc2.e(num.longValue() + j));
    }

    @CheckForNull
    public Integer previous(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(iIntValue - 1);
    }

    public String toString() {
        return "DiscreteDomain.integers()";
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
    public /* bridge */ /* synthetic */ long distance(Comparable comparable, Comparable comparable2) {
        return distance((Integer) comparable, (Integer) comparable2);
    }

    @Override // com.google.common.collect.k
    @CheckForNull
    public /* bridge */ /* synthetic */ Comparable previous(Comparable comparable) {
        return previous((Integer) comparable);
    }

    @Override // com.google.common.collect.k
    @CheckForNull
    public /* bridge */ /* synthetic */ Comparable next(Comparable comparable) {
        return next((Integer) comparable);
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ Comparable offset(Comparable comparable, long j) {
        return offset((Integer) comparable, j);
    }
}
