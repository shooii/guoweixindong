package com.google.common.collect;

import defpackage.fw3;
import defpackage.mr4;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c0$a extends a {
    private static final long serialVersionUID = 0;
    transient mr4 factory;

    public c0$a(Map<Object, Collection<Object>> map, mr4 mr4Var) {
        super(map);
        this.factory = (mr4) fw3.n(mr4Var);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        this.factory = (mr4) object;
        Object object2 = objectInputStream.readObject();
        Objects.requireNonNull(object2);
        setMap((Map) object2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.factory);
        objectOutputStream.writeObject(backingMap());
    }

    @Override // com.google.common.collect.b, com.google.common.collect.d
    public Map<Object, Collection<Object>> createAsMap() {
        return createMaybeNavigableAsMap();
    }

    @Override // com.google.common.collect.a, com.google.common.collect.b
    public List<Object> createCollection() {
        return (List) this.factory.get();
    }

    @Override // com.google.common.collect.b, com.google.common.collect.d
    public Set<Object> createKeySet() {
        return createMaybeNavigableKeySet();
    }

    @Override // com.google.common.collect.a, com.google.common.collect.b
    public /* bridge */ /* synthetic */ Collection createCollection() {
        return createCollection();
    }
}
