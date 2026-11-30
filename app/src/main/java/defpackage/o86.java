package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class o86 extends l86 {
    protected final byte[] zza;

    public o86(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // defpackage.r86
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r86) || zzd() != ((r86) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof o86)) {
            return obj.equals(this);
        }
        o86 o86Var = (o86) obj;
        int iZzp = zzp();
        int iZzp2 = o86Var.zzp();
        if (iZzp == 0 || iZzp2 == 0 || iZzp == iZzp2) {
            return zzg(o86Var, 0, zzd());
        }
        return false;
    }

    @Override // defpackage.r86
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // defpackage.r86
    public byte zzb(int i) {
        return this.zza[i];
    }

    public int zzc() {
        return 0;
    }

    @Override // defpackage.r86
    public int zzd() {
        return this.zza.length;
    }

    @Override // defpackage.r86
    public void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, i, bArr, i2, i3);
    }

    @Override // defpackage.l86
    public final boolean zzg(r86 r86Var, int i, int i2) {
        if (i2 > r86Var.zzd()) {
            throw new IllegalArgumentException("Length too large: " + i2 + zzd());
        }
        int i3 = i + i2;
        if (i3 > r86Var.zzd()) {
            throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + r86Var.zzd());
        }
        if (!(r86Var instanceof o86)) {
            return r86Var.zzk(i, i3).equals(zzk(0, i2));
        }
        o86 o86Var = (o86) r86Var;
        byte[] bArr = this.zza;
        byte[] bArr2 = o86Var.zza;
        int iZzc = zzc() + i2;
        int iZzc2 = zzc();
        int iZzc3 = o86Var.zzc() + i;
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // defpackage.r86
    public final int zzi(int i, int i2, int i3) {
        return jc6.b(i, this.zza, zzc() + i2, i3);
    }

    @Override // defpackage.r86
    public final int zzj(int i, int i2, int i3) {
        int iZzc = zzc() + i2;
        return rk6.f(i, this.zza, iZzc, i3 + iZzc);
    }

    @Override // defpackage.r86
    public final r86 zzk(int i, int i2) {
        int iZzo = r86.zzo(i, i2, zzd());
        return iZzo == 0 ? r86.zzb : new c86(this.zza, zzc() + i, iZzo);
    }

    @Override // defpackage.r86
    public final String zzl(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // defpackage.r86
    public final void zzm(j76 j76Var) throws IOException {
        ((g96) j76Var).D(this.zza, zzc(), zzd());
    }

    @Override // defpackage.r86
    public final boolean zzn() {
        int iZzc = zzc();
        return rk6.g(this.zza, iZzc, zzd() + iZzc);
    }
}
