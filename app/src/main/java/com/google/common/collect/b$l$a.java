package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$l$a extends b$k$a implements ListIterator {
    public final /* synthetic */ b$l d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$l$a(b$l b_l, int i) {
        super(b_l, b_l.i().listIterator(i));
        this.d = b_l;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        boolean zIsEmpty = this.d.isEmpty();
        c().add(obj);
        b.access$208(this.d.f);
        if (zIsEmpty) {
            this.d.a();
        }
    }

    public final ListIterator c() {
        return (ListIterator) a();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return c().hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return c().nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return c().previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return c().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        c().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$l$a(b$l b_l) {
        super(b_l);
        this.d = b_l;
    }
}
