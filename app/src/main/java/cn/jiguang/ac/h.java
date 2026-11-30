package cn.jiguang.ac;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h implements Serializable {
    private List a;
    private short b;
    private short c;

    public h() {
        this.a = new ArrayList(1);
        this.b = (short) 0;
        this.c = (short) 0;
    }

    private void b(i iVar) {
        short s = this.b;
        List list = this.a;
        if (s == 0) {
            list.add(iVar);
        } else {
            list.add(list.size() - this.b, iVar);
        }
    }

    public synchronized void a(i iVar) {
        if (this.a.size() == 0) {
            b(iVar);
            return;
        }
        i iVarF = f();
        if (!iVar.a(iVarF)) {
            throw new IllegalArgumentException("record does not match rrset");
        }
        if (iVar.h() != iVarF.h()) {
            if (iVar.h() > iVarF.h()) {
                iVar = iVar.i();
                iVar.a(iVarF.h());
            } else {
                for (int i = 0; i < this.a.size(); i++) {
                    i iVarI = ((i) this.a.get(i)).i();
                    iVarI.a(iVar.h());
                    this.a.set(i, iVarI);
                }
            }
        }
        if (!this.a.contains(iVar)) {
            b(iVar);
        }
    }

    public int c() {
        return f().f();
    }

    public int d() {
        return f().g();
    }

    public synchronized long e() {
        return f().h();
    }

    public synchronized i f() {
        if (this.a.size() == 0) {
            throw new IllegalStateException("rrset is empty");
        }
        return (i) this.a.get(0);
    }

    public String toString() {
        if (this.a.size() == 0) {
            return "{empty}";
        }
        StringBuffer stringBuffer = new StringBuffer("{ ");
        stringBuffer.append(b() + " ");
        stringBuffer.append(e() + " ");
        stringBuffer.append(a(a(true, false)));
        if (this.b > 0) {
            stringBuffer.append(" sigs: ");
            stringBuffer.append(a(a(false, false)));
        }
        stringBuffer.append(" }");
        return stringBuffer.toString();
    }

    public h(i iVar) {
        this();
        b(iVar);
    }

    public g b() {
        return f().d();
    }

    public synchronized Iterator a() {
        return a(true, true);
    }

    private synchronized Iterator a(boolean z, boolean z2) {
        int i;
        List listSubList;
        int size = this.a.size();
        short s = this.b;
        int i2 = z ? size - s : s;
        if (i2 == 0) {
            return Collections.EMPTY_LIST.iterator();
        }
        if (!z) {
            i = size - s;
        } else if (z2) {
            i = this.c;
            if (i >= i2) {
                this.c = (short) 0;
                i = 0;
            }
            this.c = (short) (i + 1);
        } else {
            i = 0;
        }
        ArrayList arrayList = new ArrayList(i2);
        List list = this.a;
        if (z) {
            arrayList.addAll(list.subList(i, i2));
            if (i != 0) {
                listSubList = this.a.subList(0, i);
            }
            return arrayList.iterator();
        }
        listSubList = list.subList(i, size);
        arrayList.addAll(listSubList);
        return arrayList.iterator();
    }

    private String a(Iterator it) {
        StringBuffer stringBuffer = new StringBuffer();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            stringBuffer.append("[");
            stringBuffer.append(iVar.c());
            stringBuffer.append("]");
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }
}
