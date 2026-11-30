package defpackage;

import android.util.Log;
import com.bluetrum.utils.BluetoothUtils;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tt0 implements ImageHeaderParser {
    public static final byte[] a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    public static boolean h(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    public static int k(tt0$b tt0_b) {
        ByteOrder byteOrder;
        short sA = tt0_b.a(6);
        if (sA == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (sA != 19789) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        tt0_b.e(byteOrder);
        int iB = tt0_b.b(10) + 6;
        short sA2 = tt0_b.a(iB);
        for (int i = 0; i < sA2; i++) {
            int iE = e(iB, i);
            if (tt0_b.a(iE) == 274) {
                short sA3 = tt0_b.a(iE + 2);
                if (sA3 < 1 || sA3 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int iB2 = tt0_b.b(iE + 4);
                    if (iB2 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i2 = iB2 + b[sA3];
                        if (i2 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i3 = iE + 8;
                            if (i3 < 0 || i3 > tt0_b.d()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i2 >= 0 && i2 + i3 <= tt0_b.d()) {
                                    return tt0_b.a(i3);
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(InputStream inputStream, od odVar) {
        return f(new tt0$d((InputStream) cw3.d(inputStream)), (od) cw3.d(odVar));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser$ImageType b(ByteBuffer byteBuffer) {
        return g(new tt0$a((ByteBuffer) cw3.d(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser$ImageType c(InputStream inputStream) {
        return g(new tt0$d((InputStream) cw3.d(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int d(ByteBuffer byteBuffer, od odVar) {
        return f(new tt0$a((ByteBuffer) cw3.d(byteBuffer)), (od) cw3.d(odVar));
    }

    public final int f(tt0$c tt0_c, od odVar) {
        try {
            if (!h(tt0_c.a())) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iJ = j(tt0_c);
            if (iJ == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) odVar.c(iJ, byte[].class);
            try {
                return l(tt0_c, bArr, iJ);
            } finally {
                odVar.put(bArr);
            }
        } catch (tt0$c$a unused) {
            return -1;
        }
    }

    public final ImageHeaderParser$ImageType g(tt0$c tt0_c) {
        try {
            int iA = tt0_c.a();
            if (iA == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iC = (iA << 8) | tt0_c.c();
            if (iC == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iC2 = (iC << 8) | tt0_c.c();
            if (iC2 == -1991225785) {
                tt0_c.skip(21L);
                try {
                    return tt0_c.c() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (tt0$c$a unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iC2 != 1380533830) {
                return m(tt0_c, iC2);
            }
            tt0_c.skip(4L);
            if (((tt0_c.a() << 16) | tt0_c.a()) != 1464156752) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iA2 = (tt0_c.a() << 16) | tt0_c.a();
            if ((iA2 & (-256)) != 1448097792) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i = iA2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
            if (i != 88) {
                if (i != 76) {
                    return ImageHeaderParser$ImageType.WEBP;
                }
                tt0_c.skip(4L);
                return (tt0_c.c() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            tt0_c.skip(4L);
            short sC = tt0_c.c();
            if ((sC & 2) != 0) {
                return ImageHeaderParser$ImageType.ANIMATED_WEBP;
            }
            return (sC & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
        } catch (tt0$c$a unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public final boolean i(byte[] bArr, int i) {
        boolean z = bArr != null && i > a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = a;
                if (i2 >= bArr2.length) {
                    break;
                }
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
                i2++;
            }
        }
        return z;
    }

    public final int j(tt0$c tt0_c) {
        while (tt0_c.c() == 255) {
            short sC = tt0_c.c();
            if (sC == 218) {
                return -1;
            }
            if (sC == 217) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iA = tt0_c.a() - 2;
            if (sC == 225) {
                return iA;
            }
            long j = iA;
            if (tt0_c.skip(j) != j) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    public final int l(tt0$c tt0_c, byte[] bArr, int i) {
        if (tt0_c.b(bArr, i) != i) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        if (i(bArr, i)) {
            return k(new tt0$b(bArr, i));
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    public final ImageHeaderParser$ImageType m(tt0$c tt0_c, int i) {
        if (((tt0_c.a() << 16) | tt0_c.a()) != 1718909296) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int iA = (tt0_c.a() << 16) | tt0_c.a();
        if (iA == 1635150195) {
            return ImageHeaderParser$ImageType.ANIMATED_AVIF;
        }
        int i2 = 0;
        boolean z = iA == 1635150182;
        tt0_c.skip(4L);
        int i3 = i - 16;
        if (i3 % 4 == 0) {
            while (i2 < 5 && i3 > 0) {
                int iA2 = (tt0_c.a() << 16) | tt0_c.a();
                if (iA2 == 1635150195) {
                    return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                if (iA2 == 1635150182) {
                    z = true;
                }
                i2++;
                i3 -= 4;
            }
        }
        return z ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
    }
}
