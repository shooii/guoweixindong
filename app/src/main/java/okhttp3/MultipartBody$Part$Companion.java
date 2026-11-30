package okhttp3;

import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MultipartBody$Part$Companion {
    public /* synthetic */ MultipartBody$Part$Companion(ts0 ts0Var) {
        this();
    }

    public final MultipartBody$Part create(Headers headers, RequestBody requestBody) {
        requestBody.getClass();
        if ((headers != null ? headers.get("Content-Type") : null) != null) {
            xm5.a("Unexpected header: Content-Type");
            return null;
        }
        if ((headers != null ? headers.get("Content-Length") : null) == null) {
            return new MultipartBody$Part(headers, requestBody, null);
        }
        xm5.a("Unexpected header: Content-Length");
        return null;
    }

    public final MultipartBody$Part createFormData(String str, String str2, RequestBody requestBody) {
        str.getClass();
        requestBody.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=");
        MultipartBody$Companion multipartBody$Companion = MultipartBody.Companion;
        multipartBody$Companion.appendQuotedString$okhttp(sb, str);
        if (str2 != null) {
            sb.append("; filename=");
            multipartBody$Companion.appendQuotedString$okhttp(sb, str2);
        }
        return create(new Headers$Builder().addUnsafeNonAscii("Content-Disposition", sb.toString()).build(), requestBody);
    }

    private MultipartBody$Part$Companion() {
    }

    public final MultipartBody$Part create(RequestBody requestBody) {
        requestBody.getClass();
        return create(null, requestBody);
    }

    public final MultipartBody$Part createFormData(String str, String str2) {
        str.getClass();
        str2.getClass();
        return createFormData(str, null, RequestBody$Companion.create$default(RequestBody.Companion, str2, (MediaType) null, 1, (Object) null));
    }
}
