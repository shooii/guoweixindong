package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fl extends fo {
    private StringBuilder a;
    private boolean b;

    public fl() {
        this.a = new StringBuilder();
        this.b = true;
    }

    @Override // com.amap.api.mapcore2d.fo
    public byte[] a(byte[] bArr) {
        byte[] bArrA = db.a(this.a.toString());
        c(bArrA);
        this.b = true;
        StringBuilder sb = this.a;
        sb.delete(0, sb.length());
        return bArrA;
    }

    @Override // com.amap.api.mapcore2d.fo
    public void b(byte[] bArr) {
        String strA = db.a(bArr);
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

    public fl(fo foVar) {
        super(foVar);
        this.a = new StringBuilder();
        this.b = true;
    }
}
