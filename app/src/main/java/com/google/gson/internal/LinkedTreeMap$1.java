package com.google.gson.internal;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LinkedTreeMap$1 implements Comparator<Comparable> {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Comparable comparable, Comparable comparable2) {
        return compare2(comparable, comparable2);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }
}
