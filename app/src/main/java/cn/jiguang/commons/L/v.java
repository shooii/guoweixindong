package cn.jiguang.commons.L;

import android.text.TextUtils;
import cn.jpush.android.service.WakedResultReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class v {
    private static final byte[] a = {120, 101};
    private static final Pattern c = Pattern.compile("^zygote[0-9]*$");

    public static List a(int i) {
        try {
            List listA = aa.a(new String[]{n.c(a)}, 1);
            if (listA != null && !listA.isEmpty()) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                Map mapD = d((String) listA.remove(0));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    cn.jiguang.commons.p001c.l lVarA = a((String) it.next(), mapD);
                    if (lVarA != null) {
                        if (i == 3 || !a(lVarA.d)) {
                            if (!"ps".equals(lVarA.e)) {
                                a(lVarA);
                                arrayList.add(lVarA);
                            }
                        } else if (c(lVarA.e)) {
                            hashSet.add(lVarA.c);
                        }
                    }
                }
                return (i != 1 || hashSet.isEmpty()) ? arrayList : a(arrayList, hashSet);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static boolean c(String str) {
        return c.matcher(str).matches();
    }

    private static Map d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Collections.addAll(linkedList, str.split("\\s+"));
        int size = linkedList.size() - 1;
        HashMap map = new HashMap();
        int iA = a(linkedList, "USER", 0);
        int iA2 = a(linkedList, "PID", 1);
        int iA3 = a(linkedList, "PPID", 2);
        int iA4 = a(linkedList, "NAME", size);
        if (iA == 0 && iA2 == 1 && iA3 == 2 && iA4 == size) {
            return null;
        }
        map.put("USER", Integer.valueOf(iA));
        map.put("PID", Integer.valueOf(iA2));
        map.put("PPID", Integer.valueOf(iA3));
        map.put("NAME", Integer.valueOf(iA4));
        return map;
    }

    private static cn.jiguang.commons.p001c.l a(String str, Map map) {
        String[] strArrSplit;
        int length;
        String str2;
        if (TextUtils.isEmpty(str) || (length = (strArrSplit = str.split("\\s+")).length) < 3) {
            return null;
        }
        try {
            cn.jiguang.commons.p001c.l lVar = new cn.jiguang.commons.p001c.l();
            if (map == null || map.isEmpty()) {
                lVar.a = strArrSplit[0];
                lVar.c = strArrSplit[1];
                lVar.d = strArrSplit[2];
                str2 = strArrSplit[length - 1];
            } else {
                lVar.a = strArrSplit[((Integer) map.get("USER")).intValue()];
                lVar.c = strArrSplit[((Integer) map.get("PID")).intValue()];
                lVar.d = strArrSplit[((Integer) map.get("PPID")).intValue()];
                str2 = strArrSplit[((Integer) map.get("NAME")).intValue()];
            }
            lVar.e = str2;
            return lVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static int a(LinkedList linkedList, String str, int i) {
        int iIndexOf = linkedList.indexOf(str);
        if (iIndexOf == -1) {
            iIndexOf = linkedList.indexOf(str.toLowerCase(Locale.ENGLISH));
        }
        return iIndexOf == -1 ? i : iIndexOf;
    }

    private static List a(List list, HashSet hashSet) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (boolean z2 = false; !z2; z2 = z) {
            Iterator it = list.iterator();
            z = true;
            while (it.hasNext()) {
                cn.jiguang.commons.p001c.l lVar = (cn.jiguang.commons.p001c.l) it.next();
                if (hashSet.contains(lVar.d)) {
                    arrayList.add(lVar);
                    hashSet.add(lVar.c);
                    it.remove();
                    z = false;
                }
            }
        }
        return arrayList;
    }

    private static void a(cn.jiguang.commons.p001c.l lVar) {
    }

    private static boolean a(String str) {
        return "0".equals(str) || WakedResultReceiver.CONTEXT_KEY.equals(str) || WakedResultReceiver.WAKE_TYPE_KEY.equals(str);
    }
}
