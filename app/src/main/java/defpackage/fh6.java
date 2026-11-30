package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fh6 extends r86 {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final r86 zzd;
    private final r86 zze;
    private final int zzf;
    private final int zzg;

    private fh6(r86 r86Var, r86 r86Var2) {
        this.zzd = r86Var;
        this.zze = r86Var2;
        int iZzd = r86Var.zzd();
        this.zzf = iZzd;
        this.zzc = iZzd + r86Var2.zzd();
        this.zzg = Math.max(r86Var.zzf(), r86Var2.zzf()) + 1;
    }

    public static int zzc(int i) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    public static /* bridge */ /* synthetic */ r86 zzg(fh6 fh6Var) {
        return fh6Var.zzd;
    }

    public static /* bridge */ /* synthetic */ r86 zzx(fh6 fh6Var) {
        return fh6Var.zze;
    }

    public static r86 zzy(r86 r86Var, r86 r86Var2) {
        if (r86Var2.zzd() == 0) {
            return r86Var;
        }
        if (r86Var.zzd() == 0) {
            return r86Var2;
        }
        int iZzd = r86Var.zzd() + r86Var2.zzd();
        if (iZzd < 128) {
            return zzz(r86Var, r86Var2);
        }
        if (r86Var instanceof fh6) {
            fh6 fh6Var = (fh6) r86Var;
            if (fh6Var.zze.zzd() + r86Var2.zzd() < 128) {
                return new fh6(fh6Var.zzd, zzz(fh6Var.zze, r86Var2));
            }
            if (fh6Var.zzd.zzf() > fh6Var.zze.zzf() && fh6Var.zzg > r86Var2.zzf()) {
                return new fh6(fh6Var.zzd, new fh6(fh6Var.zze, r86Var2));
            }
        }
        return iZzd >= zzc(Math.max(r86Var.zzf(), r86Var2.zzf()) + 1) ? new fh6(r86Var, r86Var2) : jg6.a(new jg6(null), r86Var, r86Var2);
    }

    private static r86 zzz(r86 r86Var, r86 r86Var2) {
        int iZzd = r86Var.zzd();
        int iZzd2 = r86Var2.zzd();
        byte[] bArr = new byte[iZzd + iZzd2];
        r86Var.zzv(bArr, 0, 0, iZzd);
        r86Var2.zzv(bArr, 0, iZzd, iZzd2);
        return new o86(bArr);
    }

    @Override // defpackage.r86
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r86)) {
            return false;
        }
        r86 r86Var = (r86) obj;
        if (this.zzc != r86Var.zzd()) {
            return false;
        }
        if (this.zzc == 0) {
            return true;
        }
        int iZzp = zzp();
        int iZzp2 = r86Var.zzp();
        if (iZzp != 0 && iZzp2 != 0 && iZzp != iZzp2) {
            return false;
        }
        zg6 zg6Var = new zg6(this, null);
        l86 l86VarA = zg6Var.a();
        zg6 zg6Var2 = new zg6(r86Var, null);
        l86 l86VarA2 = zg6Var2.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int iZzd = l86VarA.zzd() - i;
            int iZzd2 = l86VarA2.zzd() - i2;
            int iMin = Math.min(iZzd, iZzd2);
            if (!(i == 0 ? l86VarA.zzg(l86VarA2, i2, iMin) : l86VarA2.zzg(l86VarA, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.zzc;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                mq5.a();
                return false;
            }
            if (iMin == iZzd) {
                l86VarA = zg6Var.a();
                i = 0;
            } else {
                i += iMin;
                l86VarA = l86VarA;
            }
            if (iMin == iZzd2) {
                l86VarA2 = zg6Var2.a();
                i2 = 0;
            } else {
                i2 += iMin;
            }
        }
    }

    @Override // defpackage.r86, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new dg6(this);
    }

    @Override // defpackage.r86
    public final byte zza(int i) {
        r86.zzu(i, this.zzc);
        return zzb(i);
    }

    @Override // defpackage.r86
    public final byte zzb(int i) {
        int i2 = this.zzf;
        return i < i2 ? this.zzd.zzb(i) : this.zze.zzb(i - i2);
    }

    @Override // defpackage.r86
    public final int zzd() {
        return this.zzc;
    }

    @Override // defpackage.r86
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            this.zzd.zze(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.zze.zze(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.zzd.zze(bArr, i, i2, i6);
            this.zze.zze(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // defpackage.r86
    public final int zzf() {
        return this.zzg;
    }

    @Override // defpackage.r86
    public final boolean zzh() {
        return this.zzc >= zzc(this.zzg);
    }

    @Override // defpackage.r86
    public final int zzi(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            return this.zzd.zzi(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.zze.zzi(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.zze.zzi(this.zzd.zzi(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.r86
    public final int zzj(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            return this.zzd.zzj(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.zze.zzj(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.zze.zzj(this.zzd.zzj(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.r86
    public final r86 zzk(int i, int i2) {
        int iZzo = r86.zzo(i, i2, this.zzc);
        if (iZzo == 0) {
            return r86.zzb;
        }
        if (iZzo == this.zzc) {
            return this;
        }
        int i3 = this.zzf;
        if (i2 <= i3) {
            return this.zzd.zzk(i, i2);
        }
        if (i >= i3) {
            return this.zze.zzk(i - i3, i2 - i3);
        }
        r86 r86Var = this.zzd;
        return new fh6(r86Var.zzk(i, r86Var.zzd()), this.zze.zzk(0, i2 - this.zzf));
    }

    @Override // defpackage.r86
    public final String zzl(Charset charset) {
        return new String(zzw(), charset);
    }

    @Override // defpackage.r86
    public final void zzm(j76 j76Var) throws IOException {
        this.zzd.zzm(j76Var);
        this.zze.zzm(j76Var);
    }

    @Override // defpackage.r86
    public final boolean zzn() {
        r86 r86Var = this.zzd;
        r86 r86Var2 = this.zze;
        return r86Var2.zzj(r86Var.zzj(0, 0, this.zzf), 0, r86Var2.zzd()) == 0;
    }

    @Override // defpackage.r86
    public final f86 zzq() {
        return new dg6(this);
    }

    public /* synthetic */ fh6(r86 r86Var, r86 r86Var2, ch6 ch6Var) {
        this(r86Var, r86Var2);
    }
}
