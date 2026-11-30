package io.netty.handler.codec.http2;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2Connection$ActiveStreams$2 implements DefaultHttp2Connection$Event {
    final /* synthetic */ DefaultHttp2Connection$ActiveStreams this$1;
    final /* synthetic */ Iterator val$itr;
    final /* synthetic */ DefaultHttp2Connection$DefaultStream val$stream;

    public DefaultHttp2Connection$ActiveStreams$2(DefaultHttp2Connection$ActiveStreams defaultHttp2Connection$ActiveStreams, DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream, Iterator it) {
        this.this$1 = defaultHttp2Connection$ActiveStreams;
        this.val$stream = defaultHttp2Connection$DefaultStream;
        this.val$itr = it;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2Connection$Event
    public void process() {
        this.this$1.removeFromActiveStreams(this.val$stream, this.val$itr);
    }
}
