package cn.jiguang.ab;

import android.content.Context;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static final Comparator<d> a = new e$1();

    public static LinkedHashSet<g> a(Context context, LinkedHashSet<g> linkedHashSet, long j) {
        if ((linkedHashSet != null ? linkedHashSet.size() : 0) == 0) {
            return new LinkedHashSet<>();
        }
        LinkedList linkedList = new LinkedList();
        boolean z = true;
        for (g gVar : linkedHashSet) {
            if (gVar.a()) {
                cn.jiguang.e.a<String> aVarF = cn.jiguang.e.a.f(gVar.toString());
                cn.jiguang.e.a<String> aVarG = cn.jiguang.e.a.g(gVar.toString());
                String str = (String) cn.jiguang.e.b.a(context, aVarG);
                if (TextUtils.isEmpty(str)) {
                    str = (String) cn.jiguang.e.b.a(context, aVarF);
                }
                d dVarA = d.a(str);
                if (dVarA == null) {
                    dVarA = new d(gVar);
                }
                if (z) {
                    dVarA.e = 1;
                    z = false;
                }
                if (j > 0) {
                    dVarA.c = j;
                    cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{aVarG.a(dVarA.a())});
                }
                linkedList.add(dVarA);
            }
        }
        return a(context, (LinkedList<LinkedList<d>>) a(linkedList, a));
    }

    public static LinkedHashSet<g> a(Context context, LinkedList<LinkedList<d>> linkedList) {
        boolean zE = cn.jiguang.av.b.e(context);
        LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<LinkedList<d>> it = linkedList.iterator();
        while (it.hasNext()) {
            Iterator<d> it2 = it.next().iterator();
            while (it2.hasNext()) {
                g gVar = it2.next().a;
                if (gVar.a.contains(":")) {
                    arrayList.add(gVar);
                } else {
                    arrayList2.add(gVar);
                }
            }
        }
        linkedHashSet.clear();
        if (zE) {
            linkedHashSet.addAll(arrayList);
            linkedHashSet.addAll(arrayList2);
            return linkedHashSet;
        }
        linkedHashSet.addAll(arrayList2);
        linkedHashSet.addAll(arrayList);
        return linkedHashSet;
    }

    private static <T> LinkedList<LinkedList<T>> a(Collection<T> collection, Comparator<T> comparator) {
        int size = collection != null ? collection.size() : 0;
        if (size == 0) {
            return new LinkedList<>();
        }
        LinkedList<LinkedList<T>> linkedList = new LinkedList<>();
        if (size == 1) {
            linkedList.add(new LinkedList<>(collection));
            return linkedList;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (T t : collection) {
            int i = 0;
            while (true) {
                if (i >= linkedList.size()) {
                    LinkedList<T> linkedList2 = new LinkedList<>();
                    linkedList2.add(t);
                    linkedList.add(linkedList2);
                    break;
                }
                LinkedList<T> linkedList3 = linkedList.get(i);
                int iCompare = comparator.compare(t, linkedList3.get(0));
                if (iCompare == 0) {
                    linkedList3.add(secureRandom.nextInt(linkedList3.size() + 1), t);
                    break;
                }
                if (iCompare < 0) {
                    LinkedList<T> linkedList4 = new LinkedList<>();
                    linkedList4.add(t);
                    linkedList.add(i, linkedList4);
                    break;
                }
                i++;
            }
        }
        return linkedList;
    }

    public static void a(Context context, g gVar, int i, long j) {
        if (gVar != null) {
            cn.jiguang.e.a<String> aVarF = cn.jiguang.e.a.f(gVar.toString());
            cn.jiguang.e.a<String> aVarG = cn.jiguang.e.a.g(gVar.toString());
            String str = (String) cn.jiguang.e.b.a(context, aVarG);
            if (TextUtils.isEmpty(str)) {
                str = (String) cn.jiguang.e.b.a(context, aVarF);
            }
            d dVarA = d.a(str);
            if (dVarA == null) {
                dVarA = new d(gVar);
            }
            dVarA.d = j;
            dVarA.b = i;
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{aVarG.a(dVarA.a())});
        }
    }
}
