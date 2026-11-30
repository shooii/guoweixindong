package com.google.common.collect;

import defpackage.df0;
import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k$b extends k implements Serializable {
    private static final long serialVersionUID = 0;
    private static final k$b INSTANCE = new k$b();
    private static final BigInteger MIN_LONG = BigInteger.valueOf(Long.MIN_VALUE);
    private static final BigInteger MAX_LONG = BigInteger.valueOf(Long.MAX_VALUE);

    public k$b() {
        super(true, null);
    }

    public static /* synthetic */ k$b access$300() {
        return INSTANCE;
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public long distance(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger2.subtract(bigInteger).max(MIN_LONG).min(MAX_LONG).longValue();
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ Comparable next(Comparable comparable) {
        return next((BigInteger) comparable);
    }

    public BigInteger offset(BigInteger bigInteger, long j) {
        df0.c(j, "distance");
        return bigInteger.add(BigInteger.valueOf(j));
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ Comparable previous(Comparable comparable) {
        return previous((BigInteger) comparable);
    }

    public String toString() {
        return "DiscreteDomain.bigIntegers()";
    }

    public BigInteger next(BigInteger bigInteger) {
        return bigInteger.add(BigInteger.ONE);
    }

    public BigInteger previous(BigInteger bigInteger) {
        return bigInteger.subtract(BigInteger.ONE);
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ Comparable offset(Comparable comparable, long j) {
        return offset((BigInteger) comparable, j);
    }

    @Override // com.google.common.collect.k
    public /* bridge */ /* synthetic */ long distance(Comparable comparable, Comparable comparable2) {
        return distance((BigInteger) comparable, (BigInteger) comparable2);
    }
}
