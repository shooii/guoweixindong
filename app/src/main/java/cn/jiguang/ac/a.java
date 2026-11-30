package cn.jiguang.ac;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private a$a[] a = new a$a[17];

    public void a(int i, g gVar) {
        if (i > 16383) {
            return;
        }
        int iHashCode = (gVar.hashCode() & Integer.MAX_VALUE) % 17;
        a$a a_a = new a$a(null);
        a_a.a = gVar;
        a_a.b = i;
        a$a[] a_aArr = this.a;
        a_a.c = a_aArr[iHashCode];
        a_aArr[iHashCode] = a_a;
    }

    public int a(g gVar) {
        int i = -1;
        for (a$a a_a = this.a[(gVar.hashCode() & Integer.MAX_VALUE) % 17]; a_a != null; a_a = a_a.c) {
            if (a_a.a.equals(gVar)) {
                i = a_a.b;
            }
        }
        return i;
    }
}
