package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ue4 implements Externalizable {
    public static final ue4$a Companion = new ue4$a(null);
    private static final long serialVersionUID = 0;
    private Map<?, ?> map;

    public ue4(Map<?, ?> map) {
        map.getClass();
        this.map = map;
    }

    private final Object readResolve() {
        return this.map;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        objectInput.getClass();
        byte b = objectInput.readByte();
        if (b != 0) {
            bg0.a("Unsupported flags value: ", b);
            return;
        }
        int i = objectInput.readInt();
        if (i < 0) {
            te4.a("Illegal size value: ", i);
            return;
        }
        Map mapC = kr2.c(i);
        for (int i2 = 0; i2 < i; i2++) {
            mapC.put(objectInput.readObject(), objectInput.readObject());
        }
        this.map = kr2.a(mapC);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.map.size());
        for (Map$Entry<?, ?> map$Entry : this.map.entrySet()) {
            objectOutput.writeObject(map$Entry.getKey());
            objectOutput.writeObject(map$Entry.getValue());
        }
    }

    public ue4() {
        this(lr2.g());
    }
}
