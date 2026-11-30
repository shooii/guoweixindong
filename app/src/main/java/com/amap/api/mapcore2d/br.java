package com.amap.api.mapcore2d;

import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class br extends bo<bs> {
    @Override // com.amap.api.mapcore2d.bo
    public synchronized ArrayList<bs> b(int i, boolean z) {
        LinkedList<T> linkedList = this.a;
        if (linkedList == 0) {
            return null;
        }
        try {
            int size = linkedList.size();
            if (i > size) {
                i = size;
            }
            ArrayList<bs> arrayList = new ArrayList<>(i);
            int i2 = 0;
            int i3 = 0;
            while (i2 < size) {
                bs bsVar = (bs) this.a.get(i2);
                if (bsVar != null) {
                    int i4 = bsVar.a;
                    if (z) {
                        if (i4 == 0) {
                            arrayList.add(bsVar);
                            this.a.remove(i2);
                            size--;
                            i2--;
                            i3++;
                        }
                    } else if (i4 < 0) {
                        arrayList.add(bsVar);
                        this.a.remove(i2);
                        size--;
                        i2--;
                        i3++;
                    }
                    if (i3 >= i) {
                        break;
                    }
                }
                i2++;
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }
}
