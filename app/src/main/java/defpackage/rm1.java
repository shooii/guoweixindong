package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class rm1 extends gm1 {
    public final byte[] A;
    public final byte[] B;
    public final char[] C;
    public final char[] D;
    public final char[] E;
    public final char[] F;
    public final byte[] y;
    public final byte[] z;

    public rm1(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, type, cls, field, method);
        byte[] bArr = this.n;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + 4);
        byte[] bArr2 = this.n;
        bArrCopyOf[bArr2.length] = 116;
        bArrCopyOf[bArr2.length + 1] = 114;
        bArrCopyOf[bArr2.length + 2] = 117;
        bArrCopyOf[bArr2.length + 3] = 101;
        this.y = bArrCopyOf;
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length + 5);
        byte[] bArr3 = this.n;
        bArrCopyOf2[bArr3.length] = 102;
        bArrCopyOf2[bArr3.length + 1] = 97;
        bArrCopyOf2[bArr3.length + 2] = 108;
        bArrCopyOf2[bArr3.length + 3] = 115;
        bArrCopyOf2[bArr3.length + 4] = 101;
        this.z = bArrCopyOf2;
        byte[] bArrCopyOf3 = Arrays.copyOf(bArr3, bArr3.length + 1);
        byte[] bArr4 = this.n;
        bArrCopyOf3[bArr4.length] = Command.COMMAND_TRANSPARENCY_GAIN;
        this.A = bArrCopyOf3;
        byte[] bArrCopyOf4 = Arrays.copyOf(bArr4, bArr4.length + 1);
        bArrCopyOf4[this.n.length] = Command.COMMAND_ANC_GAIN;
        this.B = bArrCopyOf4;
        char[] cArr = this.o;
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length + 4);
        char[] cArr2 = this.o;
        cArrCopyOf[cArr2.length] = 't';
        cArrCopyOf[cArr2.length + 1] = 'r';
        cArrCopyOf[cArr2.length + 2] = 'u';
        cArrCopyOf[cArr2.length + 3] = 'e';
        this.C = cArrCopyOf;
        char[] cArrCopyOf2 = Arrays.copyOf(cArr2, cArr2.length + 5);
        char[] cArr3 = this.o;
        cArrCopyOf2[cArr3.length] = 'f';
        cArrCopyOf2[cArr3.length + 1] = 'a';
        cArrCopyOf2[cArr3.length + 2] = 'l';
        cArrCopyOf2[cArr3.length + 3] = 's';
        cArrCopyOf2[cArr3.length + 4] = 'e';
        this.D = cArrCopyOf2;
        char[] cArrCopyOf3 = Arrays.copyOf(cArr3, cArr3.length + 1);
        char[] cArr4 = this.o;
        cArrCopyOf3[cArr4.length] = '1';
        this.E = cArrCopyOf3;
        char[] cArrCopyOf4 = Arrays.copyOf(cArr4, cArr4.length + 1);
        cArrCopyOf4[this.o.length] = '0';
        this.F = cArrCopyOf4;
    }

    @Override // defpackage.gm1
    public be3 d(ig2 ig2Var, Class cls) {
        return ag3.b;
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            Boolean bool = (Boolean) a(obj);
            if (bool == null) {
                if (((this.d | ig2Var.T()) & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullBooleanAsFalse.mask)) == 0) {
                    return false;
                }
                u(ig2Var);
                ig2Var.Q0();
                return true;
            }
            if (this.c == Boolean.TYPE && !bool.booleanValue() && (ig2Var.U(this.d) & ig2$b.NotWriteDefaultValue.mask) != 0) {
                return false;
            }
            y(ig2Var, bool.booleanValue());
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        Boolean bool = (Boolean) a(obj);
        if (bool == null) {
            ig2Var.G1();
        } else {
            ig2Var.O0(bool.booleanValue());
        }
    }

    public final void y(ig2 ig2Var, boolean z) {
        char[] cArr;
        byte[] bArr;
        long jU = ig2Var.U(this.d);
        if ((ig2$b.WriteNonStringValueAsString.mask & jU) != 0) {
            u(ig2Var);
            ig2Var.S1(z ? "true" : "false");
            return;
        }
        if (ig2Var.b) {
            if ((jU & ig2$b.WriteBooleanAsNumber.mask) != 0) {
                bArr = z ? this.A : this.B;
            } else {
                bArr = z ? this.y : this.z;
            }
            ig2Var.D1(bArr);
            return;
        }
        if (!ig2Var.c) {
            u(ig2Var);
            ig2Var.O0(z);
        } else {
            if ((jU & ig2$b.WriteBooleanAsNumber.mask) != 0) {
                cArr = z ? this.E : this.F;
            } else {
                cArr = z ? this.C : this.D;
            }
            ig2Var.F1(cArr);
        }
    }
}
