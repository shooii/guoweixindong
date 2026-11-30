package com.google.common.collect;

import defpackage.b33;
import defpackage.nj5;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class n0 {
    public static n0$b a(Class cls, String str) {
        try {
            return new n0$b(cls.getDeclaredField(str), null);
        } catch (NoSuchFieldException e) {
            nj5.a(e);
            return null;
        }
    }

    public static void b(d0 d0Var, ObjectInputStream objectInputStream, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            d0Var.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    public static int c(ObjectInputStream objectInputStream) {
        return objectInputStream.readInt();
    }

    public static void d(b33 b33Var, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(b33Var.asMap().size());
        for (Map$Entry map$Entry : b33Var.asMap().entrySet()) {
            objectOutputStream.writeObject(map$Entry.getKey());
            objectOutputStream.writeInt(((Collection) map$Entry.getValue()).size());
            Iterator it = ((Collection) map$Entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    public static void e(d0 d0Var, ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(d0Var.entrySet().size());
        for (d0$a d0_a : d0Var.entrySet()) {
            objectOutputStream.writeObject(d0_a.getElement());
            objectOutputStream.writeInt(d0_a.getCount());
        }
    }
}
