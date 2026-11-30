package io.netty.handler.codec.compression;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class EncoderUtil {
    private static final int THREAD_POOL_DELAY_SECONDS = 10;

    private EncoderUtil() {
    }

    public static void closeAfterFinishEncode(ChannelHandlerContext channelHandlerContext, ChannelFuture channelFuture, ChannelPromise channelPromise) {
        if (channelFuture.isDone()) {
            channelHandlerContext.close(channelPromise);
        } else {
            channelFuture.addListener(new EncoderUtil$2(channelHandlerContext.executor().schedule((Runnable) new EncoderUtil$1(channelHandlerContext, channelPromise), 10L, TimeUnit.SECONDS), channelPromise, channelHandlerContext));
        }
    }
}
