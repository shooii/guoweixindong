package io.netty.handler.codec.http;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CombinedHttpHeaders$CombinedHttpHeadersImpl$2 implements CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<CharSequence> {
    final /* synthetic */ CombinedHttpHeaders$CombinedHttpHeadersImpl this$0;

    public CombinedHttpHeaders$CombinedHttpHeadersImpl$2(CombinedHttpHeaders$CombinedHttpHeadersImpl combinedHttpHeaders$CombinedHttpHeadersImpl) {
        this.this$0 = combinedHttpHeaders$CombinedHttpHeadersImpl;
    }

    @Override // io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper
    public /* bridge */ /* synthetic */ CharSequence escape(CharSequence charSequence, CharSequence charSequence2) {
        return escape2(charSequence, charSequence2);
    }

    /* JADX INFO: renamed from: escape, reason: avoid collision after fix types in other method */
    public CharSequence escape2(CharSequence charSequence, CharSequence charSequence2) {
        return StringUtil.escapeCsv(charSequence2, true);
    }
}
