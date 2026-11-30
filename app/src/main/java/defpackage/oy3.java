package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class oy3 {
    public static final byte[] a = {Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_ANC, 0};
    public static final byte[] b = {Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, Command.COMMAND_ANC_GAIN, 0};
    public static final byte[] c = {Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 57, 0};
    public static final byte[] d = {Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC, 0};
    public static final byte[] e = {Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 0};
    public static final byte[] f = {Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, Command.COMMAND_TRANSPARENCY_GAIN, 0};
    public static final byte[] g = {Command.COMMAND_ANC_GAIN, Command.COMMAND_ANC_GAIN, 50, 0};

    public static String a(byte[] bArr) {
        return (Arrays.equals(bArr, e) || Arrays.equals(bArr, d)) ? ":" : "!";
    }
}
