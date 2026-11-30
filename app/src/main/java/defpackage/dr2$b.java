package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class dr2$b extends hs1 implements Serializable {
    private static final long serialVersionUID = 3;
    final int concurrencyLevel;
    transient ConcurrentMap<Object, Object> delegate;
    final y81 keyEquivalence;
    final dr2$o keyStrength;
    final y81 valueEquivalence;
    final dr2$o valueStrength;

    public dr2$b(dr2$o dr2_o, dr2$o dr2_o2, y81 y81Var, y81 y81Var2, int i, ConcurrentMap<Object, Object> concurrentMap) {
        this.keyStrength = dr2_o;
        this.valueStrength = dr2_o2;
        this.keyEquivalence = y81Var;
        this.valueEquivalence = y81Var2;
        this.concurrencyLevel = i;
        this.delegate = concurrentMap;
    }

    @Override // defpackage.ls1
    public /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    public void readEntries(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        while (true) {
            Object object = objectInputStream.readObject();
            if (object == null) {
                return;
            }
            this.delegate.put(object, objectInputStream.readObject());
        }
    }

    public cr2 readMapMaker(ObjectInputStream objectInputStream) throws IOException {
        return new cr2().g(objectInputStream.readInt()).j(this.keyStrength).k(this.valueStrength).h(this.keyEquivalence).a(this.concurrencyLevel);
    }

    public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.delegate.size());
        for (Map$Entry<Object, Object> map$Entry : this.delegate.entrySet()) {
            objectOutputStream.writeObject(map$Entry.getKey());
            objectOutputStream.writeObject(map$Entry.getValue());
        }
        objectOutputStream.writeObject(null);
    }

    @Override // defpackage.ks1, defpackage.ls1
    public /* bridge */ /* synthetic */ Map delegate() {
        return delegate();
    }

    @Override // defpackage.hs1, defpackage.ks1, defpackage.ls1
    public ConcurrentMap<Object, Object> delegate() {
        return this.delegate;
    }
}
