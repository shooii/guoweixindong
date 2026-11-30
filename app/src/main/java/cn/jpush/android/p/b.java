package cn.jpush.android.p;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.p;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static List<d> a = new LinkedList();
    private static List<d> b = new LinkedList();
    private static int c = 10;
    private Context d;
    private List<Integer> e;
    private AtomicBoolean f;

    private b() {
        this.e = new ArrayList();
        this.f = new AtomicBoolean(false);
    }

    private void c(String str, List<d> list) {
        Logger.v("InAppCacheMgr", "Action - saveObjects");
        if (list == null || list.size() < 0) {
            Logger.w("InAppCacheMgr", "mObjectList is null or size is 0");
            return;
        }
        if (list.size() == 0) {
            d(str);
            return;
        }
        try {
            File fileA = cn.jpush.android.ad.d.a(this.d, str);
            if (fileA == null) {
                Logger.w("InAppCacheMgr", "file is null");
                return;
            }
            new JSONArray();
            ArrayList arrayList = new ArrayList();
            for (int size = list.size() - 1; size >= 0; size--) {
                d dVar = list.get(size);
                if (dVar != null) {
                    if (dVar.bP > System.currentTimeMillis()) {
                        arrayList.add(0, dVar.c());
                        if (arrayList.size() == c) {
                            Logger.d("InAppCacheMgr", "[saveObjects] reach max cache message count: " + c + ", drop message count: " + (list.size() - c));
                            break;
                        }
                    } else {
                        list.remove(dVar);
                        Logger.dd("InAppCacheMgr", "saveObjects message out of date, endTime: " + dVar.d);
                        a(dVar, false);
                    }
                }
            }
            cn.jpush.android.ad.d.a(fileA.getAbsolutePath(), new JSONArray((Collection) arrayList).toString());
        } catch (Throwable th) {
            Logger.ww("InAppCacheMgr", "save Objects  error:" + th.getMessage());
        }
    }

    private void d(String str) {
        File fileA = cn.jpush.android.ad.d.a(this.d, str);
        if (fileA == null) {
            Logger.w("InAppCacheMgr", "can't get files dir");
        } else if (fileA.exists()) {
            fileA.delete();
        }
    }

    public List<d> a(int i) {
        ArrayList arrayList;
        synchronized (a) {
            try {
                arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (d dVar : a) {
                    if (dVar != null) {
                        if (dVar.bP <= System.currentTimeMillis()) {
                            Logger.dd("InAppCacheMgr", "getNotifyInApp out of date, endTime: " + dVar.bP);
                            a(dVar, false);
                            arrayList2.add(dVar);
                        } else if (dVar.az == i) {
                            arrayList.add(dVar);
                        }
                    }
                }
                a(arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0107  */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x0107, please report this as an issue */
    public d b(String str) {
        long j;
        String str2;
        String string;
        StringBuilder sb;
        d dVar = null;
        try {
            Iterator<d> it = b.iterator();
            while (true) {
                if (it.hasNext()) {
                    d next = it.next();
                    int i = next.bu;
                    if (4 == i) {
                        if (this.e.contains(Integer.valueOf(i))) {
                            str2 = "Full message had show, current type message show only once in this activity";
                            Logger.d("InAppCacheMgr", str2);
                        } else {
                            if (TextUtils.isEmpty(next.bS)) {
                                string = " full message target is null, so can show any activity";
                            } else if (!TextUtils.isEmpty(str) && str.contains(next.bS)) {
                                sb = new StringBuilder();
                                sb.append("find full match target=");
                                sb.append(str);
                                string = sb.toString();
                            }
                            Logger.d("InAppCacheMgr", string);
                            dVar = next;
                        }
                    } else if (3 == i) {
                        if (this.e.contains(Integer.valueOf(i))) {
                            str2 = "Interstitial message had show, current type message show only once in this activity";
                            Logger.d("InAppCacheMgr", str2);
                        } else {
                            if (TextUtils.isEmpty(next.bS)) {
                                string = " interstitial message target is null, so can show any activity";
                            } else if (!TextUtils.isEmpty(str) && str.contains(next.bS)) {
                                sb = new StringBuilder();
                                sb.append("find interstitial match target=");
                                sb.append(str);
                                string = sb.toString();
                            }
                            Logger.d("InAppCacheMgr", string);
                            dVar = next;
                        }
                    } else if (2 == i) {
                        if (TextUtils.isEmpty(next.bS)) {
                            string = " banner message target is null, so can show any activity";
                            Logger.d("InAppCacheMgr", string);
                            dVar = next;
                        } else if (!TextUtils.isEmpty(str) && str.contains(next.bS)) {
                            sb = new StringBuilder();
                            sb.append("find banner match target=");
                            sb.append(str);
                            string = sb.toString();
                            Logger.d("InAppCacheMgr", string);
                            dVar = next;
                        }
                    }
                    if (dVar != null) {
                        j = dVar.bP;
                        if (j <= System.currentTimeMillis()) {
                            Logger.dd("InAppCacheMgr", "getMessage  out of date, endTime: " + j);
                            a(dVar, false);
                            c(dVar.d);
                            return b(str);
                        }
                    }
                    return dVar;
                }
                if (dVar == null && a.size() > 0) {
                    Logger.d("InAppCacheMgr", "find notify to inapp message match target=" + str);
                    dVar = a.get(0);
                }
                if (dVar != null) {
                    j = dVar.bP;
                    if (j <= System.currentTimeMillis()) {
                        Logger.dd("InAppCacheMgr", "getMessage  out of date, endTime: " + j);
                        a(dVar, false);
                        c(dVar.d);
                        return b(str);
                    }
                }
                return dVar;
            }
        } catch (Throwable th) {
            Logger.d("InAppCacheMgr", "get message throwable=" + th);
        }
    }

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    private static String d(int i) {
        return b(i) ? "notify_inapp_data" : "inapp_data";
    }

    private void d(List<d> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        Collections.sort(list, new b$2(this));
    }

    public static b a() {
        return b$a.a();
    }

    public d a(String str) {
        Logger.d("InAppCacheMgr", "deleteMessage msgID=" + str);
        for (d dVar : a) {
            if (dVar.d.equals(str)) {
                return dVar;
            }
        }
        for (d dVar2 : b) {
            if (dVar2.d.equals(str)) {
                return dVar2;
            }
        }
        return null;
    }

    public void a(Context context) {
        this.d = context;
        a(a, "notify_inapp_data", true);
        a(b, "inapp_data", true);
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        int i = dVar.bt;
        int i2 = dVar.ay;
        if (i2 <= 0) {
            i2 = 10;
        }
        c = i2;
        a(c(i), dVar, d(i));
    }

    private void a(d dVar, boolean z) {
        if (z) {
            cn.jpush.android.helper.d.a(this.d, dVar.d, 2007L, 4);
        } else if (40 == dVar.bt) {
            cn.jpush.android.helper.d.a(dVar.d, 1603L, this.d);
        } else {
            cn.jpush.android.helper.d.a(this.d, dVar.d, 2002L, 4);
        }
    }

    public void a(String str, List<d> list) {
        c(str, list);
    }

    public void a(List<d> list) {
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            a.remove(it.next());
        }
        a("notify_inapp_data", a);
    }

    private void a(List<d> list, d dVar, String str) {
        if (a(dVar, list)) {
            Logger.d("InAppCacheMgr", "the notify message cache already, messageId: " + dVar.d);
        } else {
            b(list);
            list.add(dVar);
            d(list);
            c(str, list);
        }
    }

    private void a(List<d> list, String str, boolean z) {
        if (z) {
            list.clear();
        }
        b(str, list);
        d(list);
    }

    private boolean a(d dVar, List<d> list) {
        if (list.size() <= 0) {
            return false;
        }
        if (dVar == null) {
            return true;
        }
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().d.equals(dVar.d)) {
                return true;
            }
        }
        return false;
    }

    public void c() {
        this.e.clear();
    }

    private static List<d> c(int i) {
        return b(i) ? a : b;
    }

    private void c(List<d> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        Collections.sort(list, new b$1(this));
    }

    public boolean c(String str) {
        String str2;
        List<d> list;
        Logger.d("InAppCacheMgr", "deleteMessage msgID=" + str);
        for (d dVar : a) {
            if (dVar.d.equals(str)) {
                a.remove(dVar);
                Logger.d("InAppCacheMgr", "deleteMessage  mNotifyInAppList remove msgID=" + str);
                str2 = "notify_inapp_data";
                list = a;
                a(str2, list);
                return true;
            }
        }
        for (d dVar2 : b) {
            if (dVar2.d.equals(str)) {
                b.remove(dVar2);
                Logger.d("InAppCacheMgr", "deleteMessage  mInAppList remove msgID=" + str);
                str2 = "inapp_data";
                list = b;
                a(str2, list);
                return true;
            }
        }
        return false;
    }

    public synchronized int b() {
        return a.size() + b.size();
    }

    public void b(d dVar) {
        try {
            List arrayList = this.e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.e = arrayList;
            }
            arrayList.add(Integer.valueOf(dVar.bu));
        } catch (Throwable unused) {
        }
    }

    private void b(String str, List<d> list) {
        try {
            File fileA = cn.jpush.android.ad.d.a(this.d, str);
            if (fileA != null && fileA.exists()) {
                String strC = cn.jpush.android.ad.d.c(fileA);
                if (!TextUtils.isEmpty(strC)) {
                    JSONArray jSONArray = new JSONArray(strC);
                    this.f.set(false);
                    for (int length = jSONArray.length() - 1; length >= 0; length--) {
                        d dVarB = d.b(jSONArray.get(length).toString());
                        if (dVarB != null) {
                            long j = dVarB.bP;
                            if (j > System.currentTimeMillis()) {
                                list.add(dVarB);
                                if (list.size() == c) {
                                    Logger.d("InAppCacheMgr", "[loadObjects] reach max cache message count: " + c + ", drop message count: " + (jSONArray.length() - c));
                                    break;
                                }
                            } else {
                                Logger.dd("InAppCacheMgr", "loadObjects message out of date, endTime: " + j);
                                this.f.set(true);
                                a(dVarB, false);
                            }
                        }
                    }
                }
            }
            if (this.f.get()) {
                a(str, list);
            }
        } catch (Throwable th) {
            try {
                Logger.w("InAppCacheMgr", "load objects error:" + th.getMessage());
                d(str);
                if (this.f.get()) {
                }
            } catch (Throwable th2) {
                if (this.f.get()) {
                    a(str, list);
                }
                p.a((Closeable) null);
                throw th2;
            }
        }
        p.a((Closeable) null);
        Logger.i("InAppCacheMgr", "load object size: " + list.size());
    }

    private void b(List<d> list) {
        if (list.size() >= c) {
            c(list);
            while (list.size() >= c) {
                d dVar = list.get(0);
                list.remove(0);
                cn.jpush.android.ad.d.d(this.d, dVar.d);
                a(dVar, true);
            }
            d(list);
        }
    }

    private static boolean b(int i) {
        return 40 == i;
    }
}
