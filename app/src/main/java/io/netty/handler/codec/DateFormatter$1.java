package io.netty.handler.codec;

import io.netty.util.concurrent.FastThreadLocal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DateFormatter$1 extends FastThreadLocal<DateFormatter> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.util.concurrent.FastThreadLocal
    public DateFormatter initialValue() {
        return new DateFormatter(null);
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public /* bridge */ /* synthetic */ DateFormatter initialValue() throws Exception {
        return initialValue();
    }
}
