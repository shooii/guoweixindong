package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c86 extends o86 {
    private final int zzc;
    private final int zzd;

    public c86(byte[] bArr, int i, int i2) {
        super(bArr);
        r86.zzo(i, i + i2, bArr.length);
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // defpackage.o86, defpackage.r86
    public final byte zza(int i) {
        r86.zzu(i, this.zzd);
        return ((o86) this).zza[this.zzc + i];
    }

    @Override // defpackage.o86, defpackage.r86
    public final byte zzb(int i) {
        return ((o86) this).zza[this.zzc + i];
    }

    @Override // defpackage.o86
    public final int zzc() {
        return this.zzc;
    }

    @Override // defpackage.o86, defpackage.r86
    public final int zzd() {
        return this.zzd;
    }

    @Override // defpackage.o86, defpackage.r86
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(((o86) this).zza, this.zzc + i, bArr, i2, i3);
    }
}
