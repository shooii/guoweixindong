package defpackage;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class f1 extends f34 {
    public abstract Random a();

    @Override // defpackage.f34
    public int nextBits(int i) {
        return g34.f(a().nextInt(), i);
    }

    @Override // defpackage.f34
    public boolean nextBoolean() {
        return a().nextBoolean();
    }

    @Override // defpackage.f34
    public byte[] nextBytes(byte[] bArr) {
        bArr.getClass();
        a().nextBytes(bArr);
        return bArr;
    }

    @Override // defpackage.f34
    public double nextDouble() {
        return a().nextDouble();
    }

    @Override // defpackage.f34
    public float nextFloat() {
        return a().nextFloat();
    }

    @Override // defpackage.f34
    public int nextInt() {
        return a().nextInt();
    }

    @Override // defpackage.f34
    public long nextLong() {
        return a().nextLong();
    }

    @Override // defpackage.f34
    public int nextInt(int i) {
        return a().nextInt(i);
    }
}
