package okhttp3;

import defpackage.nc2;
import defpackage.ra0;
import defpackage.ts0;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.Util;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MultipartBody$Builder {
    private final ByteString boundary;
    private final List<MultipartBody$Part> parts;
    private MediaType type;

    public MultipartBody$Builder(String str) {
        str.getClass();
        this.boundary = ByteString.Companion.encodeUtf8(str);
        this.type = MultipartBody.MIXED;
        this.parts = new ArrayList();
    }

    public final MultipartBody$Builder addFormDataPart(String str, String str2) {
        str.getClass();
        str2.getClass();
        addPart(MultipartBody$Part.Companion.createFormData(str, str2));
        return this;
    }

    public final MultipartBody$Builder addPart(RequestBody requestBody) {
        requestBody.getClass();
        addPart(MultipartBody$Part.Companion.create(requestBody));
        return this;
    }

    public final MultipartBody build() {
        if (!this.parts.isEmpty()) {
            return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
        }
        uk5.a("Multipart body must have at least one part.");
        return null;
    }

    public final MultipartBody$Builder setType(MediaType mediaType) {
        mediaType.getClass();
        if (nc2.a(mediaType.type(), "multipart")) {
            this.type = mediaType;
            return this;
        }
        ra0.a("multipart != ", mediaType);
        return null;
    }

    public final MultipartBody$Builder addPart(Headers headers, RequestBody requestBody) {
        requestBody.getClass();
        addPart(MultipartBody$Part.Companion.create(headers, requestBody));
        return this;
    }

    public final MultipartBody$Builder addPart(MultipartBody$Part multipartBody$Part) {
        multipartBody$Part.getClass();
        this.parts.add(multipartBody$Part);
        return this;
    }

    public final MultipartBody$Builder addFormDataPart(String str, String str2, RequestBody requestBody) {
        str.getClass();
        requestBody.getClass();
        addPart(MultipartBody$Part.Companion.createFormData(str, str2, requestBody));
        return this;
    }

    public MultipartBody$Builder() {
        this(null, 1, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultipartBody$Builder(String str, int i, ts0 ts0Var) {
        if ((i & 1) != 0) {
            str = UUID.randomUUID().toString();
            str.getClass();
        }
        this(str);
    }
}
