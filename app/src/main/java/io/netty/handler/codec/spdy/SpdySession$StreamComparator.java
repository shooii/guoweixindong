package io.netty.handler.codec.spdy;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SpdySession$StreamComparator implements Comparator<Integer> {
    final /* synthetic */ SpdySession this$0;

    public SpdySession$StreamComparator(SpdySession spdySession) {
        this.this$0 = spdySession;
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(Integer num, Integer num2) {
        int priority = ((SpdySession$StreamState) SpdySession.access$000(this.this$0).get(num)).getPriority() - ((SpdySession$StreamState) SpdySession.access$000(this.this$0).get(num2)).getPriority();
        return priority != 0 ? priority : num.intValue() - num2.intValue();
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Integer num, Integer num2) {
        return compare2(num, num2);
    }
}
