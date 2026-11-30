package io.netty.handler.codec.socksx.v4;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.socksx.SocksVersion;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Socks4ServerDecoder extends ReplayingDecoder<Socks4ServerDecoder$State> {
    private static final int MAX_FIELD_LENGTH = 255;
    private String dstAddr;
    private int dstPort;
    private Socks4CommandType type;
    private String userId;

    public Socks4ServerDecoder() {
        super(Socks4ServerDecoder$State.START);
        setSingleDecode(true);
    }

    private void fail(List<Object> list, Exception exc) {
        if (!(exc instanceof DecoderException)) {
            exc = new DecoderException(exc);
        }
        Socks4CommandType socks4CommandType = this.type;
        if (socks4CommandType == null) {
            socks4CommandType = Socks4CommandType.CONNECT;
        }
        String str = this.dstAddr;
        if (str == null) {
            str = "";
        }
        int i = this.dstPort;
        if (i == 0) {
            i = 65535;
        }
        String str2 = this.userId;
        DefaultSocks4CommandRequest defaultSocks4CommandRequest = new DefaultSocks4CommandRequest(socks4CommandType, str, i, str2 != null ? str2 : "");
        defaultSocks4CommandRequest.setDecoderResult(DecoderResult.failure(exc));
        list.add(defaultSocks4CommandRequest);
        checkpoint(Socks4ServerDecoder$State.FAILURE);
    }

    private static String readString(String str, ByteBuf byteBuf) {
        int iBytesBefore = byteBuf.bytesBefore(256, (byte) 0);
        if (iBytesBefore >= 0) {
            String string = byteBuf.readSlice(iBytesBefore).toString(CharsetUtil.US_ASCII);
            byteBuf.skipBytes(1);
            return string;
        }
        throw new DecoderException("field '" + str + "' longer than 255 chars");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b A[Catch: Exception -> 0x0029, TryCatch #0 {Exception -> 0x0029, blocks: (B:3:0x0002, B:14:0x0021, B:28:0x0095, B:30:0x009b, B:22:0x0064, B:24:0x006e, B:26:0x0078, B:27:0x0080, B:21:0x0057, B:18:0x002c, B:20:0x0038, B:32:0x00a3, B:33:0x00b4), top: B:36:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int iActualReadableBytes;
        try {
            int i = Socks4ServerDecoder$1.$SwitchMap$io$netty$handler$codec$socksx$v4$Socks4ServerDecoder$State[state().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return;
                            }
                            byteBuf.skipBytes(actualReadableBytes());
                            return;
                        }
                    }
                    iActualReadableBytes = actualReadableBytes();
                    if (iActualReadableBytes > 0) {
                        list.add(byteBuf.readRetainedSlice(iActualReadableBytes));
                    }
                }
                if (!"0.0.0.0".equals(this.dstAddr) && this.dstAddr.startsWith("0.0.0.")) {
                    this.dstAddr = readString("dstAddr", byteBuf);
                }
                list.add(new DefaultSocks4CommandRequest(this.type, this.dstAddr, this.dstPort, this.userId));
                checkpoint(Socks4ServerDecoder$State.SUCCESS);
                iActualReadableBytes = actualReadableBytes();
                if (iActualReadableBytes > 0) {
                    list.add(byteBuf.readRetainedSlice(iActualReadableBytes));
                }
            }
            short unsignedByte = byteBuf.readUnsignedByte();
            if (unsignedByte != SocksVersion.SOCKS4a.byteValue()) {
                throw new DecoderException("unsupported protocol version: " + ((int) unsignedByte));
            }
            this.type = Socks4CommandType.valueOf(byteBuf.readByte());
            this.dstPort = byteBuf.readUnsignedShort();
            this.dstAddr = NetUtil.intToIpAddress(byteBuf.readInt());
            checkpoint(Socks4ServerDecoder$State.READ_USERID);
            this.userId = readString("userid", byteBuf);
            checkpoint(Socks4ServerDecoder$State.READ_DOMAIN);
            if (!"0.0.0.0".equals(this.dstAddr)) {
                this.dstAddr = readString("dstAddr", byteBuf);
            }
            list.add(new DefaultSocks4CommandRequest(this.type, this.dstAddr, this.dstPort, this.userId));
            checkpoint(Socks4ServerDecoder$State.SUCCESS);
            iActualReadableBytes = actualReadableBytes();
            if (iActualReadableBytes > 0) {
                list.add(byteBuf.readRetainedSlice(iActualReadableBytes));
            }
        } catch (Exception e) {
            fail(list, e);
        }
    }
}
