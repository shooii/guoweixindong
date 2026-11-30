package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hn {
    public final Map a = new HashMap();

    public int[] a() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map$Entry map$Entry : this.a.entrySet()) {
            if (((Integer) map$Entry.getValue()).intValue() > iIntValue) {
                iIntValue = ((Integer) map$Entry.getValue()).intValue();
                arrayList.clear();
                arrayList.add(map$Entry.getKey());
            } else if (((Integer) map$Entry.getValue()).intValue() == iIntValue) {
                arrayList.add(map$Entry.getKey());
            }
        }
        return ro3.b(arrayList);
    }

    public void b(int i) {
        Integer num = (Integer) this.a.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
        }
        this.a.put(Integer.valueOf(i), Integer.valueOf(num.intValue() + 1));
    }
}
