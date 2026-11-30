package io.netty.handler.codec.http;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum HttpStatusClass$1 extends HttpStatusClass {
    public HttpStatusClass$1(String str, int i, int i2, int i3, String str2) {
        super(str, i, i2, i3, str2, null);
    }

    @Override // io.netty.handler.codec.http.HttpStatusClass
    public boolean contains(int i) {
        return i < 100 || i >= 600;
    }
}
