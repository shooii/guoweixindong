package com.google.common.collect;

import defpackage.b33;
import defpackage.c33;
import defpackage.fw3;
import defpackage.id2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c0$f extends d {
    public final b33 a;
    public final z$k b;

    public c0$f(b33 b33Var, z$k z_k) {
        this.a = (b33) fw3.n(b33Var);
        this.b = (z$k) fw3.n(z_k);
    }

    public static /* synthetic */ Collection a(c0$f c0_f, Object obj, Collection collection) {
        return c0_f.b(obj, collection);
    }

    public abstract Collection b(Object obj, Collection collection);

    @Override // defpackage.b33
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.b33
    public boolean containsKey(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // com.google.common.collect.d
    public Map createAsMap() {
        return z.v(this.a.asMap(), new c33(this));
    }

    @Override // com.google.common.collect.d
    public Collection createEntries() {
        return new d$a(this);
    }

    @Override // com.google.common.collect.d
    public Set createKeySet() {
        return this.a.keySet();
    }

    @Override // com.google.common.collect.d
    public d0 createKeys() {
        return this.a.keys();
    }

    @Override // com.google.common.collect.d
    public Collection createValues() {
        return i.e(this.a.entries(), z.b(this.b));
    }

    @Override // com.google.common.collect.d
    public Iterator entryIterator() {
        return id2.x(this.a.entries().iterator(), z.a(this.b));
    }

    @Override // defpackage.b33
    public abstract Collection get(Object obj);

    @Override // com.google.common.collect.d, defpackage.b33
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.d
    public boolean putAll(Object obj, Iterable iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public boolean remove(Object obj, Object obj2) {
        return get(obj).remove(obj2);
    }

    @Override // defpackage.b33
    public int size() {
        return this.a.size();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public boolean putAll(b33 b33Var) {
        throw new UnsupportedOperationException();
    }
}
