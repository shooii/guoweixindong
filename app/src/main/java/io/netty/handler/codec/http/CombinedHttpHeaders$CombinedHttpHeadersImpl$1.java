package io.netty.handler.codec.http;

import defpackage.pt0;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CombinedHttpHeaders$CombinedHttpHeadersImpl$1 implements CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<Object> {
    final /* synthetic */ CombinedHttpHeaders$CombinedHttpHeadersImpl this$0;

    public CombinedHttpHeaders$CombinedHttpHeadersImpl$1(CombinedHttpHeaders$CombinedHttpHeadersImpl combinedHttpHeaders$CombinedHttpHeadersImpl) {
        this.this$0 = combinedHttpHeaders$CombinedHttpHeadersImpl;
    }

    @Override // io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper
    public CharSequence escape(CharSequence charSequence, Object obj) {
        try {
            return StringUtil.escapeCsv((CharSequence) CombinedHttpHeaders$CombinedHttpHeadersImpl.access$000(this.this$0).convertObject(obj), true);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert object value for header '", charSequence, e);
            return null;
        }
    }
}
