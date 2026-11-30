package io.netty.handler.codec.http.cookie;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum CookieHeaderNames$SameSite {
    Lax,
    Strict,
    None;

    public static CookieHeaderNames$SameSite of(String str) {
        if (str == null) {
            return null;
        }
        for (CookieHeaderNames$SameSite cookieHeaderNames$SameSite : (CookieHeaderNames$SameSite[]) CookieHeaderNames$SameSite.class.getEnumConstants()) {
            if (cookieHeaderNames$SameSite.name().equalsIgnoreCase(str)) {
                return cookieHeaderNames$SameSite;
            }
        }
        return null;
    }
}
