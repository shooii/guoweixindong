package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2ServerUpgradeCodec$1 extends Http2FrameAdapter {
    final /* synthetic */ Http2ServerUpgradeCodec this$0;
    final /* synthetic */ Http2Settings val$decodedSettings;

    public Http2ServerUpgradeCodec$1(Http2ServerUpgradeCodec http2ServerUpgradeCodec, Http2Settings http2Settings) {
        this.this$0 = http2ServerUpgradeCodec;
        this.val$decodedSettings = http2Settings;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameAdapter, io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) {
        this.val$decodedSettings.copyFrom(http2Settings);
    }
}
