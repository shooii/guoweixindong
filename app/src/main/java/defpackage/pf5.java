package defpackage;

import android.util.Pair;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class pf5 {
    public static final byte[] a = {0, 0, 0, 0, Command.INFO_FW_CHECKSUM, 0, -128, 0, 0, -86, 0, Command.COMMAND_LE_AUDIO_BIS_SELECT, -101, 113};
    public static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(od1 od1Var) {
        op3 op3Var = new op3(8);
        int i = pf5$a.a(od1Var, op3Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        od1Var.o(op3Var.f(), 0, 4);
        op3Var.f0(0);
        int iZ = op3Var.z();
        if (iZ == 1463899717) {
            return true;
        }
        nn2.c("WavHeaderReader", "Unsupported form type: " + iZ);
        return false;
    }

    public static of5 b(od1 od1Var) throws rp3 {
        byte[] bArr;
        op3 op3Var = new op3(16);
        pf5$a pf5_aD = d(1718449184, od1Var, op3Var);
        fw3.s(pf5_aD.b >= 16);
        od1Var.o(op3Var.f(), 0, 16);
        op3Var.f0(0);
        int I = op3Var.I();
        int I2 = op3Var.I();
        int iH = op3Var.H();
        int iH2 = op3Var.H();
        int I3 = op3Var.I();
        int I4 = op3Var.I();
        int i = ((int) pf5_aD.b) - 16;
        if (i > 0) {
            bArr = new byte[i];
            od1Var.o(bArr, 0, i);
            if (I == 65534 && i == 24) {
                op3 op3Var2 = new op3(bArr);
                op3Var2.I();
                int I5 = op3Var2.I();
                if (I5 != 0 && I5 != I4) {
                    throw rp3.createForUnsupportedContainerFeature("validBits ( " + I5 + ")  != bitsPerSample( " + I4 + ") are not supported");
                }
                int iH3 = op3Var2.H();
                if ((iH3 >> 18) != 0) {
                    throw rp3.createForUnsupportedContainerFeature("invalid channel mask " + iH3);
                }
                if (iH3 != 0 && Integer.bitCount(iH3) != I2) {
                    throw rp3.createForUnsupportedContainerFeature("invalid number of channels (" + Integer.bitCount(iH3) + ") in channel mask " + iH3);
                }
                I = op3Var2.I();
                byte[] bArr2 = new byte[14];
                op3Var2.u(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, a) && !Arrays.equals(bArr2, b)) {
                    throw rp3.createForUnsupportedContainerFeature("invalid wav format extension guid");
                }
            }
        } else {
            bArr = f85.f;
        }
        byte[] bArr3 = bArr;
        int i2 = I;
        od1Var.m((int) (od1Var.j() - od1Var.getPosition()));
        return new of5(i2, I2, iH, iH2, I3, I4, bArr3);
    }

    public static long c(od1 od1Var) {
        op3 op3Var = new op3(8);
        pf5$a pf5_aA = pf5$a.a(od1Var, op3Var);
        if (pf5_aA.a != 1685272116) {
            od1Var.g();
            return -1L;
        }
        od1Var.k(8);
        op3Var.f0(0);
        od1Var.o(op3Var.f(), 0, 8);
        long jE = op3Var.E();
        od1Var.m(((int) pf5_aA.b) + 8);
        return jE;
    }

    public static pf5$a d(int i, od1 od1Var, op3 op3Var) throws rp3 {
        pf5$a pf5_aA = pf5$a.a(od1Var, op3Var);
        while (pf5_aA.a != i) {
            nn2.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + pf5_aA.a);
            long j = pf5_aA.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw rp3.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + pf5_aA.a);
            }
            od1Var.m((int) j2);
            pf5_aA = pf5$a.a(od1Var, op3Var);
        }
        return pf5_aA;
    }

    public static Pair e(od1 od1Var) throws rp3 {
        od1Var.g();
        pf5$a pf5_aD = d(1684108385, od1Var, new op3(8));
        od1Var.m(8);
        return Pair.create(Long.valueOf(od1Var.getPosition()), Long.valueOf(pf5_aD.b));
    }
}
