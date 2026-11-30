package defpackage;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles$Lookup;
import java.lang.invoke.MethodType;
import java.math.BigInteger;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xf2$b implements BiFunction {
    public static final BiFunction a;

    static {
        BiFunction xf2_b;
        if (md2.p || md2.q) {
            xf2_b = null;
        } else {
            try {
                MethodHandles$Lookup methodHandles$LookupE = md2.e(BigInteger.class);
                MethodHandle methodHandleFindConstructor = methodHandles$LookupE.findConstructor(BigInteger.class, MethodType.methodType(Void.TYPE, Integer.TYPE, int[].class));
                xf2_b = (BiFunction) LambdaMetafactory.metafactory(methodHandles$LookupE, "apply", MethodType.methodType(BiFunction.class), methodHandleFindConstructor.type().generic(), methodHandleFindConstructor, MethodType.methodType(BigInteger.class, Integer.class, int[].class)).getTarget().invokeExact();
            } catch (Throwable unused) {
                xf2_b = null;
            }
        }
        if (xf2_b == null) {
            xf2_b = new xf2$b();
        }
        a = xf2_b;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    public BigInteger a(Integer num, int[] iArr) {
        int length;
        int iIntValue = num.intValue();
        if (iArr.length == 0) {
            length = 0;
        } else {
            length = ((iArr.length - 1) << 5) + (32 - Integer.numberOfLeadingZeros(iArr[0]));
            if (iIntValue < 0) {
                boolean z = Integer.bitCount(iArr[0]) == 1;
                for (int i = 1; i < iArr.length && z; i++) {
                    z = iArr[i] == 0;
                }
                if (z) {
                    length--;
                }
            }
        }
        int i2 = length / 8;
        byte[] bArr = new byte[i2 + 1];
        int i3 = 0;
        int i4 = 0;
        int i5 = 4;
        while (i2 >= 0) {
            if (i5 == 4) {
                int i6 = i4 + 1;
                if (i4 < 0) {
                    i3 = 0;
                } else if (i4 < iArr.length) {
                    i3 = iArr[(iArr.length - i4) - 1];
                    if (iIntValue < 0) {
                        int length2 = iArr.length;
                        int i7 = length2 - 1;
                        while (i7 >= 0 && iArr[i7] == 0) {
                            i7--;
                        }
                        i3 = i4 <= (length2 - i7) - 1 ? -i3 : ~i3;
                    }
                } else if (iIntValue < 0) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                i4 = i6;
                i5 = 1;
            } else {
                i3 >>>= 8;
                i5++;
            }
            bArr[i2] = (byte) i3;
            i2--;
        }
        return new BigInteger(bArr);
    }

    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
        return a((Integer) obj, (int[]) obj2);
    }
}
