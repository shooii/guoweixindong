package okhttp3;

import defpackage.ts0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class FormBody$Builder {
    private final Charset charset;
    private final List<String> names;
    private final List<String> values;

    public FormBody$Builder(Charset charset) {
        this.charset = charset;
        this.names = new ArrayList();
        this.values = new ArrayList();
    }

    public final FormBody$Builder add(String str, String str2) {
        str.getClass();
        str2.getClass();
        List<String> list = this.names;
        HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
        list.add(HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str, 0, 0, HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.charset, 91, null));
        this.values.add(HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str2, 0, 0, HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.charset, 91, null));
        return this;
    }

    public final FormBody$Builder addEncoded(String str, String str2) {
        str.getClass();
        str2.getClass();
        List<String> list = this.names;
        HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
        list.add(HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str, 0, 0, HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.charset, 83, null));
        this.values.add(HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str2, 0, 0, HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.charset, 83, null));
        return this;
    }

    public final FormBody build() {
        return new FormBody(this.names, this.values);
    }

    public FormBody$Builder() {
        this(null, 1, null);
    }

    public /* synthetic */ FormBody$Builder(Charset charset, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : charset);
    }
}
