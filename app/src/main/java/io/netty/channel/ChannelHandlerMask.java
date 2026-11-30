package io.netty.channel;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.security.AccessController;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class ChannelHandlerMask {
    private static final int MASK_ALL_INBOUND = 511;
    private static final int MASK_ALL_OUTBOUND = 130561;
    static final int MASK_BIND = 512;
    static final int MASK_CHANNEL_ACTIVE = 8;
    static final int MASK_CHANNEL_INACTIVE = 16;
    static final int MASK_CHANNEL_READ = 32;
    static final int MASK_CHANNEL_READ_COMPLETE = 64;
    static final int MASK_CHANNEL_REGISTERED = 2;
    static final int MASK_CHANNEL_UNREGISTERED = 4;
    static final int MASK_CHANNEL_WRITABILITY_CHANGED = 256;
    static final int MASK_CLOSE = 4096;
    static final int MASK_CONNECT = 1024;
    static final int MASK_DEREGISTER = 8192;
    static final int MASK_DISCONNECT = 2048;
    static final int MASK_EXCEPTION_CAUGHT = 1;
    static final int MASK_FLUSH = 65536;
    static final int MASK_ONLY_INBOUND = 510;
    static final int MASK_ONLY_OUTBOUND = 130560;
    static final int MASK_READ = 16384;
    static final int MASK_USER_EVENT_TRIGGERED = 128;
    static final int MASK_WRITE = 32768;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(ChannelHandlerMask.class);
    private static final FastThreadLocal<Map<Class<? extends ChannelHandler>, Integer>> MASKS = new ChannelHandlerMask$1();

    private ChannelHandlerMask() {
    }

    public static /* synthetic */ InternalLogger access$000() {
        return logger;
    }

    private static boolean isSkippable(Class<?> cls, String str, Class<?>... clsArr) throws Exception {
        return ((Boolean) AccessController.doPrivileged(new ChannelHandlerMask$2(cls, str, clsArr))).booleanValue();
    }

    public static int mask(Class<? extends ChannelHandler> cls) {
        Map map = (Map) MASKS.get();
        Integer numValueOf = (Integer) map.get(cls);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(mask0(cls));
            map.put(cls, numValueOf);
        }
        return numValueOf.intValue();
    }

    private static int mask0(Class<? extends ChannelHandler> cls) {
        int i = 1;
        try {
            if (ChannelInboundHandler.class.isAssignableFrom(cls)) {
                i = MASK_ALL_INBOUND;
                if (isSkippable(cls, "channelRegistered", ChannelHandlerContext.class)) {
                    i = 509;
                }
                if (isSkippable(cls, "channelUnregistered", ChannelHandlerContext.class)) {
                    i &= -5;
                }
                if (isSkippable(cls, "channelActive", ChannelHandlerContext.class)) {
                    i &= -9;
                }
                if (isSkippable(cls, "channelInactive", ChannelHandlerContext.class)) {
                    i &= -17;
                }
                if (isSkippable(cls, "channelRead", ChannelHandlerContext.class, Object.class)) {
                    i &= -33;
                }
                if (isSkippable(cls, "channelReadComplete", ChannelHandlerContext.class)) {
                    i &= -65;
                }
                if (isSkippable(cls, "channelWritabilityChanged", ChannelHandlerContext.class)) {
                    i &= -257;
                }
                if (isSkippable(cls, "userEventTriggered", ChannelHandlerContext.class, Object.class)) {
                    i &= -129;
                }
            }
            if (ChannelOutboundHandler.class.isAssignableFrom(cls)) {
                i |= MASK_ALL_OUTBOUND;
                if (isSkippable(cls, "bind", ChannelHandlerContext.class, SocketAddress.class, ChannelPromise.class)) {
                    i &= -513;
                }
                if (isSkippable(cls, "connect", ChannelHandlerContext.class, SocketAddress.class, SocketAddress.class, ChannelPromise.class)) {
                    i &= -1025;
                }
                if (isSkippable(cls, "disconnect", ChannelHandlerContext.class, ChannelPromise.class)) {
                    i &= -2049;
                }
                if (isSkippable(cls, "close", ChannelHandlerContext.class, ChannelPromise.class)) {
                    i &= -4097;
                }
                if (isSkippable(cls, "deregister", ChannelHandlerContext.class, ChannelPromise.class)) {
                    i &= -8193;
                }
                if (isSkippable(cls, "read", ChannelHandlerContext.class)) {
                    i &= -16385;
                }
                if (isSkippable(cls, "write", ChannelHandlerContext.class, Object.class, ChannelPromise.class)) {
                    i &= -32769;
                }
                if (isSkippable(cls, "flush", ChannelHandlerContext.class)) {
                    i &= -65537;
                }
            }
            return isSkippable(cls, "exceptionCaught", ChannelHandlerContext.class, Throwable.class) ? i & (-2) : i;
        } catch (Exception e) {
            PlatformDependent.throwException(e);
            return i;
        }
    }
}
