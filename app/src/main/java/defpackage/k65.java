package defpackage;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class k65 {
    public static byte a(long j) {
        fw3.i((j >> 8) == 0, "out of range: %s", j);
        return (byte) j;
    }

    public static int b(byte b) {
        return b & Command.INFO_MAX_PACKET_SIZE;
    }
}
