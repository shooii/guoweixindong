package io.netty.handler.pcap;

import io.netty.util.internal.ObjectUtil;
import java.io.OutputStream;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PcapWriteHandler$Builder {
    private boolean captureZeroByte;
    private PcapWriteHandler$ChannelType channelType;
    private InetSocketAddress handlerAddr;
    private InetSocketAddress initiatorAddr;
    private boolean isServerPipeline;
    private boolean sharedOutputStream;
    private boolean writePcapGlobalHeader;

    private PcapWriteHandler$Builder() {
        this.writePcapGlobalHeader = true;
    }

    public static /* synthetic */ boolean access$000(PcapWriteHandler$Builder pcapWriteHandler$Builder) {
        return pcapWriteHandler$Builder.captureZeroByte;
    }

    public static /* synthetic */ boolean access$100(PcapWriteHandler$Builder pcapWriteHandler$Builder) {
        return pcapWriteHandler$Builder.sharedOutputStream;
    }

    public static /* synthetic */ boolean access$200(PcapWriteHandler$Builder pcapWriteHandler$Builder) {
        return pcapWriteHandler$Builder.writePcapGlobalHeader;
    }

    public static /* synthetic */ PcapWriteHandler$ChannelType access$300(PcapWriteHandler$Builder pcapWriteHandler$Builder) {
        return pcapWriteHandler$Builder.channelType;
    }

    public static /* synthetic */ InetSocketAddress access$400(PcapWriteHandler$Builder pcapWriteHandler$Builder) {
        return pcapWriteHandler$Builder.handlerAddr;
    }

    public static /* synthetic */ InetSocketAddress access$500(PcapWriteHandler$Builder pcapWriteHandler$Builder) {
        return pcapWriteHandler$Builder.initiatorAddr;
    }

    public static /* synthetic */ boolean access$600(PcapWriteHandler$Builder pcapWriteHandler$Builder) {
        return pcapWriteHandler$Builder.isServerPipeline;
    }

    public PcapWriteHandler build(OutputStream outputStream) {
        ObjectUtil.checkNotNull(outputStream, "outputStream");
        return new PcapWriteHandler(this, outputStream, (PcapWriteHandler$1) null);
    }

    public PcapWriteHandler$Builder captureZeroByte(boolean z) {
        this.captureZeroByte = z;
        return this;
    }

    public PcapWriteHandler$Builder forceTcpChannel(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, boolean z) {
        this.channelType = PcapWriteHandler$ChannelType.TCP;
        this.handlerAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress, "serverAddress");
        this.initiatorAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress2, "clientAddress");
        this.isServerPipeline = z;
        return this;
    }

    public PcapWriteHandler$Builder forceUdpChannel(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        this.channelType = PcapWriteHandler$ChannelType.UDP;
        this.handlerAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress2, "remoteAddress");
        this.initiatorAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress, "localAddress");
        return this;
    }

    public PcapWriteHandler$Builder sharedOutputStream(boolean z) {
        this.sharedOutputStream = z;
        return this;
    }

    public PcapWriteHandler$Builder writePcapGlobalHeader(boolean z) {
        this.writePcapGlobalHeader = z;
        return this;
    }

    public /* synthetic */ PcapWriteHandler$Builder(PcapWriteHandler$1 pcapWriteHandler$1) {
        this();
    }
}
