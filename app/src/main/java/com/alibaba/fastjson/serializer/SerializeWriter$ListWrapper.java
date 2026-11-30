package com.alibaba.fastjson.serializer;

import defpackage.ez3;
import defpackage.ig2$a;
import defpackage.oi2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SerializeWriter$ListWrapper<T> extends ArrayList<T> {
    final /* synthetic */ SerializeWriter this$0;

    public SerializeWriter$ListWrapper(SerializeWriter serializeWriter) {
        this.this$0 = serializeWriter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t) {
        ig2$a ig2_aS = this.this$0.raw.S();
        if (t instanceof PropertyFilter) {
            ig2_aS.F((PropertyFilter) t);
        }
        if (t instanceof ValueFilter) {
            ig2_aS.H((ValueFilter) t);
        }
        if (t instanceof NameFilter) {
            ig2_aS.E((NameFilter) t);
        }
        if (t instanceof ez3) {
            ig2_aS.G((ez3) t);
        }
        if (t instanceof BeforeFilter) {
            ig2_aS.A((BeforeFilter) t);
        }
        if (t instanceof AfterFilter) {
            ig2_aS.z((AfterFilter) t);
        }
        if (t instanceof oi2) {
            ig2_aS.D((oi2) t);
        }
        return super.add(t);
    }
}
