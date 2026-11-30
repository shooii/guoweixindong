package defpackage;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zt1 {
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public tt1 d;

    public void A(tt1 tt1Var) {
        this.d = tt1Var;
    }

    public Bundle B(String str, Bundle bundle) {
        HashMap map = this.c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    public void a(ws1 ws1Var) {
        if (this.a.contains(ws1Var)) {
            qh4.a("Fragment already added: ", ws1Var);
            return;
        }
        synchronized (this.a) {
            this.a.add(ws1Var);
        }
        ws1Var.l = true;
    }

    public void b() {
        this.b.values().removeAll(Collections.singleton(null));
    }

    public boolean c(String str) {
        return this.b.get(str) != null;
    }

    public void d(int i) {
        for (yt1 yt1Var : this.b.values()) {
            if (yt1Var != null) {
                yt1Var.t(i);
            }
        }
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (yt1 yt1Var : this.b.values()) {
                printWriter.print(str);
                if (yt1Var != null) {
                    ws1 ws1VarK = yt1Var.k();
                    printWriter.println(ws1VarK);
                    ws1VarK.g(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                ws1 ws1Var = (ws1) this.a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(ws1Var.toString());
            }
        }
    }

    public ws1 f(String str) {
        yt1 yt1Var = (yt1) this.b.get(str);
        if (yt1Var != null) {
            return yt1Var.k();
        }
        return null;
    }

    public ws1 g(int i) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            ws1 ws1Var = (ws1) this.a.get(size);
            if (ws1Var != null && ws1Var.x == i) {
                return ws1Var;
            }
        }
        for (yt1 yt1Var : this.b.values()) {
            if (yt1Var != null) {
                ws1 ws1VarK = yt1Var.k();
                if (ws1VarK.x == i) {
                    return ws1VarK;
                }
            }
        }
        return null;
    }

    public ws1 h(String str) {
        if (str != null) {
            for (int size = this.a.size() - 1; size >= 0; size--) {
                ws1 ws1Var = (ws1) this.a.get(size);
                if (ws1Var != null && str.equals(ws1Var.z)) {
                    return ws1Var;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (yt1 yt1Var : this.b.values()) {
            if (yt1Var != null) {
                ws1 ws1VarK = yt1Var.k();
                if (str.equals(ws1VarK.z)) {
                    return ws1VarK;
                }
            }
        }
        return null;
    }

    public ws1 i(String str) {
        ws1 ws1VarK;
        for (yt1 yt1Var : this.b.values()) {
            if (yt1Var != null && (ws1VarK = yt1Var.k().k(str)) != null) {
                return ws1VarK;
            }
        }
        return null;
    }

    public int j(ws1 ws1Var) {
        View view;
        View view2;
        ViewGroup viewGroup = ws1Var.H;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.a.indexOf(ws1Var);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            ws1 ws1Var2 = (ws1) this.a.get(i);
            if (ws1Var2.H == viewGroup && (view2 = ws1Var2.I) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.a.size()) {
                return -1;
            }
            ws1 ws1Var3 = (ws1) this.a.get(iIndexOf);
            if (ws1Var3.H == viewGroup && (view = ws1Var3.I) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    public List k() {
        ArrayList arrayList = new ArrayList();
        for (yt1 yt1Var : this.b.values()) {
            if (yt1Var != null) {
                arrayList.add(yt1Var);
            }
        }
        return arrayList;
    }

    public List l() {
        ArrayList arrayList = new ArrayList();
        for (yt1 yt1Var : this.b.values()) {
            if (yt1Var != null) {
                arrayList.add(yt1Var.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public HashMap m() {
        return this.c;
    }

    public yt1 n(String str) {
        return (yt1) this.b.get(str);
    }

    public List o() {
        ArrayList arrayList;
        if (this.a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    public tt1 p() {
        return this.d;
    }

    public Bundle q(String str) {
        return (Bundle) this.c.get(str);
    }

    public void r(yt1 yt1Var) {
        ws1 ws1VarK = yt1Var.k();
        if (c(ws1VarK.f)) {
            return;
        }
        this.b.put(ws1VarK.f, yt1Var);
        if (ws1VarK.D) {
            boolean z = ws1VarK.C;
            tt1 tt1Var = this.d;
            if (z) {
                tt1Var.a(ws1VarK);
            } else {
                tt1Var.k(ws1VarK);
            }
            ws1VarK.D = false;
        }
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + ws1VarK);
        }
    }

    public void s(yt1 yt1Var) {
        ws1 ws1VarK = yt1Var.k();
        if (ws1VarK.C) {
            this.d.k(ws1VarK);
        }
        if (this.b.get(ws1VarK.f) == yt1Var && ((yt1) this.b.put(ws1VarK.f, null)) != null && qt1.G0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + ws1VarK);
        }
    }

    public void t() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yt1 yt1Var = (yt1) this.b.get(((ws1) obj).f);
            if (yt1Var != null) {
                yt1Var.m();
            }
        }
        for (yt1 yt1Var2 : this.b.values()) {
            if (yt1Var2 != null) {
                yt1Var2.m();
                ws1 ws1VarK = yt1Var2.k();
                if (ws1VarK.m && !ws1VarK.g0()) {
                    if (ws1VarK.n && !this.c.containsKey(ws1VarK.f)) {
                        B(ws1VarK.f, yt1Var2.r());
                    }
                    s(yt1Var2);
                }
            }
        }
    }

    public void u(ws1 ws1Var) {
        synchronized (this.a) {
            this.a.remove(ws1Var);
        }
        ws1Var.l = false;
    }

    public void v() {
        this.b.clear();
    }

    public void w(List list) {
        this.a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ws1 ws1VarF = f(str);
                if (ws1VarF == null) {
                    em2.a("No instantiated fragment for (", str, ")");
                    return;
                }
                if (qt1.G0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + ws1VarF);
                }
                a(ws1VarF);
            }
        }
    }

    public void x(HashMap map) {
        this.c.clear();
        this.c.putAll(map);
    }

    public ArrayList y() {
        ArrayList arrayList = new ArrayList(this.b.size());
        for (yt1 yt1Var : this.b.values()) {
            if (yt1Var != null) {
                ws1 ws1VarK = yt1Var.k();
                B(ws1VarK.f, yt1Var.r());
                arrayList.add(ws1VarK.f);
                if (qt1.G0(2)) {
                    Log.v("FragmentManager", "Saved state of " + ws1VarK + ": " + ws1VarK.b);
                }
            }
        }
        return arrayList;
    }

    public ArrayList z() {
        synchronized (this.a) {
            try {
                if (this.a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.a.size());
                ArrayList arrayList2 = this.a;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ws1 ws1Var = (ws1) obj;
                    arrayList.add(ws1Var.f);
                    if (qt1.G0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + ws1Var.f + "): " + ws1Var);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
