package com.google.common.collect;

import defpackage.df0;
import defpackage.fw3;
import defpackage.qz1;
import java.util.Arrays;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class j0 extends r {
    private static final byte ABSENT = -1;
    private static final int BYTE_MASK = 255;
    private static final int BYTE_MAX_SIZE = 128;
    static final r EMPTY = new j0(null, new Object[0], 0);
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_MAX_SIZE = 32768;
    private static final long serialVersionUID = 0;
    final transient Object[] alternatingKeysAndValues;

    @CheckForNull
    private final transient Object hashTable;
    private final transient int size;

    private j0(@CheckForNull Object obj, Object[] objArr, int i) {
        this.hashTable = obj;
        this.alternatingKeysAndValues = objArr;
        this.size = i;
    }

    public static <K, V> j0 create(int i, Object[] objArr, r$b r_b) {
        if (i == 0) {
            return (j0) EMPTY;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            df0.a(obj, obj2);
            return new j0(null, objArr, 1);
        }
        fw3.p(i, objArr.length >> 1);
        Object objCreateHashTable = createHashTable(objArr, i, v.chooseTableSize(i), 0);
        if (objCreateHashTable instanceof Object[]) {
            Object[] objArr2 = (Object[]) objCreateHashTable;
            r$b$a r_b_a = (r$b$a) objArr2[2];
            if (r_b == null) {
                throw r_b_a.a();
            }
            r_b.e = r_b_a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objCreateHashTable = obj3;
            i = iIntValue;
        }
        return new j0(objCreateHashTable, objArr, i);
    }

    @CheckForNull
    private static Object createHashTable(Object[] objArr, int i, int i2, int i3) {
        int i4;
        r$b$a r_b_a = null;
        int i5 = 1;
        if (i == 1) {
            Object obj = objArr[i3];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i3 ^ 1];
            Objects.requireNonNull(obj2);
            df0.a(obj, obj2);
            return null;
        }
        int i6 = i2 - 1;
        if (i2 <= 128) {
            byte[] bArr = new byte[i2];
            Arrays.fill(bArr, ABSENT);
            int i7 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = (i8 * 2) + i3;
                int i10 = (i7 * 2) + i3;
                Object obj3 = objArr[i9];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i9 ^ 1];
                Objects.requireNonNull(obj4);
                df0.a(obj3, obj4);
                int iB = qz1.b(obj3.hashCode());
                while (true) {
                    int i11 = iB & i6;
                    int i12 = bArr[i11] & BYTE_MASK;
                    if (i12 == BYTE_MASK) {
                        bArr[i11] = (byte) i10;
                        if (i7 < i8) {
                            objArr[i10] = obj3;
                            objArr[i10 ^ 1] = obj4;
                        }
                        i7++;
                        break;
                    }
                    if (obj3.equals(objArr[i12])) {
                        int i13 = i12 ^ 1;
                        Object obj5 = objArr[i13];
                        Objects.requireNonNull(obj5);
                        r_b_a = new r$b$a(obj3, obj4, obj5);
                        objArr[i13] = obj4;
                        break;
                    }
                    iB = i11 + 1;
                }
            }
            return i7 == i ? bArr : new Object[]{bArr, Integer.valueOf(i7), r_b_a};
        }
        if (i2 <= SHORT_MAX_SIZE) {
            short[] sArr = new short[i2];
            Arrays.fill(sArr, (short) -1);
            int i14 = 0;
            for (int i15 = 0; i15 < i; i15++) {
                int i16 = (i15 * 2) + i3;
                int i17 = (i14 * 2) + i3;
                Object obj6 = objArr[i16];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i16 ^ 1];
                Objects.requireNonNull(obj7);
                df0.a(obj6, obj7);
                int iB2 = qz1.b(obj6.hashCode());
                while (true) {
                    int i18 = iB2 & i6;
                    int i19 = sArr[i18] & SHORT_MASK;
                    if (i19 == SHORT_MASK) {
                        sArr[i18] = (short) i17;
                        if (i14 < i15) {
                            objArr[i17] = obj6;
                            objArr[i17 ^ 1] = obj7;
                        }
                        i14++;
                        break;
                    }
                    if (obj6.equals(objArr[i19])) {
                        int i20 = i19 ^ 1;
                        Object obj8 = objArr[i20];
                        Objects.requireNonNull(obj8);
                        r_b_a = new r$b$a(obj6, obj7, obj8);
                        objArr[i20] = obj7;
                        break;
                    }
                    iB2 = i18 + 1;
                }
            }
            return i14 == i ? sArr : new Object[]{sArr, Integer.valueOf(i14), r_b_a};
        }
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        int i21 = 0;
        int i22 = 0;
        while (i21 < i) {
            int i23 = (i21 * 2) + i3;
            int i24 = (i22 * 2) + i3;
            Object obj9 = objArr[i23];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i23 ^ i5];
            Objects.requireNonNull(obj10);
            df0.a(obj9, obj10);
            int iB3 = qz1.b(obj9.hashCode());
            while (true) {
                int i25 = iB3 & i6;
                int i26 = iArr[i25];
                if (i26 == -1) {
                    iArr[i25] = i24;
                    if (i22 < i21) {
                        objArr[i24] = obj9;
                        objArr[i24 ^ 1] = obj10;
                    }
                    i22++;
                    i4 = i5;
                    break;
                }
                i4 = i5;
                if (obj9.equals(objArr[i26])) {
                    int i27 = i26 ^ 1;
                    Object obj11 = objArr[i27];
                    Objects.requireNonNull(obj11);
                    r_b_a = new r$b$a(obj9, obj10, obj11);
                    objArr[i27] = obj10;
                    break;
                }
                iB3 = i25 + 1;
                i5 = i4;
            }
            i21++;
            i5 = i4;
        }
        int i28 = i5;
        if (i22 == i) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i28] = Integer.valueOf(i22);
        objArr2[2] = r_b_a;
        return objArr2;
    }

    @CheckForNull
    public static Object createHashTableOrThrow(Object[] objArr, int i, int i2, int i3) {
        Object objCreateHashTable = createHashTable(objArr, i, i2, i3);
        if (objCreateHashTable instanceof Object[]) {
            throw ((r$b$a) ((Object[]) objCreateHashTable)[2]).a();
        }
        return objCreateHashTable;
    }

    @CheckForNull
    public static Object get(@CheckForNull Object obj, Object[] objArr, int i, int i2, @CheckForNull Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i == 1) {
            Object obj3 = objArr[i2];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i2 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iB = qz1.b(obj2.hashCode());
            while (true) {
                int i3 = iB & length;
                int i4 = bArr[i3] & BYTE_MASK;
                if (i4 == BYTE_MASK) {
                    return null;
                }
                if (obj2.equals(objArr[i4])) {
                    return objArr[i4 ^ 1];
                }
                iB = i3 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iB2 = qz1.b(obj2.hashCode());
            while (true) {
                int i5 = iB2 & length2;
                int i6 = sArr[i5] & SHORT_MASK;
                if (i6 == SHORT_MASK) {
                    return null;
                }
                if (obj2.equals(objArr[i6])) {
                    return objArr[i6 ^ 1];
                }
                iB2 = i5 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iB3 = qz1.b(obj2.hashCode());
            while (true) {
                int i7 = iB3 & length3;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                iB3 = i7 + 1;
            }
        }
    }

    @Override // com.google.common.collect.r
    public v createEntrySet() {
        return new j0$a(this, this.alternatingKeysAndValues, 0, this.size);
    }

    @Override // com.google.common.collect.r
    public v createKeySet() {
        return new j0$b(this, new j0$c(this.alternatingKeysAndValues, 0, this.size));
    }

    @Override // com.google.common.collect.r
    public o createValues() {
        return new j0$c(this.alternatingKeysAndValues, 1, this.size);
    }

    @Override // com.google.common.collect.r
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.r
    public Object writeReplace() {
        return super.writeReplace();
    }

    public static <K, V> j0 create(int i, Object[] objArr) {
        return create(i, objArr, null);
    }

    @Override // com.google.common.collect.r, java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object obj) {
        Object obj2 = get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, obj);
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }
}
