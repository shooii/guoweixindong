package io.netty.handler.codec.http2;

import io.netty.handler.codec.DefaultHeaders$HeaderEntry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2Headers$Http2HeaderEntry extends DefaultHeaders$HeaderEntry<CharSequence, CharSequence> {
    final /* synthetic */ DefaultHttp2Headers this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultHttp2Headers$Http2HeaderEntry(DefaultHttp2Headers defaultHttp2Headers, int i, CharSequence charSequence, CharSequence charSequence2, DefaultHeaders$HeaderEntry<CharSequence, CharSequence> defaultHeaders$HeaderEntry) {
        super(i, charSequence);
        this.this$0 = defaultHttp2Headers;
        this.value = charSequence2;
        this.next = defaultHeaders$HeaderEntry;
        if (Http2Headers$PseudoHeaderName.hasPseudoHeaderFormat(charSequence)) {
            this.after = DefaultHttp2Headers.access$100(defaultHttp2Headers);
            this.before = DefaultHttp2Headers.access$100(defaultHttp2Headers).before();
        } else {
            this.after = DefaultHttp2Headers.access$200(defaultHttp2Headers);
            this.before = DefaultHttp2Headers.access$300(defaultHttp2Headers).before();
            if (DefaultHttp2Headers.access$100(defaultHttp2Headers) == DefaultHttp2Headers.access$400(defaultHttp2Headers)) {
                DefaultHttp2Headers.access$102(defaultHttp2Headers, this);
            }
        }
        pointNeighborsToThis();
    }

    @Override // io.netty.handler.codec.DefaultHeaders$HeaderEntry
    public void remove() {
        if (this == DefaultHttp2Headers.access$100(this.this$0)) {
            DefaultHttp2Headers defaultHttp2Headers = this.this$0;
            DefaultHttp2Headers.access$102(defaultHttp2Headers, DefaultHttp2Headers.access$100(defaultHttp2Headers).after());
        }
        super.remove();
    }
}
