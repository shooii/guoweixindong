package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dy extends eb {
    private StringBuilder a;
    private boolean b;

    public dy() {
        this.a = new StringBuilder();
        this.b = true;
    }

    @Override // com.amap.api.col.s.eb
    public final byte[] a(byte[] bArr) {
        byte[] bArrA = cd.a(this.a.toString());
        this.d = bArrA;
        this.b = true;
        StringBuilder sb = this.a;
        sb.delete(0, sb.length());
        return bArrA;
    }

    @Override // com.amap.api.col.s.eb
    public final void b(byte[] bArr) {
        String strA = cd.a(bArr);
        if (this.b) {
            this.b = false;
        } else {
            this.a.append(",");
        }
        StringBuilder sb = this.a;
        sb.append("{\"log\":\"");
        sb.append(strA);
        sb.append("\"}");
    }

    public dy(eb ebVar) {
        super(ebVar);
        this.a = new StringBuilder();
        this.b = true;
    }
}
