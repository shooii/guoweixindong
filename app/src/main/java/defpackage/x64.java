package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class x64 implements fi2 {
    public static final rp2 j = new rp2(50);
    public final od b;
    public final fi2 c;
    public final fi2 d;
    public final int e;
    public final int f;
    public final Class g;
    public final jn3 h;
    public final u25 i;

    public x64(od odVar, fi2 fi2Var, fi2 fi2Var2, int i, int i2, u25 u25Var, Class cls, jn3 jn3Var) {
        this.b = odVar;
        this.c = fi2Var;
        this.d = fi2Var2;
        this.e = i;
        this.f = i2;
        this.i = u25Var;
        this.g = cls;
        this.h = jn3Var;
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.c.b(messageDigest);
        messageDigest.update(bArr);
        u25 u25Var = this.i;
        if (u25Var != null) {
            u25Var.b(messageDigest);
        }
        this.h.b(messageDigest);
        messageDigest.update(c());
        this.b.put(bArr);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final byte[] c() {
        rp2 rp2Var = j;
        byte[] bArr = (byte[]) rp2Var.g(this.g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.g.getName().getBytes(fi2.a);
        rp2Var.k(this.g, bytes);
        return bytes;
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof x64) {
            x64 x64Var = (x64) obj;
            if (this.f == x64Var.f && this.e == x64Var.e && b85.c(this.i, x64Var.i) && this.g.equals(x64Var.g) && this.c.equals(x64Var.c) && this.d.equals(x64Var.d) && this.h.equals(x64Var.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        int iHashCode = (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f;
        u25 u25Var = this.i;
        if (u25Var != null) {
            iHashCode = (iHashCode * 31) + u25Var.hashCode();
        }
        return (((iHashCode * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
