package defpackage;

import android.util.SparseArray;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uv$b implements uv$c {
    public final boolean a;
    public final Cipher b;
    public final SecretKeySpec c;
    public final SecureRandom d;
    public final df e;
    public boolean f;
    public g84 g;

    public uv$b(File file, byte[] bArr, boolean z) {
        Cipher cipher;
        SecretKeySpec secretKeySpec;
        fw3.s((bArr == null && z) ? false : true);
        if (bArr != null) {
            fw3.d(bArr.length == 16);
            try {
                cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                secretKeySpec = new SecretKeySpec(bArr, "AES");
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                d43.a(e);
                throw null;
            }
        } else {
            fw3.d(!z);
            cipher = null;
            secretKeySpec = null;
        }
        this.a = z;
        this.b = cipher;
        this.c = secretKeySpec;
        this.d = z ? new SecureRandom() : null;
        this.e = new df(file);
    }

    @Override // defpackage.uv$c
    public void a(tv tvVar) {
        this.f = true;
    }

    @Override // defpackage.uv$c
    public boolean b() {
        return this.e.c();
    }

    @Override // defpackage.uv$c
    public void c(HashMap map) throws Throwable {
        if (this.f) {
            e(map);
        }
    }

    @Override // defpackage.uv$c
    public void delete() {
        this.e.a();
    }

    @Override // defpackage.uv$c
    public void e(HashMap map) throws Throwable {
        l(map);
        this.f = false;
    }

    @Override // defpackage.uv$c
    public void f(tv tvVar, boolean z) {
        this.f = true;
    }

    @Override // defpackage.uv$c
    public void g(HashMap map, SparseArray sparseArray) {
        fw3.s(!this.f);
        if (j(map, sparseArray)) {
            return;
        }
        map.clear();
        sparseArray.clear();
        this.e.a();
    }

    public final int h(tv tvVar, int i) {
        int i2;
        int iHashCode;
        int iHashCode2 = (tvVar.a * 31) + tvVar.b.hashCode();
        if (i < 2) {
            long jA = ik0.a(tvVar.c());
            i2 = iHashCode2 * 31;
            iHashCode = (int) (jA ^ (jA >>> 32));
        } else {
            i2 = iHashCode2 * 31;
            iHashCode = tvVar.c().hashCode();
        }
        return i2 + iHashCode;
    }

    public final tv i(int i, DataInputStream dataInputStream) throws IOException {
        us0 us0VarA;
        int i2 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i < 2) {
            long j = dataInputStream.readLong();
            jk0 jk0Var = new jk0();
            jk0.g(jk0Var, j);
            us0VarA = us0.c.f(jk0Var);
        } else {
            us0VarA = uv.a(dataInputStream);
        }
        return new tv(i2, utf, us0VarA);
    }

    public final boolean j(HashMap map, SparseArray sparseArray) throws Throwable {
        if (!this.e.c()) {
            return true;
        }
        DataInputStream dataInputStream = null;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.e.d());
            DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
            try {
                int i = dataInputStream2.readInt();
                if (i >= 0 && i <= 2) {
                    if ((dataInputStream2.readInt() & 1) != 0) {
                        if (this.b == null) {
                            f85.l(dataInputStream2);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream2.readFully(bArr);
                        try {
                            this.b.init(2, (Key) f85.h(this.c), new IvParameterSpec(bArr));
                            dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.b));
                        } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                            throw new IllegalStateException(e);
                        }
                    } else if (this.a) {
                        this.f = true;
                    }
                    int i2 = dataInputStream2.readInt();
                    int iH = 0;
                    for (int i3 = 0; i3 < i2; i3++) {
                        tv tvVarI = i(i, dataInputStream2);
                        map.put(tvVarI.b, tvVarI);
                        sparseArray.put(tvVarI.a, tvVarI.b);
                        iH += h(tvVarI, i);
                    }
                    int i4 = dataInputStream2.readInt();
                    boolean z = dataInputStream2.read() == -1;
                    if (i4 == iH && z) {
                        f85.l(dataInputStream2);
                        return true;
                    }
                    f85.l(dataInputStream2);
                    return false;
                }
                f85.l(dataInputStream2);
                return false;
            } catch (IOException unused) {
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    f85.l(dataInputStream);
                }
                return false;
            } catch (Throwable th) {
                th = th;
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    f85.l(dataInputStream);
                }
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void k(tv tvVar, DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(tvVar.a);
        dataOutputStream.writeUTF(tvVar.b);
        uv.b(tvVar.c(), dataOutputStream);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l(HashMap map) throws Throwable {
        DataOutputStream dataOutputStream = null;
        try {
            OutputStream outputStreamF = this.e.f();
            g84 g84Var = this.g;
            if (g84Var == null) {
                this.g = new g84(outputStreamF);
            } else {
                g84Var.a(outputStreamF);
            }
            g84 g84Var2 = this.g;
            DataOutputStream dataOutputStream2 = new DataOutputStream(g84Var2);
            try {
                dataOutputStream2.writeInt(2);
                dataOutputStream2.writeInt(this.a ? 1 : 0);
                if (this.a) {
                    byte[] bArr = new byte[16];
                    ((SecureRandom) f85.h(this.d)).nextBytes(bArr);
                    dataOutputStream2.write(bArr);
                    try {
                        ((Cipher) f85.h(this.b)).init(1, (Key) f85.h(this.c), new IvParameterSpec(bArr));
                        dataOutputStream2.flush();
                        dataOutputStream2 = new DataOutputStream(new CipherOutputStream(g84Var2, this.b));
                    } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream2.writeInt(map.size());
                int iH = 0;
                for (tv tvVar : map.values()) {
                    k(tvVar, dataOutputStream2);
                    iH += h(tvVar, 2);
                }
                dataOutputStream2.writeInt(iH);
                this.e.b(dataOutputStream2);
                f85.l(null);
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                f85.l(dataOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.uv$c
    public void d(long j) {
    }
}
