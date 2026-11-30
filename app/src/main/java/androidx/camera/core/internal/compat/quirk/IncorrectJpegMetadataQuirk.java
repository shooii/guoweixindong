package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.c;
import com.bluetrum.devicemanager.cmd.Command;
import defpackage.tz3;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class IncorrectJpegMetadataQuirk implements tz3 {
    public static final Set a = new HashSet(Arrays.asList("A24", "BEYOND0", "BEYOND2"));

    public static boolean f() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && a.contains(Build.DEVICE.toUpperCase(Locale.US));
    }

    public static boolean h() {
        return f();
    }

    public final boolean d(byte[] bArr) {
        byte b;
        int i = 2;
        while (i + 4 <= bArr.length && (b = bArr[i]) == -1) {
            if (b == -1 && bArr[i + 1] == -38) {
                return true;
            }
            i += (((bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArr[i + 3] & Command.INFO_MAX_PACKET_SIZE)) + 2;
        }
        return false;
    }

    public final int e(byte[] bArr) {
        int i = 2;
        while (true) {
            int i2 = i + 1;
            if (i2 > bArr.length) {
                return -1;
            }
            if (bArr[i] == -1 && bArr[i2] == -40) {
                return i;
            }
            i = i2;
        }
    }

    public byte[] g(c cVar) {
        int iE = 0;
        ByteBuffer buffer = cVar.C()[0].getBuffer();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.rewind();
        buffer.get(bArr);
        return (d(bArr) || (iE = e(bArr)) != -1) ? Arrays.copyOfRange(bArr, iE, buffer.limit()) : bArr;
    }
}
