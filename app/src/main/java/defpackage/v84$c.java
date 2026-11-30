package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v84$c {
    public HashMap a = new HashMap();

    public final void a(tz2 tz2Var) {
        int i = tz2Var.a;
        int i2 = tz2Var.b;
        TreeMap treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
        if (treeMap == null) {
            treeMap = new TreeMap();
            this.a.put(Integer.valueOf(i), treeMap);
        }
        tz2 tz2Var2 = (tz2) treeMap.get(Integer.valueOf(i2));
        if (tz2Var2 != null) {
            Log.w("ROOM", "Overriding migration " + tz2Var2 + " with " + tz2Var);
        }
        treeMap.put(Integer.valueOf(i2), tz2Var);
    }

    public void b(tz2... tz2VarArr) {
        for (tz2 tz2Var : tz2VarArr) {
            a(tz2Var);
        }
    }

    public List c(int i, int i2) {
        if (i == i2) {
            return Collections.EMPTY_LIST;
        }
        return d(new ArrayList(), i2 > i, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052 A[LOOP:0: B:2:0x0000->B:26:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x003d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[DONT_INVERT] */
    public final List d(List list, boolean z, int i, int i2) {
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        int iIntValue;
        boolean z2;
        while (true) {
            if (z) {
                if (i >= i2) {
                    break;
                }
                treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
                if (treeMap == null) {
                    return null;
                }
                if (z) {
                    setKeySet = treeMap.descendingKeySet();
                } else {
                    setKeySet = treeMap.keySet();
                }
                it = setKeySet.iterator();
                while (true) {
                    if (it.hasNext()) {
                        iIntValue = i;
                        z2 = false;
                        break;
                    }
                    Integer num = (Integer) it.next();
                    iIntValue = num.intValue();
                    if (!z) {
                        if (iIntValue >= i2 && iIntValue < i) {
                            list.add((tz2) treeMap.get(num));
                            z2 = true;
                            break;
                        }
                    } else if (iIntValue <= i2 && iIntValue > i) {
                        list.add((tz2) treeMap.get(num));
                        z2 = true;
                        break;
                    }
                }
                if (!z2) {
                    return null;
                }
                i = iIntValue;
            } else {
                if (i <= i2) {
                    break;
                }
                treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
                if (treeMap == null) {
                    return null;
                }
                if (z) {
                    setKeySet = treeMap.descendingKeySet();
                } else {
                    setKeySet = treeMap.keySet();
                }
                it = setKeySet.iterator();
                while (true) {
                    if (it.hasNext()) {
                        iIntValue = i;
                        z2 = false;
                        break;
                    }
                    Integer num2 = (Integer) it.next();
                    iIntValue = num2.intValue();
                    if (!z) {
                        if (iIntValue <= i2) {
                            continue;
                        }
                    } else if (iIntValue >= i2) {
                        continue;
                    }
                }
                if (!z2) {
                    return null;
                }
                i = iIntValue;
            }
        }
        return list;
    }

    public Map e() {
        return Collections.unmodifiableMap(this.a);
    }
}
