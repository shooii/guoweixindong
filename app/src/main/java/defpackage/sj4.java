package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sj4 {
    public final op3 a = new op3(8);
    public int b;

    public final long a(od1 od1Var) {
        int i = 0;
        od1Var.o(this.a.f(), 0, 1);
        int i2 = this.a.f()[0] & Command.INFO_MAX_PACKET_SIZE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        od1Var.o(this.a.f(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.a.f()[i] & Command.INFO_MAX_PACKET_SIZE) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }

    public boolean b(od1 od1Var) {
        long jC = od1Var.c();
        long j = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (jC != -1 && jC <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j = jC;
        }
        int i = (int) j;
        od1Var.o(this.a.f(), 0, 4);
        long jS = this.a.S();
        this.b = 4;
        while (jS != 440786851) {
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 == i) {
                return false;
            }
            od1Var.o(this.a.f(), 0, 1);
            jS = ((jS << 8) & (-256)) | ((long) (this.a.f()[0] & Command.INFO_MAX_PACKET_SIZE));
        }
        long jA = a(od1Var);
        long j2 = this.b;
        if (jA != Long.MIN_VALUE && (jC == -1 || j2 + jA < jC)) {
            while (true) {
                int i3 = this.b;
                long j3 = j2 + jA;
                if (i3 < j3) {
                    if (a(od1Var) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jA2 = a(od1Var);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        return false;
                    }
                    if (jA2 != 0) {
                        int i4 = (int) jA2;
                        od1Var.k(i4);
                        this.b += i4;
                    }
                } else if (i3 == j3) {
                    return true;
                }
            }
        }
        return false;
    }
}
