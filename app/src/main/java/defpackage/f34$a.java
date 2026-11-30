package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class f34$a extends f34 implements Serializable {
    public /* synthetic */ f34$a(ts0 ts0Var) {
        this();
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return f34$a$a.INSTANCE;
    }

    @Override // defpackage.f34
    public int nextBits(int i) {
        return f34.access$getDefaultRandom$cp().nextBits(i);
    }

    @Override // defpackage.f34
    public boolean nextBoolean() {
        return f34.access$getDefaultRandom$cp().nextBoolean();
    }

    @Override // defpackage.f34
    public byte[] nextBytes(byte[] bArr) {
        bArr.getClass();
        return f34.access$getDefaultRandom$cp().nextBytes(bArr);
    }

    @Override // defpackage.f34
    public double nextDouble() {
        return f34.access$getDefaultRandom$cp().nextDouble();
    }

    @Override // defpackage.f34
    public float nextFloat() {
        return f34.access$getDefaultRandom$cp().nextFloat();
    }

    @Override // defpackage.f34
    public int nextInt() {
        return f34.access$getDefaultRandom$cp().nextInt();
    }

    @Override // defpackage.f34
    public long nextLong() {
        return f34.access$getDefaultRandom$cp().nextLong();
    }

    private f34$a() {
    }

    @Override // defpackage.f34
    public double nextDouble(double d) {
        return f34.access$getDefaultRandom$cp().nextDouble(d);
    }

    @Override // defpackage.f34
    public int nextInt(int i) {
        return f34.access$getDefaultRandom$cp().nextInt(i);
    }

    @Override // defpackage.f34
    public long nextLong(long j) {
        return f34.access$getDefaultRandom$cp().nextLong(j);
    }

    @Override // defpackage.f34
    public double nextDouble(double d, double d2) {
        return f34.access$getDefaultRandom$cp().nextDouble(d, d2);
    }

    @Override // defpackage.f34
    public int nextInt(int i, int i2) {
        return f34.access$getDefaultRandom$cp().nextInt(i, i2);
    }

    @Override // defpackage.f34
    public long nextLong(long j, long j2) {
        return f34.access$getDefaultRandom$cp().nextLong(j, j2);
    }

    @Override // defpackage.f34
    public byte[] nextBytes(int i) {
        return f34.access$getDefaultRandom$cp().nextBytes(i);
    }

    @Override // defpackage.f34
    public byte[] nextBytes(byte[] bArr, int i, int i2) {
        bArr.getClass();
        return f34.access$getDefaultRandom$cp().nextBytes(bArr, i, i2);
    }
}
