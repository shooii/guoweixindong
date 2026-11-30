package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class os4 {
    public final List a;

    public os4(ps4... ps4VarArr) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Collections.addAll(arrayList, ps4VarArr);
    }

    public static void b(List list, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(list, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public boolean a(ps4 ps4Var) {
        return this.a.add(ps4Var);
    }

    public final List c(int i) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i, new int[i], 0);
        return arrayList;
    }

    public List d(List list) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.a.size()) {
            return null;
        }
        List<int[]> listC = c(this.a.size());
        ps4[] ps4VarArr = new ps4[list.size()];
        for (int[] iArr : listC) {
            boolean zJ = true;
            for (int i = 0; i < this.a.size(); i++) {
                if (iArr[i] < list.size()) {
                    zJ &= ((ps4) this.a.get(i)).j((ps4) list.get(iArr[i]));
                    if (!zJ) {
                        break;
                    }
                    ps4VarArr[iArr[i]] = (ps4) this.a.get(i);
                }
            }
            if (zJ) {
                return Arrays.asList(ps4VarArr);
            }
        }
        return null;
    }

    public os4() {
        this.a = new ArrayList();
    }
}
