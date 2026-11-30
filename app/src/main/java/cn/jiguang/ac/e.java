package cn.jiguang.ac;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e implements Cloneable {
    private static i[] d = new i[0];
    private static h[] e = new h[0];
    private d a;
    private List[] b;
    private int c;

    public e(b bVar) {
        this(new d(bVar));
        for (int i = 0; i < 4; i++) {
            int iC = this.a.c(i);
            if (iC > 0) {
                this.b[i] = new ArrayList(iC);
            }
            for (int i2 = 0; i2 < iC; i2++) {
                this.b[i].add(i.a(bVar, i));
            }
        }
        this.c = bVar.a();
    }

    private int a(c cVar, int i, a aVar, int i2) {
        int size = this.b[i].size();
        int iA = cVar.a();
        int i3 = 0;
        i iVar = null;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i iVar2 = (i) this.b[i].get(i5);
            if (i == 3) {
                i4++;
            } else {
                if (iVar != null && !a(iVar2, iVar)) {
                    iA = cVar.a();
                    i3 = i5;
                }
                iVar2.a(cVar, i, aVar);
                if (cVar.a() > i2) {
                    cVar.a(iA);
                    return (size - i3) + i4;
                }
                iVar = iVar2;
            }
        }
        return i4;
    }

    public h[] b(int i) {
        if (this.b[i] == null) {
            return e;
        }
        LinkedList linkedList = new LinkedList();
        i[] iVarArrA = a(i);
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < iVarArrA.length; i2++) {
            g gVarD = iVarArrA[i2].d();
            if (!hashSet.contains(gVarD)) {
                linkedList.add(new h(iVarArrA[i2]));
                hashSet.add(gVarD);
                break;
                break;
            }
            int size = linkedList.size() - 1;
            while (true) {
                if (size < 0) {
                    linkedList.add(new h(iVarArrA[i2]));
                    hashSet.add(gVarD);
                    break;
                }
                h hVar = (h) linkedList.get(size);
                if (hVar.c() == iVarArrA[i2].f() && hVar.d() == iVarArrA[i2].g() && hVar.b().equals(gVarD)) {
                    hVar.a(iVarArrA[i2]);
                    break;
                }
                size--;
            }
        }
        return (h[]) linkedList.toArray(new h[linkedList.size()]);
    }

    public byte[] c(int i) {
        c cVar = new c();
        a(cVar, i);
        this.c = cVar.a();
        return cVar.b();
    }

    public Object clone() {
        e eVar = new e();
        int i = 0;
        while (true) {
            List[] listArr = this.b;
            if (i >= listArr.length) {
                eVar.a = (d) this.a.clone();
                eVar.c = this.c;
                return eVar;
            }
            if (listArr[i] != null) {
                eVar.b[i] = new LinkedList(this.b[i]);
            }
            i++;
        }
    }

    public e() {
        this(new d());
    }

    private e(d dVar) {
        this.b = new List[4];
        this.a = dVar;
    }

    public e(byte[] bArr) {
        this(new b(bArr));
    }

    public static e a(i iVar) {
        e eVar = new e();
        eVar.a(iVar, 0);
        return eVar;
    }

    public i a() {
        List list = this.b[0];
        if (list == null || list.size() == 0) {
            return null;
        }
        return (i) list.get(0);
    }

    public void a(i iVar, int i) {
        List[] listArr = this.b;
        if (listArr[i] == null) {
            listArr[i] = new LinkedList();
        }
        this.a.b(i);
        this.b[i].add(iVar);
    }

    private boolean a(c cVar, int i) {
        if (i < 12) {
            return false;
        }
        cVar.a();
        this.a.a(cVar);
        a aVar = new a();
        this.a.c();
        for (int i2 = 0; i2 < 4; i2++) {
            if (this.b[i2] != null) {
                a(cVar, i2, aVar, i);
            }
        }
        return true;
    }

    private static boolean a(i iVar, i iVar2) {
        return iVar.f() == iVar2.f() && iVar.g() == iVar2.g() && iVar.d().equals(iVar2.d());
    }

    public i[] a(int i) {
        List list = this.b[i];
        return list == null ? d : (i[]) list.toArray(new i[list.size()]);
    }
}
