package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class m76 extends q76 {
    public int a = 0;
    public final int b;
    public final /* synthetic */ r86 c;

    public m76(r86 r86Var) {
        this.c = r86Var;
        this.b = r86Var.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // defpackage.f86
    public final byte zza() {
        int i = this.a;
        if (i < this.b) {
            this.a = i + 1;
            return this.c.zzb(i);
        }
        gv.a();
        return (byte) 0;
    }
}
