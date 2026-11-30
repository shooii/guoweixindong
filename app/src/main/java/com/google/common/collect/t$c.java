package com.google.common.collect;

import defpackage.a92;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class t$c extends a92 {
    private static final long serialVersionUID = 0;
    final /* synthetic */ t this$0;

    private t$c(t tVar) {
        this.this$0 = tVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (obj instanceof d0$a) {
            d0$a d0_a = (d0$a) obj;
            if (d0_a.getCount() > 0 && this.this$0.count(d0_a.getElement()) == d0_a.getCount()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.a92
    public d0$a get(int i) {
        return this.this$0.getEntry(i);
    }

    @Override // com.google.common.collect.v, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.this$0.hashCode();
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return this.this$0.isPartialView();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.this$0.elementSet().size();
    }

    @Override // defpackage.a92, com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return new t$d(this.this$0);
    }

    public /* synthetic */ t$c(t tVar, t$a t_a) {
        this(tVar);
    }

    @Override // defpackage.a92
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }
}
