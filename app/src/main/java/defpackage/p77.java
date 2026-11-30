package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class p77 extends k87 {
    public String a;
    public boolean b;
    public int c;
    public byte d;

    @Override // defpackage.k87
    public final k87 a(boolean z) {
        this.b = true;
        this.d = (byte) (1 | this.d);
        return this;
    }

    @Override // defpackage.k87
    public final k87 b(int i) {
        this.c = 1;
        this.d = (byte) (this.d | 2);
        return this;
    }

    @Override // defpackage.k87
    public final m87 c() {
        String str;
        if (this.d == 3 && (str = this.a) != null) {
            return new t77(str, this.b, this.c, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" libraryName");
        }
        if ((this.d & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.d & 2) == 0) {
            sb.append(" firelogEventType");
        }
        uk5.a("Missing required properties:".concat(sb.toString()));
        return null;
    }

    public final k87 d(String str) {
        this.a = "common";
        return this;
    }
}
