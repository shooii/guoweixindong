package io.netty.handler.codec.http2;

import io.netty.channel.ChannelId;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class Http2StreamChannelId implements ChannelId {
    private static final long serialVersionUID = -6642338822166867585L;
    private final int id;
    private final ChannelId parentId;

    public Http2StreamChannelId(ChannelId channelId, int i) {
        this.parentId = channelId;
        this.id = i;
    }

    public String asLongText() {
        return this.parentId.asLongText() + '/' + this.id;
    }

    public String asShortText() {
        return this.parentId.asShortText() + '/' + this.id;
    }

    public int compareTo(ChannelId channelId) {
        boolean z = channelId instanceof Http2StreamChannelId;
        ChannelId channelId2 = this.parentId;
        if (!z) {
            return channelId2.compareTo(channelId);
        }
        Http2StreamChannelId http2StreamChannelId = (Http2StreamChannelId) channelId;
        int iCompareTo = channelId2.compareTo(http2StreamChannelId.parentId);
        return iCompareTo == 0 ? this.id - http2StreamChannelId.id : iCompareTo;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Http2StreamChannelId)) {
            return false;
        }
        Http2StreamChannelId http2StreamChannelId = (Http2StreamChannelId) obj;
        return this.id == http2StreamChannelId.id && this.parentId.equals(http2StreamChannelId.parentId);
    }

    public int hashCode() {
        return (this.id * 31) + this.parentId.hashCode();
    }

    public String toString() {
        return asShortText();
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((ChannelId) obj);
    }
}
