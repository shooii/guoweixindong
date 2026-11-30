package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tg5 {
    public static int g;
    public int b;
    public int d;
    public ArrayList a = new ArrayList();
    public boolean c = false;
    public ArrayList e = null;
    public int f = -1;

    public tg5(int i) {
        int i2 = g;
        g = i2 + 1;
        this.b = i2;
        this.d = i;
    }

    public boolean a(vi0 vi0Var) {
        if (this.a.contains(vi0Var)) {
            return false;
        }
        this.a.add(vi0Var);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.a.size();
        if (this.f != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                tg5 tg5Var = (tg5) arrayList.get(i);
                if (this.f == tg5Var.b) {
                    g(this.d, tg5Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public final String e() {
        int i = this.d;
        if (i == 0) {
            return "Horizontal";
        }
        if (i == 1) {
            return "Vertical";
        }
        return i == 2 ? "Both" : "Unknown";
    }

    public int f(al2 al2Var, int i) {
        if (this.a.size() == 0) {
            return 0;
        }
        return j(al2Var, this.a, i);
    }

    public void g(int i, tg5 tg5Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vi0 vi0Var = (vi0) obj;
            tg5Var.a(vi0Var);
            if (i == 0) {
                vi0Var.I0 = tg5Var.c();
            } else {
                vi0Var.J0 = tg5Var.c();
            }
        }
        this.f = tg5Var.b;
    }

    public void h(boolean z) {
        this.c = z;
    }

    public void i(int i) {
        this.d = i;
    }

    public final int j(al2 al2Var, ArrayList arrayList, int i) {
        int iX;
        int iX2;
        wi0 wi0Var = (wi0) ((vi0) arrayList.get(0)).I();
        al2Var.D();
        wi0Var.g(al2Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((vi0) arrayList.get(i2)).g(al2Var, false);
        }
        if (i == 0 && wi0Var.W0 > 0) {
            l90.b(wi0Var, al2Var, arrayList, 0);
        }
        if (i == 1 && wi0Var.X0 > 0) {
            l90.b(wi0Var, al2Var, arrayList, 1);
        }
        try {
            al2Var.z();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.e = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.e.add(new tg5$a(this, (vi0) arrayList.get(i3), al2Var, i));
        }
        if (i == 0) {
            iX = al2Var.x(wi0Var.O);
            iX2 = al2Var.x(wi0Var.Q);
            al2Var.D();
        } else {
            iX = al2Var.x(wi0Var.P);
            iX2 = al2Var.x(wi0Var.R);
            al2Var.D();
        }
        return iX2 - iX;
    }

    public String toString() {
        String str = e() + " [" + this.b + "] <";
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            str = str + " " + ((vi0) obj).r();
        }
        return str.concat(" >");
    }
}
