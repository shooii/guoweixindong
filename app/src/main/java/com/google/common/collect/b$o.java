package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$o extends b$k implements SortedSet {
    public final /* synthetic */ b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$o(b bVar, Object obj, SortedSet sortedSet, b$k b_k) {
        super(bVar, obj, sortedSet, b_k);
        this.f = bVar;
    }

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return i().comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        g();
        return i().first();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.b$k] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // java.util.SortedSet
    public SortedSet headSet(Object obj) {
        g();
        b bVar = this.f;
        Object objF = f();
        SortedSet sortedSetHeadSet = i().headSet(obj);
        b$k b_kC = c();
        ?? C = this;
        if (b_kC != null) {
            C = c();
        }
        return new b$o(bVar, objF, sortedSetHeadSet, C);
    }

    public SortedSet i() {
        return (SortedSet) d();
    }

    @Override // java.util.SortedSet
    public Object last() {
        g();
        return i().last();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.b$k] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // java.util.SortedSet
    public SortedSet subSet(Object obj, Object obj2) {
        g();
        b bVar = this.f;
        Object objF = f();
        SortedSet sortedSetSubSet = i().subSet(obj, obj2);
        b$k b_kC = c();
        ?? C = this;
        if (b_kC != null) {
            C = c();
        }
        return new b$o(bVar, objF, sortedSetSubSet, C);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.b$k] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // java.util.SortedSet
    public SortedSet tailSet(Object obj) {
        g();
        b bVar = this.f;
        Object objF = f();
        SortedSet sortedSetTailSet = i().tailSet(obj);
        b$k b_kC = c();
        ?? C = this;
        if (b_kC != null) {
            C = c();
        }
        return new b$o(bVar, objF, sortedSetTailSet, C);
    }
}
