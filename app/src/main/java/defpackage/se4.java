package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class se4 implements Externalizable {
    public static final se4$a Companion = new se4$a(null);
    private static final long serialVersionUID = 0;
    public static final int tagList = 0;
    public static final int tagSet = 1;
    private Collection<?> collection;
    private final int tag;

    public se4(Collection<?> collection, int i) {
        collection.getClass();
        this.collection = collection;
        this.tag = i;
    }

    private final Object readResolve() {
        return this.collection;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        List listA;
        objectInput.getClass();
        byte b = objectInput.readByte();
        int i = b & 1;
        if ((b & (-2)) != 0) {
            te4.a("Unsupported flags value: ", b);
            return;
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            te4.a("Illegal size value: ", i2);
            return;
        }
        int i3 = 0;
        if (i == 0) {
            List listD = gf0.d(i2);
            while (i3 < i2) {
                listD.add(objectInput.readObject());
                i3++;
            }
            listA = gf0.a(listD);
        } else {
            if (i != 1) {
                te4.a("Unsupported collection type tag: ", i);
                return;
            }
            Set setB = tf4.b(i2);
            while (i3 < i2) {
                setB.add(objectInput.readObject());
                i3++;
            }
            listA = tf4.a(setB);
        }
        this.collection = listA;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(this.tag);
        objectOutput.writeInt(this.collection.size());
        Iterator<?> it = this.collection.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    public se4() {
        this(hf0.k(), 0);
    }
}
