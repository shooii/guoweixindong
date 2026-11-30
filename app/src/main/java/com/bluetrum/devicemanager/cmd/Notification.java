package com.bluetrum.devicemanager.cmd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Notification implements Command {
    public final byte a;
    public final byte b;
    public final byte[] c;

    public Notification(byte b, byte[] bArr) {
        this.a = b;
        this.b = (byte) 3;
        this.c = bArr;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte getCommand() {
        return this.a;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte getCommandType() {
        return this.b;
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return this.c;
    }

    public String toString() {
        return "Notification{command=" + ((int) this.a) + ", commandType=" + ((int) this.b) + ", commandData=" + Arrays.toString(this.c) + '}';
    }

    public Notification(byte b) {
        this(b, null);
    }
}
