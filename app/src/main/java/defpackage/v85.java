package defpackage;

import com.tencent.trtc.TRTCCloudDef;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v85 {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final v85[] f = b();
    public final int a;
    public final int[] b;
    public final v85$b[] c;
    public final int d;

    public v85(int i, int[] iArr, v85$b... v85_bArr) {
        this.a = i;
        this.b = iArr;
        this.c = v85_bArr;
        int iB = v85_bArr[0].b();
        int iA = 0;
        for (v85$a v85_a : v85_bArr[0].a()) {
            iA += v85_a.a() * (v85_a.b() + iB);
        }
        this.d = iA;
    }

    public static v85[] b() {
        return new v85[]{new v85(1, new int[0], new v85$b(7, new v85$a(1, 19)), new v85$b(10, new v85$a(1, 16)), new v85$b(13, new v85$a(1, 13)), new v85$b(17, new v85$a(1, 9))), new v85(2, new int[]{6, 18}, new v85$b(10, new v85$a(1, 34)), new v85$b(16, new v85$a(1, 28)), new v85$b(22, new v85$a(1, 22)), new v85$b(28, new v85$a(1, 16))), new v85(3, new int[]{6, 22}, new v85$b(15, new v85$a(1, 55)), new v85$b(26, new v85$a(1, 44)), new v85$b(18, new v85$a(2, 17)), new v85$b(22, new v85$a(2, 13))), new v85(4, new int[]{6, 26}, new v85$b(20, new v85$a(1, 80)), new v85$b(18, new v85$a(2, 32)), new v85$b(26, new v85$a(2, 24)), new v85$b(16, new v85$a(4, 9))), new v85(5, new int[]{6, 30}, new v85$b(26, new v85$a(1, TRTCCloudDef.TRTC_VIDEO_RESOLUTION_640_360)), new v85$b(24, new v85$a(2, 43)), new v85$b(18, new v85$a(2, 15), new v85$a(2, 16)), new v85$b(22, new v85$a(2, 11), new v85$a(2, 12))), new v85(6, new int[]{6, 34}, new v85$b(18, new v85$a(2, 68)), new v85$b(16, new v85$a(4, 27)), new v85$b(24, new v85$a(4, 19)), new v85$b(28, new v85$a(4, 15))), new v85(7, new int[]{6, 22, 38}, new v85$b(20, new v85$a(2, 78)), new v85$b(18, new v85$a(4, 31)), new v85$b(18, new v85$a(2, 14), new v85$a(4, 15)), new v85$b(26, new v85$a(4, 13), new v85$a(1, 14))), new v85(8, new int[]{6, 24, 42}, new v85$b(24, new v85$a(2, 97)), new v85$b(22, new v85$a(2, 38), new v85$a(2, 39)), new v85$b(22, new v85$a(4, 18), new v85$a(2, 19)), new v85$b(26, new v85$a(4, 14), new v85$a(2, 15))), new v85(9, new int[]{6, 26, 46}, new v85$b(30, new v85$a(2, 116)), new v85$b(22, new v85$a(3, 36), new v85$a(2, 37)), new v85$b(20, new v85$a(4, 16), new v85$a(4, 17)), new v85$b(24, new v85$a(4, 12), new v85$a(4, 13))), new v85(10, new int[]{6, 28, 50}, new v85$b(18, new v85$a(2, 68), new v85$a(2, 69)), new v85$b(26, new v85$a(4, 43), new v85$a(1, 44)), new v85$b(24, new v85$a(6, 19), new v85$a(2, 20)), new v85$b(28, new v85$a(6, 15), new v85$a(2, 16))), new v85(11, new int[]{6, 30, 54}, new v85$b(20, new v85$a(4, 81)), new v85$b(30, new v85$a(1, 50), new v85$a(4, 51)), new v85$b(28, new v85$a(4, 22), new v85$a(4, 23)), new v85$b(24, new v85$a(3, 12), new v85$a(8, 13))), new v85(12, new int[]{6, 32, 58}, new v85$b(24, new v85$a(2, 92), new v85$a(2, 93)), new v85$b(22, new v85$a(6, 36), new v85$a(2, 37)), new v85$b(26, new v85$a(4, 20), new v85$a(6, 21)), new v85$b(28, new v85$a(7, 14), new v85$a(4, 15))), new v85(13, new int[]{6, 34, 62}, new v85$b(26, new v85$a(4, 107)), new v85$b(22, new v85$a(8, 37), new v85$a(1, 38)), new v85$b(24, new v85$a(8, 20), new v85$a(4, 21)), new v85$b(22, new v85$a(12, 11), new v85$a(4, 12))), new v85(14, new int[]{6, 26, 46, 66}, new v85$b(30, new v85$a(3, 115), new v85$a(1, 116)), new v85$b(24, new v85$a(4, 40), new v85$a(5, 41)), new v85$b(20, new v85$a(11, 16), new v85$a(5, 17)), new v85$b(24, new v85$a(11, 12), new v85$a(5, 13))), new v85(15, new int[]{6, 26, 48, 70}, new v85$b(22, new v85$a(5, 87), new v85$a(1, 88)), new v85$b(24, new v85$a(5, 41), new v85$a(5, 42)), new v85$b(30, new v85$a(5, 24), new v85$a(7, 25)), new v85$b(24, new v85$a(11, 12), new v85$a(7, 13))), new v85(16, new int[]{6, 26, 50, 74}, new v85$b(24, new v85$a(5, 98), new v85$a(1, 99)), new v85$b(28, new v85$a(7, 45), new v85$a(3, 46)), new v85$b(24, new v85$a(15, 19), new v85$a(2, 20)), new v85$b(30, new v85$a(3, 15), new v85$a(13, 16))), new v85(17, new int[]{6, 30, 54, 78}, new v85$b(28, new v85$a(1, 107), new v85$a(5, TRTCCloudDef.TRTC_VIDEO_RESOLUTION_640_360)), new v85$b(28, new v85$a(10, 46), new v85$a(1, 47)), new v85$b(28, new v85$a(1, 22), new v85$a(15, 23)), new v85$b(28, new v85$a(2, 14), new v85$a(17, 15))), new v85(18, new int[]{6, 30, 56, 82}, new v85$b(30, new v85$a(5, UMErrorCode.E_UM_BE_NOT_MAINPROCESS), new v85$a(1, UMErrorCode.E_UM_BE_EMPTY_URL_PATH)), new v85$b(26, new v85$a(9, 43), new v85$a(4, 44)), new v85$b(28, new v85$a(17, 22), new v85$a(1, 23)), new v85$b(28, new v85$a(2, 14), new v85$a(19, 15))), new v85(19, new int[]{6, 30, 58, 86}, new v85$b(28, new v85$a(3, UMErrorCode.E_UM_BE_RAW_OVERSIZE), new v85$a(4, 114)), new v85$b(26, new v85$a(3, 44), new v85$a(11, 45)), new v85$b(26, new v85$a(17, 21), new v85$a(4, 22)), new v85$b(26, new v85$a(9, 13), new v85$a(16, 14))), new v85(20, new int[]{6, 34, 62, 90}, new v85$b(28, new v85$a(3, 107), new v85$a(5, TRTCCloudDef.TRTC_VIDEO_RESOLUTION_640_360)), new v85$b(26, new v85$a(3, 41), new v85$a(13, 42)), new v85$b(30, new v85$a(15, 24), new v85$a(5, 25)), new v85$b(28, new v85$a(15, 15), new v85$a(10, 16))), new v85(21, new int[]{6, 28, 50, 72, 94}, new v85$b(28, new v85$a(4, 116), new v85$a(4, 117)), new v85$b(26, new v85$a(17, 42)), new v85$b(28, new v85$a(17, 22), new v85$a(6, 23)), new v85$b(30, new v85$a(19, 16), new v85$a(6, 17))), new v85(22, new int[]{6, 26, 50, 74, 98}, new v85$b(28, new v85$a(2, UMErrorCode.E_UM_BE_CREATE_FAILED), new v85$a(7, 112)), new v85$b(28, new v85$a(17, 46)), new v85$b(30, new v85$a(7, 24), new v85$a(16, 25)), new v85$b(24, new v85$a(34, 13))), new v85(23, new int[]{6, 30, 54, 78, 102}, new v85$b(30, new v85$a(4, UMErrorCode.E_UM_BE_EMPTY_URL_PATH), new v85$a(5, UMErrorCode.E_UM_BE_ERROR_WORK_MODE)), new v85$b(28, new v85$a(4, 47), new v85$a(14, 48)), new v85$b(30, new v85$a(11, 24), new v85$a(14, 25)), new v85$b(30, new v85$a(16, 15), new v85$a(14, 16))), new v85(24, new int[]{6, 28, 54, 80, 106}, new v85$b(30, new v85$a(6, 117), new v85$a(4, 118)), new v85$b(28, new v85$a(6, 45), new v85$a(14, 46)), new v85$b(30, new v85$a(11, 24), new v85$a(16, 25)), new v85$b(30, new v85$a(30, 16), new v85$a(2, 17))), new v85(25, new int[]{6, 32, 58, 84, 110}, new v85$b(26, new v85$a(8, 106), new v85$a(4, 107)), new v85$b(28, new v85$a(8, 47), new v85$a(13, 48)), new v85$b(30, new v85$a(7, 24), new v85$a(22, 25)), new v85$b(30, new v85$a(22, 15), new v85$a(13, 16))), new v85(26, new int[]{6, 30, 58, 86, 114}, new v85$b(28, new v85$a(10, 114), new v85$a(2, 115)), new v85$b(28, new v85$a(19, 46), new v85$a(4, 47)), new v85$b(28, new v85$a(28, 22), new v85$a(6, 23)), new v85$b(30, new v85$a(33, 16), new v85$a(4, 17))), new v85(27, new int[]{6, 34, 62, 90, 118}, new v85$b(30, new v85$a(8, UMErrorCode.E_UM_BE_ERROR_WORK_MODE), new v85$a(4, 123)), new v85$b(28, new v85$a(22, 45), new v85$a(3, 46)), new v85$b(30, new v85$a(8, 23), new v85$a(26, 24)), new v85$b(30, new v85$a(12, 15), new v85$a(28, 16))), new v85(28, new int[]{6, 26, 50, 74, 98, UMErrorCode.E_UM_BE_ERROR_WORK_MODE}, new v85$b(30, new v85$a(3, 117), new v85$a(10, 118)), new v85$b(28, new v85$a(3, 45), new v85$a(23, 46)), new v85$b(30, new v85$a(4, 24), new v85$a(31, 25)), new v85$b(30, new v85$a(11, 15), new v85$a(31, 16))), new v85(29, new int[]{6, 30, 54, 78, 102, 126}, new v85$b(30, new v85$a(7, 116), new v85$a(7, 117)), new v85$b(28, new v85$a(21, 45), new v85$a(7, 46)), new v85$b(30, new v85$a(1, 23), new v85$a(37, 24)), new v85$b(30, new v85$a(19, 15), new v85$a(26, 16))), new v85(30, new int[]{6, 26, 52, 78, 104, 130}, new v85$b(30, new v85$a(5, 115), new v85$a(10, 116)), new v85$b(28, new v85$a(19, 47), new v85$a(10, 48)), new v85$b(30, new v85$a(15, 24), new v85$a(25, 25)), new v85$b(30, new v85$a(23, 15), new v85$a(25, 16))), new v85(31, new int[]{6, 30, 56, 82, TRTCCloudDef.TRTC_VIDEO_RESOLUTION_640_360, 134}, new v85$b(30, new v85$a(13, 115), new v85$a(3, 116)), new v85$b(28, new v85$a(2, 46), new v85$a(29, 47)), new v85$b(30, new v85$a(42, 24), new v85$a(1, 25)), new v85$b(30, new v85$a(23, 15), new v85$a(28, 16))), new v85(32, new int[]{6, 34, 60, 86, 112, 138}, new v85$b(30, new v85$a(17, 115)), new v85$b(28, new v85$a(10, 46), new v85$a(23, 47)), new v85$b(30, new v85$a(10, 24), new v85$a(35, 25)), new v85$b(30, new v85$a(19, 15), new v85$a(35, 16))), new v85(33, new int[]{6, 30, 58, 86, 114, 142}, new v85$b(30, new v85$a(17, 115), new v85$a(1, 116)), new v85$b(28, new v85$a(14, 46), new v85$a(21, 47)), new v85$b(30, new v85$a(29, 24), new v85$a(19, 25)), new v85$b(30, new v85$a(11, 15), new v85$a(46, 16))), new v85(34, new int[]{6, 34, 62, 90, 118, 146}, new v85$b(30, new v85$a(13, 115), new v85$a(6, 116)), new v85$b(28, new v85$a(14, 46), new v85$a(23, 47)), new v85$b(30, new v85$a(44, 24), new v85$a(7, 25)), new v85$b(30, new v85$a(59, 16), new v85$a(1, 17))), new v85(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new v85$b(30, new v85$a(12, UMErrorCode.E_UM_BE_EMPTY_URL_PATH), new v85$a(7, UMErrorCode.E_UM_BE_ERROR_WORK_MODE)), new v85$b(28, new v85$a(12, 47), new v85$a(26, 48)), new v85$b(30, new v85$a(39, 24), new v85$a(14, 25)), new v85$b(30, new v85$a(22, 15), new v85$a(41, 16))), new v85(36, new int[]{6, 24, 50, 76, 102, bc.d, 154}, new v85$b(30, new v85$a(6, UMErrorCode.E_UM_BE_EMPTY_URL_PATH), new v85$a(14, UMErrorCode.E_UM_BE_ERROR_WORK_MODE)), new v85$b(28, new v85$a(6, 47), new v85$a(34, 48)), new v85$b(30, new v85$a(46, 24), new v85$a(10, 25)), new v85$b(30, new v85$a(2, 15), new v85$a(64, 16))), new v85(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new v85$b(30, new v85$a(17, UMErrorCode.E_UM_BE_ERROR_WORK_MODE), new v85$a(4, 123)), new v85$b(28, new v85$a(29, 46), new v85$a(14, 47)), new v85$b(30, new v85$a(49, 24), new v85$a(10, 25)), new v85$b(30, new v85$a(24, 15), new v85$a(46, 16))), new v85(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new v85$b(30, new v85$a(4, UMErrorCode.E_UM_BE_ERROR_WORK_MODE), new v85$a(18, 123)), new v85$b(28, new v85$a(13, 46), new v85$a(32, 47)), new v85$b(30, new v85$a(48, 24), new v85$a(14, 25)), new v85$b(30, new v85$a(42, 15), new v85$a(32, 16))), new v85(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new v85$b(30, new v85$a(20, 117), new v85$a(4, 118)), new v85$b(28, new v85$a(40, 47), new v85$a(7, 48)), new v85$b(30, new v85$a(43, 24), new v85$a(22, 25)), new v85$b(30, new v85$a(10, 15), new v85$a(67, 16))), new v85(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new v85$b(30, new v85$a(19, 118), new v85$a(6, 119)), new v85$b(28, new v85$a(18, 47), new v85$a(31, 48)), new v85$b(30, new v85$a(34, 24), new v85$a(34, 25)), new v85$b(30, new v85$a(20, 15), new v85$a(61, 16)))};
    }

    public static v85 c(int i) {
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = e;
            if (i3 >= iArr.length) {
                if (i2 <= 3) {
                    return i(i4);
                }
                return null;
            }
            int i5 = iArr[i3];
            if (i5 == i) {
                return i(i3 + 7);
            }
            int iE = cs1.e(i, i5);
            if (iE < i2) {
                i4 = i3 + 7;
                i2 = iE;
            }
            i3++;
        }
    }

    public static v85 g(int i) throws as1 {
        if (i % 4 != 1) {
            throw as1.getFormatInstance();
        }
        try {
            return i((i - 17) / 4);
        } catch (IllegalArgumentException unused) {
            throw as1.getFormatInstance();
        }
    }

    public static v85 i(int i) {
        if (i > 0 && i <= 40) {
            return f[i - 1];
        }
        ce4.a();
        return null;
    }

    public mq a() {
        int iE = e();
        mq mqVar = new mq(iE);
        mqVar.m(0, 0, 9, 9);
        int i = iE - 8;
        mqVar.m(i, 0, 8, 9);
        mqVar.m(0, i, 9, 8);
        int length = this.b.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.b[i2] - 2;
            for (int i4 = 0; i4 < length; i4++) {
                if ((i2 != 0 || (i4 != 0 && i4 != length - 1)) && (i2 != length - 1 || i4 != 0)) {
                    mqVar.m(this.b[i4] - 2, i3, 5, 5);
                }
            }
        }
        int i5 = iE - 17;
        mqVar.m(6, 9, 1, i5);
        mqVar.m(9, 6, i5, 1);
        if (this.a > 6) {
            int i6 = iE - 11;
            mqVar.m(i6, 0, 3, 6);
            mqVar.m(0, i6, 6, 3);
        }
        return mqVar;
    }

    public int[] d() {
        return this.b;
    }

    public int e() {
        return (this.a * 4) + 17;
    }

    public v85$b f(b91 b91Var) {
        return this.c[b91Var.ordinal()];
    }

    public int h() {
        return this.d;
    }

    public int j() {
        return this.a;
    }

    public String toString() {
        return String.valueOf(this.a);
    }
}
