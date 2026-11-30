package okhttp3;

import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MultipartBody$Part {
    public static final MultipartBody$Part$Companion Companion = new MultipartBody$Part$Companion(null);
    private final RequestBody body;
    private final Headers headers;

    private MultipartBody$Part(Headers headers, RequestBody requestBody) {
        this.headers = headers;
        this.body = requestBody;
    }

    public static final MultipartBody$Part create(Headers headers, RequestBody requestBody) {
        return Companion.create(headers, requestBody);
    }

    public static final MultipartBody$Part createFormData(String str, String str2) {
        return Companion.createFormData(str, str2);
    }

    /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
    public final RequestBody m197deprecated_body() {
        return this.body;
    }

    /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
    public final Headers m198deprecated_headers() {
        return this.headers;
    }

    public final RequestBody body() {
        return this.body;
    }

    public final Headers headers() {
        return this.headers;
    }

    public static final MultipartBody$Part create(RequestBody requestBody) {
        return Companion.create(requestBody);
    }

    public static final MultipartBody$Part createFormData(String str, String str2, RequestBody requestBody) {
        return Companion.createFormData(str, str2, requestBody);
    }

    public /* synthetic */ MultipartBody$Part(Headers headers, RequestBody requestBody, ts0 ts0Var) {
        this(headers, requestBody);
    }
}
