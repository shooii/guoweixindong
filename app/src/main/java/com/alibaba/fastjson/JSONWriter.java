package com.alibaba.fastjson;

import com.alibaba.fastjson.serializer.SerializerFeature;
import defpackage.ig2;
import defpackage.ig2$a;
import defpackage.ig2$b;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JSONWriter {
    private final Writer out;
    final ig2 raw = ig2.u0();

    public JSONWriter(Writer writer) {
        this.out = writer;
    }

    public void close() {
        this.raw.close();
        try {
            this.out.close();
        } catch (IOException unused) {
        }
    }

    public void config(SerializerFeature serializerFeature, boolean z) {
        ig2$a ig2_aS = this.raw.S();
        switch (JSONWriter$1.$SwitchMap$com$alibaba$fastjson$serializer$SerializerFeature[serializerFeature.ordinal()]) {
            case 1:
                if (z) {
                    ig2_aS.C("iso8601");
                }
                break;
            case 2:
                ig2_aS.a(ig2$b.WriteNulls, z);
                break;
            case 3:
                ig2_aS.a(ig2$b.WriteNullListAsEmpty, z);
                break;
            case 4:
                ig2_aS.a(ig2$b.WriteNullStringAsEmpty, z);
                break;
            case 5:
                ig2_aS.a(ig2$b.WriteNullNumberAsZero, z);
                break;
            case 6:
                ig2_aS.a(ig2$b.WriteNullBooleanAsFalse, z);
                break;
            case 7:
                ig2_aS.a(ig2$b.BrowserCompatible, z);
                break;
            case 8:
                ig2_aS.a(ig2$b.WriteClassName, z);
                break;
            case 9:
                ig2_aS.a(ig2$b.WriteNonStringValueAsString, z);
                break;
            case 10:
                ig2_aS.a(ig2$b.WriteEnumUsingToString, z);
                break;
            case 11:
                ig2_aS.a(ig2$b.NotWriteRootClassName, z);
                break;
            case 12:
                ig2_aS.a(ig2$b.IgnoreErrorGetter, z);
                break;
            case 13:
                if (z) {
                    ig2_aS.C(JSON.DEFFAULT_DATE_FORMAT);
                }
                break;
            case 14:
                if (z) {
                    ig2_aS.b(ig2$b.BeanToArray);
                }
                break;
        }
    }

    public void flush() throws IOException {
        this.raw.k(this.out);
        this.out.flush();
    }

    public void writeObject(Object obj) {
        this.raw.J0(obj);
    }
}
