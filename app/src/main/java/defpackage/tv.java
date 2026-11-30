package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tv {
    public final int a;
    public final String b;
    public final TreeSet c;
    public final ArrayList d;
    public us0 e;

    public tv(int i, String str, us0 us0Var) {
        this.a = i;
        this.b = str;
        this.e = us0Var;
        this.c = new TreeSet();
        this.d = new ArrayList();
    }

    public void a(vh4 vh4Var) {
        this.c.add(vh4Var);
    }

    public boolean b(jk0 jk0Var) {
        us0 us0Var = this.e;
        us0 us0VarF = us0Var.f(jk0Var);
        this.e = us0VarF;
        return !us0VarF.equals(us0Var);
    }

    public us0 c() {
        return this.e;
    }

    public vh4 d(long j, long j2) {
        vh4 vh4VarH = vh4.h(this.b, j);
        vh4 vh4Var = (vh4) this.c.floor(vh4VarH);
        if (vh4Var != null && vh4Var.b + vh4Var.c > j) {
            return vh4Var;
        }
        vh4 vh4Var2 = (vh4) this.c.ceiling(vh4VarH);
        if (vh4Var2 != null) {
            long j3 = vh4Var2.b - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return vh4.g(this.b, j, j2);
    }

    public TreeSet e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tv.class == obj.getClass()) {
            tv tvVar = (tv) obj;
            if (this.a == tvVar.a && this.b.equals(tvVar.b) && this.c.equals(tvVar.c) && this.e.equals(tvVar.e)) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.c.isEmpty();
    }

    public boolean g(long j, long j2) {
        for (int i = 0; i < this.d.size(); i++) {
            if (((tv$a) this.d.get(i)).a(j, j2)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.d.isEmpty();
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.e.hashCode();
    }

    public boolean i(long j, long j2) {
        int i = 0;
        while (true) {
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i >= size) {
                arrayList.add(new tv$a(j, j2));
                return true;
            }
            if (((tv$a) arrayList.get(i)).b(j, j2)) {
                return false;
            }
            i++;
        }
    }

    public boolean j(rv rvVar) {
        if (!this.c.remove(rvVar)) {
            return false;
        }
        File file = rvVar.e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public vh4 k(vh4 vh4Var, long j, boolean z) {
        long j2;
        fw3.s(this.c.remove(vh4Var));
        File file = (File) fw3.n(vh4Var.e);
        if (z) {
            j2 = j;
            File fileI = vh4.i((File) fw3.n(file.getParentFile()), this.a, vh4Var.b, j2);
            if (file.renameTo(fileI)) {
                file = fileI;
            } else {
                nn2.h("CachedContent", "Failed to rename " + file + " to " + fileI);
            }
        } else {
            j2 = j;
        }
        vh4 vh4VarD = vh4Var.d(file, j2);
        this.c.add(vh4VarD);
        return vh4VarD;
    }

    public void l(long j) {
        for (int i = 0; i < this.d.size(); i++) {
            if (((tv$a) this.d.get(i)).a == j) {
                this.d.remove(i);
                return;
            }
        }
        mq5.a();
    }

    public tv(int i, String str) {
        this(i, str, us0.c);
    }
}
