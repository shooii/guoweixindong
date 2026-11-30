package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Map$Entry;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class s$f extends t {
    final /* synthetic */ s this$0;

    public s$f(s sVar) {
        this.this$0 = sVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use KeysSerializedForm");
    }

    @Override // com.google.common.collect.t, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.this$0.containsKey(obj);
    }

    @Override // com.google.common.collect.t, com.google.common.collect.d0
    public int count(@CheckForNull Object obj) {
        Collection collection = (Collection) this.this$0.map.get(obj);
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // com.google.common.collect.t, com.google.common.collect.d0
    public v elementSet() {
        return this.this$0.keySet();
    }

    @Override // com.google.common.collect.t
    public d0$a getEntry(int i) {
        Map$Entry map$Entry = (Map$Entry) this.this$0.map.entrySet().asList().get(i);
        return e0.f(map$Entry.getKey(), ((Collection) map$Entry.getValue()).size());
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.d0
    public int size() {
        return this.this$0.size();
    }

    @Override // com.google.common.collect.t, com.google.common.collect.o
    public Object writeReplace() {
        return new s$g(this.this$0);
    }

    @Override // com.google.common.collect.t, com.google.common.collect.d0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }
}
