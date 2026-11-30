package cn.jiguang.ac;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m extends i {
    private int e;
    private int f;
    private int g;
    private g h;

    @Override // cn.jiguang.ac.i
    public void a(b bVar) {
        this.e = bVar.g();
        this.f = bVar.g();
        this.g = bVar.g();
        this.h = new g(bVar);
    }

    @Override // cn.jiguang.ac.i
    public String b() {
        StringBuffer stringBuffer = new StringBuffer(this.e + " ");
        stringBuffer.append(this.f + " ");
        stringBuffer.append(this.g + " ");
        stringBuffer.append(this.h);
        return stringBuffer.toString();
    }

    public int j() {
        return this.g;
    }

    public g k() {
        return this.h;
    }

    @Override // cn.jiguang.ac.i
    public void a(c cVar, a aVar, boolean z) {
        cVar.c(this.e);
        cVar.c(this.f);
        cVar.c(this.g);
        this.h.a(cVar, (a) null, z);
    }
}
