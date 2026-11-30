package com.bluetrum.devicemanager.cmd;

import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class Request implements Command {
    public final byte a;
    public int b = Http2CodecUtil.DEFAULT_MAX_QUEUED_CONTROL_FRAMES;

    public Request(byte b) {
        this.a = b;
    }

    public byte getCommand() {
        return this.a;
    }

    public byte getCommandType() {
        return (byte) 1;
    }

    public int getTimeout() {
        return this.b;
    }

    public void setTimeout(int i) {
        this.b = i;
    }

    public boolean withResponse() {
        return true;
    }
}
