package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$j extends if2 {
    public final String[] a;
    public final long[] b;
    public final Set c = new HashSet();

    public if2$j(String[] strArr) {
        this.a = strArr;
        this.b = new long[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            this.b[i] = wq1.a(strArr[i]);
            this.c.add(strArr[i]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
    
        if ((r0 instanceof defpackage.if2$i) == false) goto L12;
     */
    @Override // defpackage.if2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        if (oe2_a2 != null) {
            if (!oe2_a2.h) {
                if2 if2Var = oe2_a2.c;
                if (!(if2Var instanceof re2)) {
                }
            }
            c(oe2_a);
            return;
        }
        Object objW1 = xf2Var.w1();
        int i = 0;
        if (objW1 instanceof Map) {
            Map map = (Map) objW1;
            vd2 vd2Var = new vd2(this.a.length);
            String[] strArr = this.a;
            int length = strArr.length;
            while (i < length) {
                vd2Var.add(map.get(strArr[i]));
                i++;
            }
            oe2_a.g = vd2Var;
            return;
        }
        if (!(objW1 instanceof Collection)) {
            be3 be3VarH = oe2_a.a.g().a.h(objW1.getClass());
            vd2 vd2Var2 = new vd2(this.a.length);
            while (i < this.a.length) {
                gm1 fieldWriter = be3VarH.getFieldWriter(this.b[i]);
                vd2Var2.add(fieldWriter != null ? fieldWriter.a(objW1) : null);
                i++;
            }
            oe2_a.g = vd2Var2;
            return;
        }
        if (oe2_a.d != null) {
            oe2_a.g = objW1;
            return;
        }
        Collection collection = (Collection) objW1;
        vd2 vd2Var3 = new vd2(collection.size());
        for (Object obj : collection) {
            if (obj instanceof Map) {
                Map map2 = (Map) obj;
                vd2 vd2Var4 = new vd2(this.a.length);
                for (String str : this.a) {
                    vd2Var4.add(map2.get(str));
                }
                vd2Var3.add(vd2Var4);
            }
        }
        oe2_a.g = vd2Var3;
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        Object obj = oe2_a2 == null ? oe2_a.f : oe2_a2.g;
        int i = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            vd2 vd2Var = new vd2(this.a.length);
            String[] strArr = this.a;
            int length = strArr.length;
            while (i < length) {
                vd2Var.add(map.get(strArr[i]));
                i++;
            }
            oe2_a.g = vd2Var;
            return;
        }
        if (obj instanceof Collection) {
            oe2_a.g = obj;
            return;
        }
        be3 be3VarH = oe2_a.a.g().a.h(obj.getClass());
        vd2 vd2Var2 = new vd2(this.a.length);
        while (i < this.a.length) {
            gm1 fieldWriter = be3VarH.getFieldWriter(this.b[i]);
            vd2Var2.add(fieldWriter != null ? fieldWriter.a(obj) : null);
            i++;
        }
        oe2_a.g = vd2Var2;
    }
}
