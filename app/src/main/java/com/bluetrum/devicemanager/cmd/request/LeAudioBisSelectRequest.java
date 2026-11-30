package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class LeAudioBisSelectRequest extends Request {
    public final int c;
    public final boolean d;

    public LeAudioBisSelectRequest(int i, boolean z) {
        super(Command.COMMAND_LE_AUDIO_BIS_SELECT);
        this.c = i;
        this.d = z;
    }

    public byte[] getPayload() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(5).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(this.d ? (byte) 1 : (byte) 0);
        byteBufferOrder.putInt(this.c);
        return byteBufferOrder.array();
    }
}
