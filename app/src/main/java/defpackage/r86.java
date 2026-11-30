package defpackage;

import com.umeng.analytics.pro.bc;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class r86 implements Iterable, Serializable {
    public static final r86 zzb = new o86(jc6.b);
    private int zza = 0;

    static {
        int i = w66.a;
    }

    private static r86 zzc(Iterator it, int i) {
        if (i <= 0) {
            kj5.a("length (%s) must be >= 1", new Object[]{Integer.valueOf(i)});
            return null;
        }
        if (i == 1) {
            return (r86) it.next();
        }
        int i2 = i >>> 1;
        r86 r86VarZzc = zzc(it, i2);
        r86 r86VarZzc2 = zzc(it, i - i2);
        if (Integer.MAX_VALUE - r86VarZzc.zzd() >= r86VarZzc2.zzd()) {
            return fh6.zzy(r86VarZzc, r86VarZzc2);
        }
        to5.a("ByteString would be too long: ", r86VarZzc.zzd(), "+", r86VarZzc2.zzd());
        return null;
    }

    public static int zzo(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            fe.a("Beginning index: ", i, " < 0");
            return 0;
        }
        if (i2 < i) {
            pu.a("Beginning index larger than ending index: ", i, ", ", i2);
            return 0;
        }
        pu.a("End index: ", i2, " >= ", i3);
        return 0;
    }

    public static r86 zzr(byte[] bArr, int i, int i2) {
        zzo(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new o86(bArr2);
    }

    public static r86 zzs(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = bc.e;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i = 0;
            while (i < iMin) {
                int i2 = inputStream.read(bArr, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            r86 r86VarZzr = i == 0 ? null : zzr(bArr, 0, i);
            if (r86VarZzr == null) {
                break;
            }
            arrayList.add(r86VarZzr);
            iMin = Math.min(iMin + iMin, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? zzb : zzc(arrayList.iterator(), size);
    }

    public static void zzu(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
        }
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzi = this.zza;
        if (iZzi == 0) {
            int iZzd = zzd();
            iZzi = zzi(iZzd, 0, iZzd);
            if (iZzi == 0) {
                iZzi = 1;
            }
            this.zza = iZzi;
        }
        return iZzi;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzq();
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zzd()), zzd() <= 50 ? ri6.a(this) : ri6.a(zzk(0, 47)).concat("..."));
    }

    public abstract byte zza(int i);

    public abstract byte zzb(int i);

    public abstract int zzd();

    public abstract void zze(byte[] bArr, int i, int i2, int i3);

    public abstract int zzf();

    public abstract boolean zzh();

    public abstract int zzi(int i, int i2, int i3);

    public abstract int zzj(int i, int i2, int i3);

    public abstract r86 zzk(int i, int i2);

    public abstract String zzl(Charset charset);

    public abstract void zzm(j76 j76Var) throws IOException;

    public abstract boolean zzn();

    public final int zzp() {
        return this.zza;
    }

    public f86 zzq() {
        return new m76(this);
    }

    public final String zzt() {
        return zzd() == 0 ? "" : zzl(jc6.a);
    }

    @Deprecated
    public final void zzv(byte[] bArr, int i, int i2, int i3) {
        zzo(0, i3, zzd());
        zzo(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            zze(bArr, 0, i2, i3);
        }
    }

    public final byte[] zzw() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return jc6.b;
        }
        byte[] bArr = new byte[iZzd];
        zze(bArr, 0, 0, iZzd);
        return bArr;
    }
}
