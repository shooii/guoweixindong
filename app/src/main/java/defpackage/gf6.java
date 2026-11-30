package defpackage;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.iflytek.sparkchain.media.record.PcmRecorder;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.utils.Encrypter;
import com.tencent.trtc.TRTCCloudDef;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map$Entry;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gf6 implements ih6 {
    public static final int[] l = new int[0];
    public static final Unsafe m = sj6.l();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final xe6 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final xi6 j;
    public final ga6 k;

    public gf6(int[] iArr, Object[] objArr, int i, int i2, xe6 xe6Var, boolean z, int[] iArr2, int i3, int i4, of6 of6Var, bd6 bd6Var, xi6 xi6Var, ga6 ga6Var, ie6 ie6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z2 = false;
        if (ga6Var != null && (xe6Var instanceof mb6)) {
            z2 = true;
        }
        this.f = z2;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = xi6Var;
        this.k = ga6Var;
        this.e = xe6Var;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    public static gf6 A(Class cls, oe6 oe6Var, of6 of6Var, bd6 bd6Var, xi6 xi6Var, ga6 ga6Var, ie6 ie6Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        char c;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        Field fieldO;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldO2;
        int i27;
        Object obj2;
        Field fieldO3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        if (!(oe6Var instanceof ag6)) {
            ch5.a(oe6Var);
            throw null;
        }
        ag6 ag6Var = (ag6) oe6Var;
        String strA = ag6Var.a();
        int length = strA.length();
        char c2 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (strA.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt2 = strA.charAt(i);
        if (iCharAt2 >= 55296) {
            int i34 = iCharAt2 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = strA.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt2 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i4 = 0;
            i5 = 0;
            iArr = l;
            i7 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt3 = strA.charAt(i33);
            if (iCharAt3 >= 55296) {
                int i37 = iCharAt3 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    cCharAt8 = strA.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                iCharAt3 = i37 | (cCharAt8 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int iCharAt4 = strA.charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    cCharAt7 = strA.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                iCharAt4 = i40 | (cCharAt7 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int iCharAt5 = strA.charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    cCharAt6 = strA.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                iCharAt5 = i43 | (cCharAt6 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int iCharAt6 = strA.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    cCharAt5 = strA.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                iCharAt6 = i46 | (cCharAt5 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            iCharAt = strA.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    cCharAt4 = strA.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                iCharAt = i49 | (cCharAt4 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            int iCharAt7 = strA.charAt(i48);
            if (iCharAt7 >= 55296) {
                int i52 = iCharAt7 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    cCharAt3 = strA.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                iCharAt7 = i52 | (cCharAt3 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            int iCharAt8 = strA.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    cCharAt2 = strA.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                iCharAt8 = i55 | (cCharAt2 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            int iCharAt9 = strA.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = strA.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt9 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            int i60 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i61 = iCharAt7;
            i2 = iCharAt5;
            i3 = i61;
            i4 = iCharAt6;
            i5 = iCharAt9;
            i6 = i60;
            iArr = iArr2;
            i7 = iCharAt3;
            i33 = i57;
        }
        Unsafe unsafe = m;
        Object[] objArrB = ag6Var.b();
        Class<?> cls2 = ag6Var.zza().getClass();
        int i62 = i5 + i3;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i5;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i33 < length) {
            int i68 = i33 + 1;
            int iCharAt10 = strA.charAt(i33);
            if (iCharAt10 >= c2) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i30 = i70 + 1;
                    cCharAt12 = strA.charAt(i70);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i30;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i16 = i30;
            } else {
                i16 = i68;
            }
            int i72 = i16 + 1;
            int iCharAt11 = strA.charAt(i16);
            if (iCharAt11 >= c2) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i29 = i74 + 1;
                    cCharAt11 = strA.charAt(i74);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i29;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i17 = i29;
            } else {
                i17 = i72;
            }
            if ((iCharAt11 & Encrypter.BUFFER_SIZE) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i76 = iCharAt11 & 255;
            ag6 ag6Var2 = ag6Var;
            int i77 = iCharAt11 & 2048;
            if (i76 >= 51) {
                int i78 = i17 + 1;
                int iCharAt12 = strA.charAt(i17);
                char c3 = 55296;
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i28 = i80 + 1;
                        cCharAt10 = strA.charAt(i80);
                        if (cCharAt10 < c3) {
                            break;
                        }
                        i79 |= (cCharAt10 & 8191) << i81;
                        i81 += 13;
                        i80 = i28;
                        c3 = 55296;
                    }
                    iCharAt12 = i79 | (cCharAt10 << i81);
                    i23 = i28;
                } else {
                    i23 = i78;
                }
                int i82 = i23;
                int i83 = i76 - 51;
                if (i83 == 9 || i83 == 17) {
                    i24 = i6 + 1;
                    int i84 = i67 / 3;
                    objArr[i84 + i84 + 1] = objArrB[i6];
                } else {
                    if (i83 != 12) {
                        i25 = i77;
                    } else if (ag6Var2.e() == 1 || i77 != 0) {
                        i24 = i6 + 1;
                        int i85 = i67 / 3;
                        objArr[i85 + i85 + 1] = objArrB[i6];
                    } else {
                        i25 = 0;
                    }
                    i26 = iCharAt12 + iCharAt12;
                    obj = objArrB[i26];
                    int i86 = i25;
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = O(cls2, (String) obj);
                        objArrB[i26] = fieldO2;
                    }
                    int i87 = i7;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                    i27 = i26 + 1;
                    obj2 = objArrB[i27];
                    i18 = i87;
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = O(cls2, (String) obj2);
                        objArrB[i27] = fieldO3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    strA = strA;
                    i20 = i86;
                    i17 = i82;
                    i19 = 0;
                    c = 55296;
                }
                i6 = i24;
                i25 = i77;
                i26 = iCharAt12 + iCharAt12;
                obj = objArrB[i26];
                int i88 = i25;
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = O(cls2, (String) obj);
                    objArrB[i26] = fieldO2;
                }
                int i89 = i7;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                i27 = i26 + 1;
                obj2 = objArrB[i27];
                i18 = i89;
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = O(cls2, (String) obj2);
                    objArrB[i27] = fieldO3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                strA = strA;
                i20 = i88;
                i17 = i82;
                i19 = 0;
                c = 55296;
            } else {
                i18 = i7;
                int i90 = i6 + 1;
                Field fieldO4 = O(cls2, (String) objArrB[i6]);
                if (i76 == 9 || i76 == 17) {
                    int i91 = i67 / 3;
                    objArr[i91 + i91 + 1] = fieldO4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i6 += 2;
                            i22 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            if (ag6Var2.e() == 1 || i77 != 0) {
                                i6 += 2;
                                int i92 = i67 / 3;
                                objArr[i92 + i92 + 1] = objArrB[i90];
                            } else {
                                i6 = i90;
                                i77 = 0;
                            }
                        } else if (i76 == 50) {
                            int i93 = i6 + 2;
                            int i94 = i64 + 1;
                            iArr[i64] = i67;
                            int i95 = i67 / 3;
                            int i96 = i95 + i95;
                            objArr[i96] = objArrB[i90];
                            if (i77 != 0) {
                                objArr[i96 + 1] = objArrB[i93];
                                i6 += 3;
                                i64 = i94;
                            } else {
                                i6 = i93;
                                i64 = i94;
                                i77 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 || i76 > 17) {
                            c = 55296;
                            iObjectFieldOffset2 = 1048575;
                            i19 = 0;
                        } else {
                            int i97 = i17 + 1;
                            int iCharAt13 = strA.charAt(i17);
                            if (iCharAt13 >= 55296) {
                                int i98 = iCharAt13 & 8191;
                                int i99 = 13;
                                while (true) {
                                    i21 = i97 + 1;
                                    cCharAt9 = strA.charAt(i97);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i98 |= (cCharAt9 & 8191) << i99;
                                    i99 += 13;
                                    i97 = i21;
                                }
                                iCharAt13 = i98 | (cCharAt9 << i99);
                            } else {
                                i21 = i97;
                            }
                            int i100 = i18 + i18 + (iCharAt13 / 32);
                            Object obj3 = objArrB[i100];
                            if (obj3 instanceof Field) {
                                fieldO = (Field) obj3;
                            } else {
                                fieldO = O(cls2, (String) obj3);
                                objArrB[i100] = fieldO;
                            }
                            int i101 = iCharAt13;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO);
                            i19 = i101 % 32;
                            i17 = i21;
                            c = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset3;
                        }
                        if (i76 >= 18 && i76 <= 49) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                        i20 = i77;
                    } else {
                        i22 = 1;
                        i6 += 2;
                    }
                    int i102 = i67 / 3;
                    objArr[i102 + i102 + i22] = objArrB[i90];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                    if ((iCharAt11 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
                        c = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i19 = 0;
                    } else {
                        c = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i19 = 0;
                    }
                    if (i76 >= 18) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                    i20 = i77;
                }
                i6 = i90;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                if ((iCharAt11 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
                    c = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i19 = 0;
                } else {
                    c = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i19 = 0;
                }
                if (i76 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                i20 = i77;
            }
            int i103 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i104 = i67 + 2;
            iArr3[i103] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & bc.e) != 0 ? 268435456 : 0) | (i20 != 0 ? Integer.MIN_VALUE : 0) | (i76 << 20) | iObjectFieldOffset;
            i67 += 3;
            iArr3[i104] = (i19 << 20) | iObjectFieldOffset2;
            i33 = i17;
            strA = strA;
            c2 = c;
            ag6Var = ag6Var2;
            length = length;
            i7 = i18;
        }
        return new gf6(iArr3, objArr, i2, i4, ag6Var.zza(), false, iArr, i5, i62, of6Var, bd6Var, xi6Var, ga6Var, ie6Var);
    }

    public static double B(Object obj, long j) {
        return ((Double) sj6.k(obj, j)).doubleValue();
    }

    public static float C(Object obj, long j) {
        return ((Float) sj6.k(obj, j)).floatValue();
    }

    public static int D(Object obj, long j) {
        return ((Integer) sj6.k(obj, j)).intValue();
    }

    public static int G(int i) {
        return (i >>> 20) & 255;
    }

    public static long I(Object obj, long j) {
        return ((Long) sj6.k(obj, j)).longValue();
    }

    public static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static void i(Object obj) {
        if (u(obj)) {
            return;
        }
        xm5.a("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    public static boolean t(Object obj, int i, ih6 ih6Var) {
        return ih6Var.h(sj6.k(obj, i & 1048575));
    }

    public static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof tb6) {
            return ((tb6) obj).B();
        }
        return true;
    }

    public static boolean w(Object obj, long j) {
        return ((Boolean) sj6.k(obj, j)).booleanValue();
    }

    public static final void x(int i, Object obj, al6 al6Var) {
        if (obj instanceof String) {
            al6Var.b(i, (String) obj);
        } else {
            al6Var.D(i, (r86) obj);
        }
    }

    public static aj6 z(Object obj) {
        tb6 tb6Var = (tb6) obj;
        aj6 aj6Var = tb6Var.zzc;
        if (aj6Var != aj6.c()) {
            return aj6Var;
        }
        aj6 aj6VarF = aj6.f();
        tb6Var.zzc = aj6VarF;
        return aj6VarF;
    }

    public final int E(int i) {
        return this.a[i + 2];
    }

    public final int F(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int H(int i) {
        return this.a[i + 1];
    }

    public final bc6 J(int i) {
        int i2 = i / 3;
        return (bc6) this.b[i2 + i2 + 1];
    }

    public final ih6 K(int i) {
        Object[] objArr = this.b;
        int i2 = i / 3;
        int i3 = i2 + i2;
        ih6 ih6Var = (ih6) objArr[i3];
        if (ih6Var != null) {
            return ih6Var;
        }
        ih6 ih6VarB = uf6.a().b((Class) objArr[i3 + 1]);
        this.b[i3] = ih6VarB;
        return ih6VarB;
    }

    public final Object L(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    public final Object M(Object obj, int i) {
        ih6 ih6VarK = K(i);
        int iH = H(i) & 1048575;
        if (!r(obj, i)) {
            return ih6VarK.q();
        }
        Object object = m.getObject(obj, iH);
        if (u(object)) {
            return object;
        }
        Object objQ = ih6VarK.q();
        if (object != null) {
            ih6VarK.f(objQ, object);
        }
        return objQ;
    }

    public final Object N(Object obj, int i, int i2) {
        ih6 ih6VarK = K(i2);
        if (!v(obj, i, i2)) {
            return ih6VarK.q();
        }
        Object object = m.getObject(obj, H(i2) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objQ = ih6VarK.q();
        if (object != null) {
            ih6VarK.f(objQ, object);
        }
        return objQ;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // defpackage.ih6
    public final void a(Object obj) {
        if (u(obj)) {
            if (obj instanceof tb6) {
                tb6 tb6Var = (tb6) obj;
                tb6Var.z(Integer.MAX_VALUE);
                tb6Var.zza = 0;
                tb6Var.x();
            }
            int[] iArr = this.a;
            for (int i = 0; i < iArr.length; i += 3) {
                int iH = H(i);
                int i2 = 1048575 & iH;
                int iG = G(iH);
                long j = i2;
                if (iG != 9) {
                    if (iG != 60 && iG != 68) {
                        switch (iG) {
                            case 17:
                                if (r(obj, i)) {
                                    K(i).a(m.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case PcmRecorder.READ_INTERVAL40MS /* 40 */:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((hc6) sj6.k(obj, j)).zzb();
                                break;
                            case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_160_120 /* 50 */:
                                Unsafe unsafe = m;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((fe6) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (v(obj, this.a[i], i)) {
                        K(i).a(m.getObject(obj, j));
                    }
                } else if (r(obj, i)) {
                    K(i).a(m.getObject(obj, j));
                }
            }
            this.j.a(obj);
            if (this.f) {
                this.k.a(obj);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ih6
    public final void b(Object obj, al6 al6Var) {
        Map$Entry map$Entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        int i4;
        gf6 gf6Var = this;
        if (gf6Var.f) {
            sa6 sa6Var = ((mb6) obj).zzb;
            if (sa6Var.a.isEmpty()) {
                map$Entry = null;
                it = null;
            } else {
                Iterator itF = sa6Var.f();
                map$Entry = (Map$Entry) itF.next();
                it = itF;
            }
        } else {
            map$Entry = null;
            it = null;
        }
        int[] iArr = gf6Var.a;
        Unsafe unsafe = m;
        int i5 = 0;
        int i6 = 1048575;
        int i7 = 0;
        while (i5 < iArr.length) {
            int iH = gf6Var.H(i5);
            int[] iArr2 = gf6Var.a;
            int iG = G(iH);
            int i8 = iArr2[i5];
            if (iG <= 17) {
                int i9 = iArr2[i5 + 2];
                int i10 = i9 & 1048575;
                if (i10 != i6) {
                    i = 1;
                    i7 = i10 == 1048575 ? 0 : unsafe.getInt(obj, i10);
                    i6 = i10;
                } else {
                    i = 1;
                }
                i2 = i6;
                i3 = i7;
                i4 = i << (i9 >>> 20);
            } else {
                i = 1;
                i2 = i6;
                i3 = i7;
                i4 = 0;
            }
            while (map$Entry != null && ((ob6) map$Entry.getKey()).a <= i8) {
                gf6Var.k.b(al6Var, map$Entry);
                map$Entry = it.hasNext() ? (Map$Entry) it.next() : null;
            }
            long j = iH & 1048575;
            switch (iG) {
                case 0:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.j(i8, sj6.f(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 1:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.B(i8, sj6.g(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 2:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.e(i8, unsafe.getLong(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 3:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.K(i8, unsafe.getLong(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 4:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.i(i8, unsafe.getInt(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 5:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.I(i8, unsafe.getLong(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 6:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.u(i8, unsafe.getInt(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 7:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.c(i8, sj6.B(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 8:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        x(i8, unsafe.getObject(obj, j), al6Var);
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 9:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.F(i8, unsafe.getObject(obj, j), gf6Var.K(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 10:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.D(i8, (r86) unsafe.getObject(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 11:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.s(i8, unsafe.getInt(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 12:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.y(i8, unsafe.getInt(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 13:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.n(i8, unsafe.getInt(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 14:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.x(i8, unsafe.getLong(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 15:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.p(i8, unsafe.getInt(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 16:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.k(i8, unsafe.getLong(obj, j));
                    }
                    gf6Var = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 17:
                    if (gf6Var.s(obj, i5, i2, i3, i4)) {
                        al6Var.d(i8, unsafe.getObject(obj, j), gf6Var.K(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 18:
                    oh6.w(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 19:
                    oh6.A(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                    oh6.C(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 21:
                    oh6.d(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 22:
                    oh6.B(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 23:
                    oh6.z(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 24:
                    oh6.y(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    oh6.v(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    int i11 = gf6Var.a[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var = oh6.a;
                    if (list != null && !list.isEmpty()) {
                        al6Var.J(i11, list);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    int i12 = gf6Var.a[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    ih6 ih6VarK = gf6Var.K(i5);
                    xi6 xi6Var2 = oh6.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i13 = 0; i13 < list2.size(); i13++) {
                            ((s96) al6Var).F(i12, list2.get(i13), ih6VarK);
                        }
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    int i14 = gf6Var.a[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var3 = oh6.a;
                    if (list3 != null && !list3.isEmpty()) {
                        al6Var.a(i14, list3);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    oh6.c(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 30:
                    oh6.x(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 31:
                    oh6.D(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 32:
                    oh6.E(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 33:
                    oh6.a(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 34:
                    oh6.b(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 35:
                    oh6.w(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 36:
                    oh6.A(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 37:
                    oh6.C(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 38:
                    oh6.d(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 39:
                    oh6.B(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case PcmRecorder.READ_INTERVAL40MS /* 40 */:
                    oh6.z(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 41:
                    oh6.y(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 42:
                    oh6.v(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 43:
                    oh6.c(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 44:
                    oh6.x(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 45:
                    oh6.D(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 46:
                    oh6.E(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 47:
                    oh6.a(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 48:
                    oh6.b(gf6Var.a[i5], (List) unsafe.getObject(obj, j), al6Var, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 49:
                    int i15 = gf6Var.a[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    ih6 ih6VarK2 = gf6Var.K(i5);
                    xi6 xi6Var4 = oh6.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i16 = 0; i16 < list4.size(); i16++) {
                            ((s96) al6Var).d(i15, list4.get(i16), ih6VarK2);
                        }
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_160_120 /* 50 */:
                    if (unsafe.getObject(obj, j) != null) {
                        ch5.a(gf6Var.L(i5));
                        throw null;
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 51:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.j(i8, B(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_240_180 /* 52 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.B(i8, C(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 53:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.e(i8, I(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_280_210 /* 54 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.K(i8, I(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_IVP_GENERAL /* 55 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.i(i8, D(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 56:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.I(i8, I(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_IVP_TRUNCATED /* 57 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.u(i8, D(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 58:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.c(i8, w(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        x(i8, unsafe.getObject(obj, j), al6Var);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 60:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.F(i8, unsafe.getObject(obj, j), gf6Var.K(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.D(i8, (r86) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 62:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.s(i8, D(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_IVP_NO_ENOUGH_AUDIO /* 63 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.y(i8, D(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case 64:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.n(i8, D(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_MODEL_IS_CREATING /* 65 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.x(i8, I(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_ALREADY_EXIST /* 66 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.p(i8, D(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_NO_GROUP /* 67 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.k(i8, I(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                case SpeechError.TIP_ERROR_GROUP_EMPTY /* 68 */:
                    if (gf6Var.v(obj, i8, i5)) {
                        al6Var.d(i8, unsafe.getObject(obj, j), gf6Var.K(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
                default:
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    map$Entry = map$Entry;
                    break;
            }
        }
        while (map$Entry != null) {
            gf6Var.k.b(al6Var, map$Entry);
            map$Entry = it.hasNext() ? (Map$Entry) it.next() : null;
        }
        ((tb6) obj).zzc.l(al6Var);
    }

    @Override // defpackage.ih6
    public final int c(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.a.length; i4 += 3) {
            int iH = H(i4);
            int[] iArr = this.a;
            int i5 = 1048575 & iH;
            int iG = G(iH);
            int i6 = iArr[i4];
            long j = i5;
            int iHashCode = 37;
            switch (iG) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(sj6.f(obj, j));
                    Charset charset = jc6.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(sj6.g(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = sj6.i(obj, j);
                    Charset charset2 = jc6.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = sj6.i(obj, j);
                    Charset charset3 = jc6.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = sj6.i(obj, j);
                    Charset charset4 = jc6.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = jc6.a(sj6.B(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) sj6.k(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objK = sj6.k(obj, j);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = sj6.i(obj, j);
                    Charset charset5 = jc6.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.h(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = sj6.i(obj, j);
                    Charset charset6 = jc6.a;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objK2 = sj6.k(obj, j);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 18:
                case 19:
                case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case PcmRecorder.READ_INTERVAL40MS /* 40 */:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_160_120 /* 50 */:
                    i = i3 * 53;
                    iFloatToIntBits = sj6.k(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(B(obj, j));
                        Charset charset7 = jc6.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_240_180 /* 52 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(C(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        Charset charset8 = jc6.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_280_210 /* 54 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        Charset charset9 = jc6.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_IVP_GENERAL /* 55 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        Charset charset10 = jc6.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_IVP_TRUNCATED /* 57 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = jc6.a(w(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) sj6.k(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = sj6.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = sj6.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_IVP_NO_ENOUGH_AUDIO /* 63 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_MODEL_IS_CREATING /* 65 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        Charset charset11 = jc6.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_ALREADY_EXIST /* 66 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = D(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_NO_GROUP /* 67 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = I(obj, j);
                        Charset charset12 = jc6.a;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case SpeechError.TIP_ERROR_GROUP_EMPTY /* 68 */:
                    if (v(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = sj6.k(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + ((tb6) obj).zzc.hashCode();
        return this.f ? (iHashCode2 * 53) + ((mb6) obj).zzb.a.hashCode() : iHashCode2;
    }

    @Override // defpackage.ih6
    public final void d(Object obj, byte[] bArr, int i, int i2, z66 z66Var) {
        y(obj, bArr, i, i2, 0, z66Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:142:0x038b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0471  */
    /* JADX WARN: Code duplicated, block: B:276:0x0704 A[PHI: r0
  0x0704: PHI (r0v8 gf6) = 
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v45 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
  (r0v1 gf6)
 binds: [B:18:0x004f, B:274:0x06f7, B:244:0x0633, B:221:0x05a3, B:214:0x0570, B:138:0x036f, B:135:0x0357, B:132:0x033f, B:129:0x0327, B:126:0x030f, B:123:0x02f7, B:120:0x02df, B:117:0x02c7, B:114:0x02ae, B:111:0x0297, B:108:0x0280, B:105:0x0269, B:102:0x0252, B:97:0x0236, B:83:0x01e2, B:85:0x01f0, B:80:0x01c7, B:77:0x01b9, B:74:0x01a3, B:71:0x018d, B:68:0x0176, B:65:0x0168, B:62:0x015a, B:59:0x014b, B:53:0x0120, B:50:0x010c, B:46:0x00ee, B:43:0x00d9, B:40:0x00c3, B:36:0x00b4, B:32:0x00a5, B:29:0x008b, B:25:0x0070, B:21:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.ih6
    public final int e(Object obj) {
        int i;
        int iA;
        int iA2;
        int iB;
        int iA3;
        int iA4;
        int iA5;
        int iZzd;
        int iA6;
        int iM;
        int iL;
        int size;
        int iQ;
        int iA7;
        int iA8;
        int iA9;
        int iB2;
        int iJ;
        int iA10;
        int iA11;
        int iZ;
        int iA12;
        int iA13;
        int iA14;
        int iZzd2;
        int iA15;
        gf6 gf6Var = this;
        Unsafe unsafe = m;
        int i2 = 0;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int iA16 = 0;
        int i6 = 1048575;
        while (i4 < gf6Var.a.length) {
            int iH = gf6Var.H(i4);
            int iG = G(iH);
            int[] iArr = gf6Var.a;
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & i3;
            if (iG <= 17) {
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            int i10 = iH & i3;
            if (iG >= wa6.zzJ.zza()) {
                wa6.zzW.zza();
            }
            int i11 = iA16;
            long j = i10;
            switch (iG) {
                case 0:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iA16 = i11 + p96.a(i7 << 3) + 8;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iA = p96.a(i7 << 3);
                        iA4 = iA + 4;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 2:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        iA2 = p96.a(i7 << 3);
                        iB = p96.b(j2);
                        iA4 = iA2 + iB;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 3:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(obj, j);
                        iA2 = p96.a(i7 << 3);
                        iB = p96.b(j3);
                        iA4 = iA2 + iB;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 4:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        long j4 = unsafe.getInt(obj, j);
                        iA2 = p96.a(i7 << 3);
                        iB = p96.b(j4);
                        iA4 = iA2 + iB;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 5:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iA3 = p96.a(i7 << 3);
                        iA4 = iA3 + 8;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 6:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iA = p96.a(i7 << 3);
                        iA4 = iA + 4;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 7:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iA4 = p96.a(i7 << 3) + 1;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 8:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        int i12 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof r86) {
                            iA5 = p96.a(i12);
                            iZzd = ((r86) object).zzd();
                            iA6 = p96.a(iZzd);
                            iA4 = iA5 + iA6 + iZzd;
                            iA16 = i11 + iA4;
                            gf6Var = this;
                            i4 += 3;
                            i3 = 1048575;
                        } else {
                            iA2 = p96.a(i12);
                            iB = p96.C((String) object);
                            iA4 = iA2 + iB;
                            iA16 = i11 + iA4;
                            gf6Var = this;
                            i4 += 3;
                            i3 = 1048575;
                        }
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 9:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iM = oh6.m(i7, unsafe.getObject(obj, j), gf6Var.K(i4));
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        r86 r86Var = (r86) unsafe.getObject(obj, j);
                        iA5 = p96.a(i7 << 3);
                        iZzd = r86Var.zzd();
                        iA6 = p96.a(iZzd);
                        iA4 = iA5 + iA6 + iZzd;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 11:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        int i13 = unsafe.getInt(obj, j);
                        iA2 = p96.a(i7 << 3);
                        iB = p96.a(i13);
                        iA4 = iA2 + iB;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 12:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        long j5 = unsafe.getInt(obj, j);
                        iA2 = p96.a(i7 << 3);
                        iB = p96.b(j5);
                        iA4 = iA2 + iB;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 13:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iA = p96.a(i7 << 3);
                        iA4 = iA + 4;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 14:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iA3 = p96.a(i7 << 3);
                        iA4 = iA3 + 8;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 15:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        int i14 = unsafe.getInt(obj, j);
                        iA2 = p96.a(i7 << 3);
                        iB = p96.a((i14 >> 31) ^ (i14 + i14));
                        iA4 = iA2 + iB;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 16:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        long j6 = unsafe.getLong(obj, j);
                        iA2 = p96.a(i7 << 3);
                        iB = p96.b((j6 >> 63) ^ (j6 + j6));
                        iA4 = iA2 + iB;
                        iA16 = i11 + iA4;
                        gf6Var = this;
                        i4 += 3;
                        i3 = 1048575;
                    }
                    gf6Var = this;
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 17:
                    if (gf6Var.s(obj, i4, i6, i5, i)) {
                        iM = p96.z(i7, (xe6) unsafe.getObject(obj, j), gf6Var.K(i4));
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    iM = oh6.i(i7, (List) unsafe.getObject(obj, j), false);
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 19:
                    iM = oh6.g(i7, (List) unsafe.getObject(obj, j), false);
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                    List list = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var = oh6.a;
                    if (list.size() == 0) {
                        iL = 0;
                    } else {
                        iL = oh6.l(list) + (list.size() * p96.a(i7 << 3));
                    }
                    iA16 = iL + i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var2 = oh6.a;
                    size = list2.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = oh6.q(list2);
                        iA7 = p96.a(i7 << 3);
                        iB2 = size * iA7;
                        iM = iQ + iB2;
                    }
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var3 = oh6.a;
                    size = list3.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = oh6.k(list3);
                        iA7 = p96.a(i7 << 3);
                        iB2 = size * iA7;
                        iM = iQ + iB2;
                    }
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 23:
                    iM = oh6.i(i7, (List) unsafe.getObject(obj, j), false);
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 24:
                    iM = oh6.g(i7, (List) unsafe.getObject(obj, j), false);
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    List list4 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var4 = oh6.a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM = 0;
                    } else {
                        iM = size2 * (p96.a(i7 << 3) + 1);
                    }
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    List list5 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var5 = oh6.a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iL = 0;
                    } else {
                        iL = p96.a(i7 << 3) * size3;
                        if (list5 instanceof ad6) {
                            ad6 ad6Var = (ad6) list5;
                            for (int i15 = 0; i15 < size3; i15++) {
                                Object objZza = ad6Var.zza();
                                if (objZza instanceof r86) {
                                    int iZzd3 = ((r86) objZza).zzd();
                                    iL += p96.a(iZzd3) + iZzd3;
                                } else {
                                    iL += p96.C((String) objZza);
                                }
                            }
                        } else {
                            for (int i16 = 0; i16 < size3; i16++) {
                                Object obj2 = list5.get(i16);
                                if (obj2 instanceof r86) {
                                    int iZzd4 = ((r86) obj2).zzd();
                                    iL += p96.a(iZzd4) + iZzd4;
                                } else {
                                    iL += p96.C((String) obj2);
                                }
                            }
                        }
                    }
                    iA16 = iL + i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    List list6 = (List) unsafe.getObject(obj, j);
                    ih6 ih6VarK = gf6Var.K(i4);
                    xi6 xi6Var6 = oh6.a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iA8 = 0;
                    } else {
                        iA8 = p96.a(i7 << 3) * size4;
                        for (int i17 = 0; i17 < size4; i17++) {
                            iA8 += p96.B((xe6) list6.get(i17), ih6VarK);
                        }
                    }
                    iA16 = i11 + iA8;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    List list7 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var7 = oh6.a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iA9 = 0;
                    } else {
                        iA9 = size5 * p96.a(i7 << 3);
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int iZzd5 = ((r86) list7.get(i18)).zzd();
                            iA9 += p96.a(iZzd5) + iZzd5;
                        }
                    }
                    iA16 = i11 + iA9;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    List list8 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var8 = oh6.a;
                    size = list8.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = oh6.p(list8);
                        iA7 = p96.a(i7 << 3);
                        iB2 = size * iA7;
                        iM = iQ + iB2;
                    }
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var9 = oh6.a;
                    size = list9.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = oh6.f(list9);
                        iA7 = p96.a(i7 << 3);
                        iB2 = size * iA7;
                        iM = iQ + iB2;
                    }
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 31:
                    iM = oh6.g(i7, (List) unsafe.getObject(obj, j), false);
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 32:
                    iM = oh6.i(i7, (List) unsafe.getObject(obj, j), false);
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var10 = oh6.a;
                    size = list10.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = oh6.n(list10);
                        iA7 = p96.a(i7 << 3);
                        iB2 = size * iA7;
                        iM = iQ + iB2;
                    }
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var11 = oh6.a;
                    size = list11.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = oh6.o(list11);
                        iA7 = p96.a(i7 << 3);
                        iB2 = size * iA7;
                        iM = iQ + iB2;
                    }
                    iA16 = i11 + iM;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 35:
                    iJ = oh6.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 36:
                    iJ = oh6.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 37:
                    iJ = oh6.l((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 38:
                    iJ = oh6.q((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 39:
                    iJ = oh6.k((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case PcmRecorder.READ_INTERVAL40MS /* 40 */:
                    iJ = oh6.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 41:
                    iJ = oh6.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    xi6 xi6Var12 = oh6.a;
                    iJ = list12.size();
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 43:
                    iJ = oh6.p((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 44:
                    iJ = oh6.f((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 45:
                    iJ = oh6.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 46:
                    iJ = oh6.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 47:
                    iJ = oh6.n((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 48:
                    iJ = oh6.o((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = p96.a(i7 << 3);
                        iA11 = p96.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        iA16 = i11 + iA9;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    ih6 ih6VarK2 = gf6Var.K(i4);
                    xi6 xi6Var13 = oh6.a;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZ = 0;
                    } else {
                        iZ = 0;
                        for (int i19 = 0; i19 < size6; i19++) {
                            iZ += p96.z(i7, (xe6) list13.get(i19), ih6VarK2);
                        }
                    }
                    iA16 = i11 + iZ;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_160_120 /* 50 */:
                    fe6 fe6Var = (fe6) unsafe.getObject(obj, j);
                    ch5.a(gf6Var.L(i4));
                    if (!fe6Var.isEmpty()) {
                        Iterator it = fe6Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map$Entry map$Entry = (Map$Entry) it.next();
                            map$Entry.getKey();
                            map$Entry.getValue();
                            throw null;
                        }
                    }
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 51:
                    if (gf6Var.v(obj, i7, i4)) {
                        iA12 = p96.a(i7 << 3);
                        iM = iA12 + 8;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_240_180 /* 52 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        iA13 = p96.a(i7 << 3);
                        iM = iA13 + 4;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 53:
                    if (gf6Var.v(obj, i7, i4)) {
                        long jI = I(obj, j);
                        iQ = p96.a(i7 << 3);
                        iB2 = p96.b(jI);
                        iM = iQ + iB2;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_280_210 /* 54 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        long jI2 = I(obj, j);
                        iQ = p96.a(i7 << 3);
                        iB2 = p96.b(jI2);
                        iM = iQ + iB2;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_IVP_GENERAL /* 55 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        long jD = D(obj, j);
                        iQ = p96.a(i7 << 3);
                        iB2 = p96.b(jD);
                        iM = iQ + iB2;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 56:
                    if (gf6Var.v(obj, i7, i4)) {
                        iA12 = p96.a(i7 << 3);
                        iM = iA12 + 8;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_IVP_TRUNCATED /* 57 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        iA13 = p96.a(i7 << 3);
                        iM = iA13 + 4;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 58:
                    if (gf6Var.v(obj, i7, i4)) {
                        iM = p96.a(i7 << 3) + 1;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        int i20 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof r86) {
                            iA14 = p96.a(i20);
                            iZzd2 = ((r86) object2).zzd();
                            iA15 = p96.a(iZzd2);
                            iM = iA14 + iA15 + iZzd2;
                            iA16 = i11 + iM;
                        } else {
                            iQ = p96.a(i20);
                            iB2 = p96.C((String) object2);
                            iM = iQ + iB2;
                            iA16 = i11 + iM;
                        }
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 60:
                    if (gf6Var.v(obj, i7, i4)) {
                        iM = oh6.m(i7, unsafe.getObject(obj, j), gf6Var.K(i4));
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        r86 r86Var2 = (r86) unsafe.getObject(obj, j);
                        iA14 = p96.a(i7 << 3);
                        iZzd2 = r86Var2.zzd();
                        iA15 = p96.a(iZzd2);
                        iM = iA14 + iA15 + iZzd2;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 62:
                    if (gf6Var.v(obj, i7, i4)) {
                        int iD = D(obj, j);
                        iQ = p96.a(i7 << 3);
                        iB2 = p96.a(iD);
                        iM = iQ + iB2;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_IVP_NO_ENOUGH_AUDIO /* 63 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        long jD2 = D(obj, j);
                        iQ = p96.a(i7 << 3);
                        iB2 = p96.b(jD2);
                        iM = iQ + iB2;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 64:
                    if (gf6Var.v(obj, i7, i4)) {
                        iA13 = p96.a(i7 << 3);
                        iM = iA13 + 4;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_MODEL_IS_CREATING /* 65 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        iA12 = p96.a(i7 << 3);
                        iM = iA12 + 8;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_ALREADY_EXIST /* 66 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        int iD2 = D(obj, j);
                        iQ = p96.a(i7 << 3);
                        iB2 = p96.a((iD2 >> 31) ^ (iD2 + iD2));
                        iM = iQ + iB2;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_NO_GROUP /* 67 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        long jI3 = I(obj, j);
                        iQ = p96.a(i7 << 3);
                        iB2 = p96.b((jI3 >> 63) ^ (jI3 + jI3));
                        iM = iQ + iB2;
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case SpeechError.TIP_ERROR_GROUP_EMPTY /* 68 */:
                    if (gf6Var.v(obj, i7, i4)) {
                        iM = p96.z(i7, (xe6) unsafe.getObject(obj, j), gf6Var.K(i4));
                        iA16 = i11 + iM;
                    } else {
                        iA16 = i11;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                default:
                    iA16 = i11;
                    i4 += 3;
                    i3 = 1048575;
                    break;
            }
        }
        int iA17 = iA16 + ((tb6) obj).zzc.a();
        if (!gf6Var.f) {
            return iA17;
        }
        sa6 sa6Var = ((mb6) obj).zzb;
        int iC = sa6Var.a.c();
        int iA18 = 0;
        while (true) {
            mi6 mi6Var = sa6Var.a;
            if (i2 >= iC) {
                for (Map$Entry map$Entry2 : mi6Var.d()) {
                    iA18 += sa6.a((pa6) map$Entry2.getKey(), map$Entry2.getValue());
                }
                return iA17 + iA18;
            }
            Map$Entry map$EntryG = mi6Var.g(i2);
            iA18 += sa6.a((pa6) ((uh6) map$EntryG).a(), map$EntryG.getValue());
            i2++;
        }
    }

    @Override // defpackage.ih6
    public final void f(Object obj, Object obj2) {
        i(obj);
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iH = H(i);
            int i2 = 1048575 & iH;
            int[] iArr = this.a;
            int iG = G(iH);
            int i3 = iArr[i];
            long j = i2;
            switch (iG) {
                case 0:
                    if (r(obj2, i)) {
                        sj6.t(obj, j, sj6.f(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 1:
                    if (r(obj2, i)) {
                        sj6.u(obj, j, sj6.g(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 2:
                    if (r(obj2, i)) {
                        sj6.w(obj, j, sj6.i(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 3:
                    if (r(obj2, i)) {
                        sj6.w(obj, j, sj6.i(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 4:
                    if (r(obj2, i)) {
                        sj6.v(obj, j, sj6.h(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 5:
                    if (r(obj2, i)) {
                        sj6.w(obj, j, sj6.i(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 6:
                    if (r(obj2, i)) {
                        sj6.v(obj, j, sj6.h(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 7:
                    if (r(obj2, i)) {
                        sj6.r(obj, j, sj6.B(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 8:
                    if (r(obj2, i)) {
                        sj6.x(obj, j, sj6.k(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 9:
                    j(obj, obj2, i);
                    break;
                case 10:
                    if (r(obj2, i)) {
                        sj6.x(obj, j, sj6.k(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 11:
                    if (r(obj2, i)) {
                        sj6.v(obj, j, sj6.h(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 12:
                    if (r(obj2, i)) {
                        sj6.v(obj, j, sj6.h(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 13:
                    if (r(obj2, i)) {
                        sj6.v(obj, j, sj6.h(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 14:
                    if (r(obj2, i)) {
                        sj6.w(obj, j, sj6.i(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 15:
                    if (r(obj2, i)) {
                        sj6.v(obj, j, sj6.h(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 16:
                    if (r(obj2, i)) {
                        sj6.w(obj, j, sj6.i(obj2, j));
                        l(obj, i);
                    }
                    break;
                case 17:
                    j(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case PcmRecorder.READ_INTERVAL40MS /* 40 */:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    hc6 hc6VarB = (hc6) sj6.k(obj, j);
                    hc6 hc6Var = (hc6) sj6.k(obj2, j);
                    int size = hc6VarB.size();
                    int size2 = hc6Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!hc6VarB.e()) {
                            hc6VarB = hc6VarB.b(size2 + size);
                        }
                        hc6VarB.addAll(hc6Var);
                    }
                    if (size > 0) {
                        hc6Var = hc6VarB;
                    }
                    sj6.x(obj, j, hc6Var);
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_160_120 /* 50 */:
                    xi6 xi6Var = oh6.a;
                    sj6.x(obj, j, ie6.a(sj6.k(obj, j), sj6.k(obj2, j)));
                    break;
                case 51:
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_240_180 /* 52 */:
                case 53:
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_280_210 /* 54 */:
                case SpeechError.TIP_ERROR_IVP_GENERAL /* 55 */:
                case 56:
                case SpeechError.TIP_ERROR_IVP_TRUNCATED /* 57 */:
                case 58:
                case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                    if (v(obj2, i3, i)) {
                        sj6.x(obj, j, sj6.k(obj2, j));
                        m(obj, i3, i);
                    }
                    break;
                case 60:
                    k(obj, obj2, i);
                    break;
                case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                case 62:
                case SpeechError.TIP_ERROR_IVP_NO_ENOUGH_AUDIO /* 63 */:
                case 64:
                case SpeechError.TIP_ERROR_MODEL_IS_CREATING /* 65 */:
                case SpeechError.TIP_ERROR_ALREADY_EXIST /* 66 */:
                case SpeechError.TIP_ERROR_NO_GROUP /* 67 */:
                    if (v(obj2, i3, i)) {
                        sj6.x(obj, j, sj6.k(obj2, j));
                        m(obj, i3, i);
                    }
                    break;
                case SpeechError.TIP_ERROR_GROUP_EMPTY /* 68 */:
                    k(obj, obj2, i);
                    break;
            }
        }
        oh6.u(this.j, obj, obj2);
        if (this.f) {
            oh6.t(this.k, obj, obj2);
        }
    }

    @Override // defpackage.ih6
    public final boolean g(Object obj, Object obj2) {
        boolean zE;
        for (int i = 0; i < this.a.length; i += 3) {
            int iH = H(i);
            long j = iH & 1048575;
            switch (G(iH)) {
                case 0:
                    if (!p(obj, obj2, i) || Double.doubleToLongBits(sj6.f(obj, j)) != Double.doubleToLongBits(sj6.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!p(obj, obj2, i) || Float.floatToIntBits(sj6.g(obj, j)) != Float.floatToIntBits(sj6.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!p(obj, obj2, i) || sj6.i(obj, j) != sj6.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!p(obj, obj2, i) || sj6.i(obj, j) != sj6.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!p(obj, obj2, i) || sj6.h(obj, j) != sj6.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!p(obj, obj2, i) || sj6.i(obj, j) != sj6.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!p(obj, obj2, i) || sj6.h(obj, j) != sj6.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!p(obj, obj2, i) || sj6.B(obj, j) != sj6.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!p(obj, obj2, i) || !oh6.e(sj6.k(obj, j), sj6.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!p(obj, obj2, i) || !oh6.e(sj6.k(obj, j), sj6.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!p(obj, obj2, i) || !oh6.e(sj6.k(obj, j), sj6.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!p(obj, obj2, i) || sj6.h(obj, j) != sj6.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!p(obj, obj2, i) || sj6.h(obj, j) != sj6.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!p(obj, obj2, i) || sj6.h(obj, j) != sj6.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!p(obj, obj2, i) || sj6.i(obj, j) != sj6.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!p(obj, obj2, i) || sj6.h(obj, j) != sj6.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!p(obj, obj2, i) || sj6.i(obj, j) != sj6.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!p(obj, obj2, i) || !oh6.e(sj6.k(obj, j), sj6.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case PcmRecorder.READ_INTERVAL40MS /* 40 */:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zE = oh6.e(sj6.k(obj, j), sj6.k(obj2, j));
                    break;
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_160_120 /* 50 */:
                    zE = oh6.e(sj6.k(obj, j), sj6.k(obj2, j));
                    break;
                case 51:
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_240_180 /* 52 */:
                case 53:
                case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_280_210 /* 54 */:
                case SpeechError.TIP_ERROR_IVP_GENERAL /* 55 */:
                case 56:
                case SpeechError.TIP_ERROR_IVP_TRUNCATED /* 57 */:
                case 58:
                case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                case 60:
                case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                case 62:
                case SpeechError.TIP_ERROR_IVP_NO_ENOUGH_AUDIO /* 63 */:
                case 64:
                case SpeechError.TIP_ERROR_MODEL_IS_CREATING /* 65 */:
                case SpeechError.TIP_ERROR_ALREADY_EXIST /* 66 */:
                case SpeechError.TIP_ERROR_NO_GROUP /* 67 */:
                case SpeechError.TIP_ERROR_GROUP_EMPTY /* 68 */:
                    long jE = E(i) & 1048575;
                    if (sj6.h(obj, jE) != sj6.h(obj2, jE) || !oh6.e(sj6.k(obj, j), sj6.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zE) {
                return false;
            }
        }
        if (!((tb6) obj).zzc.equals(((tb6) obj2).zzc)) {
            return false;
        }
        if (this.f) {
            return ((mb6) obj).zzb.equals(((mb6) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b3 A[LOOP:1: B:45:0x00a2->B:50:0x00b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7 A[SYNTHETIC] */
    @Override // defpackage.ih6
    public final boolean h(Object obj) {
        int i;
        int i2;
        List list;
        ih6 ih6VarK;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < this.h) {
            int[] iArr = this.g;
            int[] iArr2 = this.a;
            int i7 = iArr[i4];
            int i8 = iArr2[i7];
            int iH = this.H(i7);
            int i9 = this.a[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i5 = m.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i6;
                i2 = i5;
            }
            gf6 gf6Var = this;
            Object obj2 = obj;
            if ((268435456 & iH) != 0 && !gf6Var.s(obj2, i7, i, i2, i11)) {
                return false;
            }
            int iG = G(iH);
            if (iG == 9 || iG == 17) {
                if (gf6Var.s(obj2, i7, i, i2, i11) && !t(obj2, iH, gf6Var.K(i7))) {
                    return false;
                }
            } else if (iG == 27) {
                list = (List) sj6.k(obj2, iH & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    ih6VarK = gf6Var.K(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!ih6VarK.h(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iG == 60 || iG == 68) {
                if (gf6Var.v(obj2, i8, i7) && !t(obj2, iH, gf6Var.K(i7))) {
                    return false;
                }
            } else if (iG == 49) {
                list = (List) sj6.k(obj2, iH & 1048575);
                if (list.isEmpty()) {
                    ih6VarK = gf6Var.K(i7);
                    while (i3 < list.size()) {
                        if (!ih6VarK.h(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iG == 50 && !((fe6) sj6.k(obj2, iH & 1048575)).isEmpty()) {
                ch5.a(gf6Var.L(i7));
                throw null;
            }
            i4++;
            this = gf6Var;
            obj = obj2;
            i6 = i;
            i5 = i2;
        }
        return !this.f || ((mb6) obj).zzb.k();
    }

    public final void j(Object obj, Object obj2, int i) {
        if (r(obj2, i)) {
            int iH = H(i) & 1048575;
            Unsafe unsafe = m;
            long j = iH;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            ih6 ih6VarK = K(i);
            if (!r(obj, i)) {
                if (u(object)) {
                    Object objQ = ih6VarK.q();
                    ih6VarK.f(objQ, object);
                    unsafe.putObject(obj, j, objQ);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                l(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!u(object2)) {
                Object objQ2 = ih6VarK.q();
                ih6VarK.f(objQ2, object2);
                unsafe.putObject(obj, j, objQ2);
                object2 = objQ2;
            }
            ih6VarK.f(object2, object);
        }
    }

    public final void k(Object obj, Object obj2, int i) {
        int i2 = this.a[i];
        if (v(obj2, i2, i)) {
            int iH = H(i) & 1048575;
            Unsafe unsafe = m;
            long j = iH;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2.toString());
            }
            ih6 ih6VarK = K(i);
            if (!v(obj, i2, i)) {
                if (u(object)) {
                    Object objQ = ih6VarK.q();
                    ih6VarK.f(objQ, object);
                    unsafe.putObject(obj, j, objQ);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                m(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!u(object2)) {
                Object objQ2 = ih6VarK.q();
                ih6VarK.f(objQ2, object2);
                unsafe.putObject(obj, j, objQ2);
                object2 = objQ2;
            }
            ih6VarK.f(object2, object);
        }
    }

    public final void l(Object obj, int i) {
        int iE = E(i);
        long j = 1048575 & iE;
        if (j == 1048575) {
            return;
        }
        sj6.v(obj, j, (1 << (iE >>> 20)) | sj6.h(obj, j));
    }

    public final void m(Object obj, int i, int i2) {
        sj6.v(obj, E(i2) & 1048575, i);
    }

    public final void n(Object obj, int i, Object obj2) {
        m.putObject(obj, H(i) & 1048575, obj2);
        l(obj, i);
    }

    public final void o(Object obj, int i, int i2, Object obj2) {
        m.putObject(obj, H(i2) & 1048575, obj2);
        m(obj, i, i2);
    }

    public final boolean p(Object obj, Object obj2, int i) {
        return r(obj, i) == r(obj2, i);
    }

    @Override // defpackage.ih6
    public final Object q() {
        return ((tb6) this.e).n();
    }

    public final boolean r(Object obj, int i) {
        int iE = E(i);
        long j = iE & 1048575;
        if (j != 1048575) {
            return ((1 << (iE >>> 20)) & sj6.h(obj, j)) != 0;
        }
        int iH = H(i);
        long j2 = iH & 1048575;
        switch (G(iH)) {
            case 0:
                return Double.doubleToRawLongBits(sj6.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(sj6.g(obj, j2)) != 0;
            case 2:
                return sj6.i(obj, j2) != 0;
            case 3:
                return sj6.i(obj, j2) != 0;
            case 4:
                return sj6.h(obj, j2) != 0;
            case 5:
                return sj6.i(obj, j2) != 0;
            case 6:
                return sj6.h(obj, j2) != 0;
            case 7:
                return sj6.B(obj, j2);
            case 8:
                Object objK = sj6.k(obj, j2);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof r86) {
                    return !r86.zzb.equals(objK);
                }
                ce4.a();
                return false;
            case 9:
                return sj6.k(obj, j2) != null;
            case 10:
                return !r86.zzb.equals(sj6.k(obj, j2));
            case 11:
                return sj6.h(obj, j2) != 0;
            case 12:
                return sj6.h(obj, j2) != 0;
            case 13:
                return sj6.h(obj, j2) != 0;
            case 14:
                return sj6.i(obj, j2) != 0;
            case 15:
                return sj6.h(obj, j2) != 0;
            case 16:
                return sj6.i(obj, j2) != 0;
            case 17:
                return sj6.k(obj, j2) != null;
            default:
                ce4.a();
                return false;
        }
    }

    public final boolean s(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return r(obj, i);
        }
        return (i3 & i4) != 0;
    }

    public final boolean v(Object obj, int i, int i2) {
        return sj6.h(obj, (long) (E(i2) & 1048575)) == i;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:109:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:126:0x0353  */
    /* JADX WARN: Code duplicated, block: B:138:0x0398  */
    /* JADX WARN: Code duplicated, block: B:139:0x039b  */
    /* JADX WARN: Code duplicated, block: B:169:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:172:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:178:0x0526  */
    /* JADX WARN: Code duplicated, block: B:180:0x053b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0544  */
    /* JADX WARN: Code duplicated, block: B:187:0x0554  */
    /* JADX WARN: Code duplicated, block: B:189:0x0557  */
    /* JADX WARN: Code duplicated, block: B:191:0x0574  */
    /* JADX WARN: Code duplicated, block: B:193:0x057e A[LOOP:1: B:190:0x0572->B:193:0x057e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:199:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:201:0x05be  */
    /* JADX WARN: Code duplicated, block: B:203:0x05cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x05e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:217:0x0606  */
    /* JADX WARN: Code duplicated, block: B:219:0x0613 A[LOOP:3: B:218:0x0611->B:219:0x0613, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x062a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x062c  */
    /* JADX WARN: Code duplicated, block: B:227:0x063f  */
    /* JADX WARN: Code duplicated, block: B:229:0x0647 A[LOOP:4: B:226:0x063d->B:229:0x0647, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x0659  */
    /* JADX WARN: Code duplicated, block: B:233:0x0665  */
    /* JADX WARN: Code duplicated, block: B:234:0x066c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x066e  */
    /* JADX WARN: Code duplicated, block: B:238:0x0681 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x0683  */
    /* JADX WARN: Code duplicated, block: B:241:0x0691  */
    /* JADX WARN: Code duplicated, block: B:243:0x06a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:246:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:250:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:251:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:254:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:257:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:260:0x0700  */
    /* JADX WARN: Code duplicated, block: B:261:0x0707  */
    /* JADX WARN: Code duplicated, block: B:263:0x0717  */
    /* JADX WARN: Code duplicated, block: B:265:0x071f  */
    /* JADX WARN: Code duplicated, block: B:267:0x0723 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x0725  */
    /* JADX WARN: Code duplicated, block: B:269:0x072b  */
    /* JADX WARN: Code duplicated, block: B:272:0x0735  */
    /* JADX WARN: Code duplicated, block: B:274:0x073d  */
    /* JADX WARN: Code duplicated, block: B:276:0x0745  */
    /* JADX WARN: Code duplicated, block: B:278:0x0749 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:290:0x077b  */
    /* JADX WARN: Code duplicated, block: B:292:0x0785  */
    /* JADX WARN: Code duplicated, block: B:294:0x0795  */
    /* JADX WARN: Code duplicated, block: B:297:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:298:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:300:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:302:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:304:0x07d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x07da  */
    /* JADX WARN: Code duplicated, block: B:306:0x07de  */
    /* JADX WARN: Code duplicated, block: B:309:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:311:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:313:0x07fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:322:0x081c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0824 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:325:0x0826  */
    /* JADX WARN: Code duplicated, block: B:326:0x082a  */
    /* JADX WARN: Code duplicated, block: B:328:0x0832  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:331:0x083f  */
    /* JADX WARN: Code duplicated, block: B:333:0x0847  */
    /* JADX WARN: Code duplicated, block: B:335:0x084f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:339:0x085d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:349:0x0886  */
    /* JADX WARN: Code duplicated, block: B:351:0x0894  */
    /* JADX WARN: Code duplicated, block: B:353:0x08a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:359:0x08b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:363:0x08be  */
    /* JADX WARN: Code duplicated, block: B:365:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:367:0x08d9 A[LOOP:10: B:366:0x08d7->B:367:0x08d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:372:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:374:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:376:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:378:0x0907 A[LOOP:11: B:375:0x08fd->B:378:0x0907, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:379:0x0911  */
    /* JADX WARN: Code duplicated, block: B:381:0x091f  */
    /* JADX WARN: Code duplicated, block: B:383:0x092d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:389:0x093b  */
    /* JADX WARN: Code duplicated, block: B:394:0x0949  */
    /* JADX WARN: Code duplicated, block: B:396:0x0957  */
    /* JADX WARN: Code duplicated, block: B:397:0x095d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:398:0x095f  */
    /* JADX WARN: Code duplicated, block: B:399:0x096c  */
    /* JADX WARN: Code duplicated, block: B:401:0x097c  */
    /* JADX WARN: Code duplicated, block: B:403:0x098a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:409:0x0998 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:413:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:415:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:417:0x09c4 A[LOOP:12: B:416:0x09c2->B:417:0x09c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:422:0x09db  */
    /* JADX WARN: Code duplicated, block: B:424:0x09de  */
    /* JADX WARN: Code duplicated, block: B:426:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:428:0x09f9 A[LOOP:13: B:425:0x09ef->B:428:0x09f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:430:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:432:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:434:0x0a27 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:440:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:442:0x0a3c A[PHI: r2 r3 r4 r7 r10 r13 r14 r19 r27
  0x0a3c: PHI (r2v137 byte[]) = (r2v112 byte[]), (r2v113 byte[]), (r2v114 byte[]), (r2v119 byte[]), (r2v127 byte[]), (r2v132 byte[]), (r2v142 byte[]) binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]
  0x0a3c: PHI (r3v136 z66) = (r3v103 z66), (r3v104 z66), (r3v105 z66), (r3v107 z66), (r3v111 z66), (r3v129 z66), (r3v141 z66) binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]
  0x0a3c: PHI (r4v129 int) = (r4v98 int), (r4v99 int), (r4v100 int), (r4v112 int), (r4v118 int), (r4v124 int), (r4v134 int) binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]
  0x0a3c: PHI (r7v115 int) = (r7v89 int), (r7v90 int), (r7v91 int), (r7v93 int), (r7v102 int), (r7v114 int), (r7v120 int) binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]
  0x0a3c: PHI (r10v59 'this' gf6) = 
  (r10v26 'this' gf6)
  (r10v27 'this' gf6)
  (r10v28 'this' gf6)
  (r10v33 'this' gf6)
  (r35v0 'this' gf6 A[IMMUTABLE_TYPE, THIS])
  (r10v55 'this' gf6)
  (r10v63 'this' gf6)
 binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]
  0x0a3c: PHI (r13v35 int) = (r13v2 int), (r13v2 int), (r13v2 int), (r13v2 int), (r13v27 int), (r13v2 int), (r13v2 int) binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]
  0x0a3c: PHI (r14v65 int) = (r14v45 int), (r14v46 int), (r14v47 int), (r14v49 int), (r14v55 int), (r14v64 int), (r14v68 int) binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]
  0x0a3c: PHI (r19v59 sun.misc.Unsafe) = 
  (r19v36 sun.misc.Unsafe)
  (r19v37 sun.misc.Unsafe)
  (r19v38 sun.misc.Unsafe)
  (r19v43 sun.misc.Unsafe)
  (r19v49 sun.misc.Unsafe)
  (r19v54 sun.misc.Unsafe)
  (r19v62 sun.misc.Unsafe)
 binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]
  0x0a3c: PHI (r27v35 int) = (r27v12 int), (r27v13 int), (r27v14 int), (r27v19 int), (r27v25 int), (r14v1 int), (r27v38 int) binds: [B:441:0x0a3a, B:423:0x09dc, B:409:0x0998, B:348:0x0880, B:291:0x0781, B:212:0x05e7, B:198:0x05a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:449:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:455:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:459:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:461:0x0ab8 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:462:0x0ac1 A[PHI: r7 r12 r13 r30
  0x0ac1: PHI (r7v85 byte[]) = (r7v68 byte[]), (r7v87 byte[]) binds: [B:494:0x0bca, B:461:0x0ab8] A[DONT_GENERATE, DONT_INLINE]
  0x0ac1: PHI (r12v56 z66) = (r12v40 z66), (r12v57 z66) binds: [B:494:0x0bca, B:461:0x0ab8] A[DONT_GENERATE, DONT_INLINE]
  0x0ac1: PHI (r13v21 int) = (r13v13 int), (r13v22 int) binds: [B:494:0x0bca, B:461:0x0ab8] A[DONT_GENERATE, DONT_INLINE]
  0x0ac1: PHI (r30v22 int) = (r30v15 int), (r30v23 int) binds: [B:494:0x0bca, B:461:0x0ab8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:463:0x0ac5  */
    /* JADX WARN: Code duplicated, block: B:465:0x0ac8  */
    /* JADX WARN: Code duplicated, block: B:467:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:469:0x0af6  */
    /* JADX WARN: Code duplicated, block: B:472:0x0b17  */
    /* JADX WARN: Code duplicated, block: B:474:0x0b1f  */
    /* JADX WARN: Code duplicated, block: B:475:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:477:0x0b3c  */
    /* JADX WARN: Code duplicated, block: B:483:0x0b60  */
    /* JADX WARN: Code duplicated, block: B:485:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:486:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:488:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:489:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:491:0x0b94  */
    /* JADX WARN: Code duplicated, block: B:492:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:493:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:495:0x0bcc  */
    /* JADX WARN: Code duplicated, block: B:497:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:498:0x0bda  */
    /* JADX WARN: Code duplicated, block: B:507:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:509:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:511:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:512:0x0c1f  */
    /* JADX WARN: Code duplicated, block: B:515:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:517:0x0c3c  */
    /* JADX WARN: Code duplicated, block: B:518:0x0c4d  */
    /* JADX WARN: Code duplicated, block: B:520:0x0c5b  */
    /* JADX WARN: Code duplicated, block: B:521:0x0c6c  */
    /* JADX WARN: Code duplicated, block: B:523:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:524:0x0c8a  */
    /* JADX WARN: Code duplicated, block: B:526:0x0c97  */
    /* JADX WARN: Code duplicated, block: B:527:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:529:0x0cb6  */
    /* JADX WARN: Code duplicated, block: B:530:0x0ccc  */
    /* JADX WARN: Code duplicated, block: B:532:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:533:0x0cf0 A[PHI: r7 r12 r13 r19 r30
  0x0cf0: PHI (r7v84 byte[]) = 
  (r7v57 byte[])
  (r7v58 byte[])
  (r7v60 byte[])
  (r7v62 byte[])
  (r7v63 byte[])
  (r7v64 byte[])
  (r7v67 byte[])
  (r7v70 byte[])
  (r7v76 byte[])
  (r7v85 byte[])
 binds: [B:531:0x0cd8, B:528:0x0cb4, B:525:0x0c95, B:522:0x0c77, B:519:0x0c59, B:516:0x0c3a, B:508:0x0c10, B:492:0x0bb3, B:471:0x0b0e, B:462:0x0ac1] A[DONT_GENERATE, DONT_INLINE]
  0x0cf0: PHI (r12v55 z66) = 
  (r12v32 z66)
  (r12v33 z66)
  (r12v34 z66)
  (r12v35 z66)
  (r12v36 z66)
  (r12v37 z66)
  (r12v39 z66)
  (r12v42 z66)
  (r12v48 z66)
  (r12v56 z66)
 binds: [B:531:0x0cd8, B:528:0x0cb4, B:525:0x0c95, B:522:0x0c77, B:519:0x0c59, B:516:0x0c3a, B:508:0x0c10, B:492:0x0bb3, B:471:0x0b0e, B:462:0x0ac1] A[DONT_GENERATE, DONT_INLINE]
  0x0cf0: PHI (r13v20 int) = 
  (r13v5 int)
  (r13v6 int)
  (r13v7 int)
  (r13v8 int)
  (r13v9 int)
  (r13v10 int)
  (r13v12 int)
  (r13v14 int)
  (r13v16 int)
  (r13v21 int)
 binds: [B:531:0x0cd8, B:528:0x0cb4, B:525:0x0c95, B:522:0x0c77, B:519:0x0c59, B:516:0x0c3a, B:508:0x0c10, B:492:0x0bb3, B:471:0x0b0e, B:462:0x0ac1] A[DONT_GENERATE, DONT_INLINE]
  0x0cf0: PHI (r19v33 sun.misc.Unsafe) = 
  (r19v13 sun.misc.Unsafe)
  (r19v14 sun.misc.Unsafe)
  (r19v15 sun.misc.Unsafe)
  (r19v16 sun.misc.Unsafe)
  (r19v17 sun.misc.Unsafe)
  (r19v18 sun.misc.Unsafe)
  (r19v20 sun.misc.Unsafe)
  (r19v25 sun.misc.Unsafe)
  (r19v28 sun.misc.Unsafe)
  (r19v34 sun.misc.Unsafe)
 binds: [B:531:0x0cd8, B:528:0x0cb4, B:525:0x0c95, B:522:0x0c77, B:519:0x0c59, B:516:0x0c3a, B:508:0x0c10, B:492:0x0bb3, B:471:0x0b0e, B:462:0x0ac1] A[DONT_GENERATE, DONT_INLINE]
  0x0cf0: PHI (r30v21 int) = 
  (r30v7 int)
  (r30v8 int)
  (r30v9 int)
  (r30v10 int)
  (r30v11 int)
  (r30v12 int)
  (r30v14 int)
  (r30v16 int)
  (r30v18 int)
  (r30v22 int)
 binds: [B:531:0x0cd8, B:528:0x0cb4, B:525:0x0c95, B:522:0x0c77, B:519:0x0c59, B:516:0x0c3a, B:508:0x0c10, B:492:0x0bb3, B:471:0x0b0e, B:462:0x0ac1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:542:0x0d23  */
    /* JADX WARN: Code duplicated, block: B:544:0x0d2d  */
    /* JADX WARN: Code duplicated, block: B:546:0x0d39  */
    /* JADX WARN: Code duplicated, block: B:548:0x0d49  */
    /* JADX WARN: Code duplicated, block: B:549:0x0d5b  */
    /* JADX WARN: Code duplicated, block: B:581:0x0cf3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x01db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:588:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x03b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x03e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x043c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x04cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x05d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x05ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0624 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0775 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x076f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x075f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x0759 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x0816 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x080c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x087a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x0874 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x086e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x0868 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x08ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x08a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x08b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x08e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x0937 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0931 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x0940 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0994 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x098e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x099c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x09d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x0a31 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0a2b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x0a57 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x0a3f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0a78 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x0378 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x03a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0402 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x0428 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x044a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x047b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x0375 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x0375 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x051d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x050d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x0d04 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x04c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x0a50 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:0x0a75 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:0x0591 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x0596 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x0655 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x06e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:0x06d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x0765 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x0751 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:0x074b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x0812 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x0801 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x07fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x0812 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:720:0x0855 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:0x0851 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x0814 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:0x0a07 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:733:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:735:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:0x0298 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:740:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:741:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0247  */
    /* JADX WARN: Code duplicated, block: B:78:0x024f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0253  */
    /* JADX WARN: Code duplicated, block: B:81:0x025b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0268  */
    /* JADX WARN: Code duplicated, block: B:86:0x0272  */
    /* JADX WARN: Code duplicated, block: B:88:0x027a A[LOOP:14: B:84:0x026e->B:88:0x027a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x028a  */
    /* JADX WARN: Code duplicated, block: B:96:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a9 A[LOOP:16: B:94:0x029d->B:98:0x02a9, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final int y(Object obj, byte[] bArr, int i, int i2, int i3, z66 z66Var) {
        gf6 gf6Var;
        Unsafe unsafe;
        int i4;
        int i5;
        int iF;
        z66 z66Var2;
        int i6;
        int i7;
        int i8;
        int i9;
        da6 da6Var;
        xi6 xi6Var;
        qb6 qb6VarB;
        boolean z;
        int[] iArr;
        int i10;
        int i11;
        int iG;
        long j;
        int i12;
        int i13;
        int i14;
        int i15;
        byte[] bArr2;
        z66 z66Var3;
        Unsafe unsafe2;
        Object obj2;
        int i16;
        int i17;
        int i18;
        int i19;
        Unsafe unsafe3;
        int iM;
        Object obj3;
        Object obj4;
        byte[] bArr3;
        int iM2;
        boolean z2;
        int i20;
        int i21;
        int length;
        int i22;
        char[] cArr;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        byte b;
        int i28;
        byte b2;
        int i29;
        byte b3;
        Object obj5;
        Unsafe unsafe4;
        int i30;
        Unsafe unsafe5;
        z66 z66Var4;
        int i31;
        int i32;
        int iA;
        int iJ;
        int i33;
        int i34;
        Unsafe unsafe6;
        Object obj6;
        int i35;
        hc6 hc6VarB;
        int i36;
        int i37;
        gf6 gf6Var2;
        Unsafe unsafe7;
        Object object;
        Unsafe unsafe8;
        long j2;
        int i38;
        int i39;
        byte[] bArr4;
        int iM3;
        boolean z3;
        int iJ2;
        int i40;
        int i41;
        byte[] bArr5;
        z66 z66Var5;
        int i42;
        int iA2;
        int i43;
        bc6 bc6VarJ;
        long j3;
        Unsafe unsafe9;
        hc6 hc6VarB2;
        hc6 hc6Var;
        byte[] bArr6;
        int i44;
        z66 z66Var6;
        int i45;
        int iJ3;
        int i46;
        int i47;
        ya6 ya6Var;
        int iJ4;
        ya6 ya6Var2;
        int i48;
        int i49;
        int i50;
        z66 z66Var7;
        int i51;
        vb6 vb6Var;
        int iJ5;
        vb6 vb6Var2;
        int i52;
        int i53;
        int i54;
        int i55;
        int iJ6;
        int i56;
        int i57;
        int i58;
        int iJ7;
        int i59;
        z66 z66Var8;
        int i60;
        int i61;
        int iJ8;
        int i62;
        int iJ9;
        int i63;
        int i64;
        int i65;
        int i66;
        int iG2;
        bc6 bc6VarJ2;
        xi6 xi6Var2;
        int i67;
        int i68;
        Iterator it;
        Object objS;
        int iIntValue;
        int size;
        Object objS2;
        int i69;
        int i70;
        Integer num;
        int iIntValue2;
        z66 z66Var9;
        vb6 vb6Var3;
        int iJ10;
        int iJ11;
        vb6 vb6Var4;
        int iJ12;
        int i71;
        int i72;
        int i73;
        ih6 ih6VarK;
        int iD;
        int i74;
        int iJ13;
        this = this;
        Object obj7 = obj;
        byte[] bArr7 = bArr;
        i2 = i2;
        z66 z66Var10 = z66Var;
        i(obj7);
        Unsafe unsafe10 = m;
        int i75 = 0;
        int iJ14 = i;
        int i76 = 0;
        int i77 = 0;
        int i78 = 0;
        int i79 = -1;
        int i80 = 1048575;
        while (true) {
            if (iJ14 < i2) {
                int iK = iJ14 + 1;
                int i81 = bArr7[iJ14];
                if (i81 < 0) {
                    iK = d76.k(i81, bArr7, iK, z66Var10);
                    i81 = z66Var10.a;
                }
                int i82 = iK;
                i78 = i81;
                int i83 = (i78 == true ? 1 : 0) >>> 3;
                int i84 = this.c;
                if (i83 > i79) {
                    iF = (i83 < i84 || i83 > this.d) ? -1 : this.F(i83, i76 / 3);
                } else {
                    if (i83 < i84 || i83 > this.d) {
                        i5 = -1;
                        i76 = -1;
                    } else {
                        iF = this.F(i83, i75);
                    }
                    if (i76 == i5) {
                        z = (i78 == true ? 1 : 0) & 7;
                        iArr = this.a;
                        i10 = i75;
                        i11 = iArr[i76 + 1];
                        iG = G(i11);
                        j = i11 & 1048575;
                        i79 = i83;
                        if (iG <= 17) {
                            int i85 = iArr[i76 + 2];
                            i12 = 1 << (i85 >>> 20);
                            i13 = i85 & 1048575;
                            if (i13 != i80) {
                                i34 = 1048575;
                                if (i80 != 1048575) {
                                    unsafe10.putInt(obj7, i80, i77);
                                    i34 = 1048575;
                                }
                                if (i13 == i34) {
                                    i14 = i10;
                                } else {
                                    i14 = unsafe10.getInt(obj7, i13);
                                }
                                i15 = i13;
                            } else {
                                i14 = i77;
                                i15 = i80;
                            }
                            switch (iG) {
                                case 0:
                                    bArr2 = bArr;
                                    unsafe2 = unsafe10;
                                    obj2 = obj7;
                                    i16 = i14;
                                    i18 = i82;
                                    i17 = i15;
                                    z66Var3 = z66Var;
                                    if (z == 1) {
                                        i19 = i18 + 8;
                                        i77 = i16 | i12;
                                        sj6.t(obj2, j, Double.longBitsToDouble(d76.q(bArr2, i18)));
                                        obj7 = obj2;
                                        unsafe10 = unsafe2;
                                        iJ14 = i19;
                                        z66Var10 = z66Var3;
                                        bArr7 = bArr2;
                                        i80 = i17;
                                        i75 = 0;
                                        i2 = i2;
                                    } else {
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 1:
                                    bArr2 = bArr;
                                    unsafe2 = unsafe10;
                                    obj2 = obj7;
                                    i16 = i14;
                                    i18 = i82;
                                    i17 = i15;
                                    z66Var3 = z66Var;
                                    if (z == 5) {
                                        i19 = i18 + 4;
                                        i77 = i16 | i12;
                                        sj6.u(obj2, j, Float.intBitsToFloat(d76.c(bArr2, i18)));
                                        obj7 = obj2;
                                        unsafe10 = unsafe2;
                                        iJ14 = i19;
                                        z66Var10 = z66Var3;
                                        bArr7 = bArr2;
                                        i80 = i17;
                                        i75 = 0;
                                        i2 = i2;
                                    } else {
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    bArr2 = bArr;
                                    unsafe3 = unsafe10;
                                    obj2 = obj7;
                                    i16 = i14;
                                    i18 = i82;
                                    i17 = i15;
                                    z66Var3 = z66Var;
                                    if (z == 0) {
                                        i77 = i16 | i12;
                                        iM = d76.m(bArr2, i18, z66Var3);
                                        obj7 = obj2;
                                        unsafe10 = unsafe3;
                                        unsafe10.putLong(obj7, j, z66Var3.b);
                                        i2 = i2;
                                        z66Var10 = z66Var3;
                                        iJ14 = iM;
                                        bArr7 = bArr2;
                                        i76 = i76;
                                        i80 = i17;
                                        i79 = i79;
                                        i75 = 0;
                                    } else {
                                        unsafe2 = unsafe3;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    bArr2 = bArr;
                                    unsafe3 = unsafe10;
                                    obj2 = obj7;
                                    i16 = i14;
                                    i18 = i82;
                                    i17 = i15;
                                    z66Var3 = z66Var;
                                    if (z == 0) {
                                        i77 = i16 | i12;
                                        iJ14 = d76.j(bArr2, i18, z66Var3);
                                        unsafe3.putInt(obj2, j, z66Var3.a);
                                        obj7 = obj2;
                                        z66Var10 = z66Var3;
                                        bArr7 = bArr2;
                                        unsafe10 = unsafe3;
                                        i76 = i76;
                                        i80 = i17;
                                        i79 = i79;
                                        i75 = 0;
                                    } else {
                                        unsafe2 = unsafe3;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    unsafe3 = unsafe10;
                                    obj3 = obj7;
                                    i16 = i14;
                                    i18 = i82;
                                    i17 = i15;
                                    z66Var3 = z66Var;
                                    if (z == 1) {
                                        iM = i18 + 8;
                                        i77 = i16 | i12;
                                        long jQ = d76.q(bArr, i18);
                                        obj7 = obj3;
                                        bArr2 = bArr;
                                        unsafe10 = unsafe3;
                                        unsafe10.putLong(obj7, j, jQ);
                                        i2 = i2;
                                        z66Var10 = z66Var3;
                                        iJ14 = iM;
                                        bArr7 = bArr2;
                                        i76 = i76;
                                        i80 = i17;
                                        i79 = i79;
                                        i75 = 0;
                                    } else {
                                        bArr2 = bArr;
                                        obj2 = obj3;
                                        unsafe2 = unsafe3;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    unsafe3 = unsafe10;
                                    obj4 = obj7;
                                    i16 = i14;
                                    i18 = i82;
                                    bArr3 = bArr;
                                    i17 = i15;
                                    z66Var3 = z66Var;
                                    if (z == 5) {
                                        i77 = i16 | i12;
                                        unsafe3.putInt(obj4, j, d76.c(bArr3, i18));
                                        i2 = i2;
                                        iJ14 = i18 + 4;
                                        z66Var10 = z66Var3;
                                        obj7 = obj4;
                                        i76 = i76;
                                        i80 = i17;
                                        i79 = i79;
                                        i75 = 0;
                                        bArr7 = bArr3;
                                        unsafe10 = unsafe3;
                                    } else {
                                        Object obj8 = obj4;
                                        bArr2 = bArr3;
                                        obj2 = obj8;
                                        unsafe2 = unsafe3;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 7:
                                    unsafe3 = unsafe10;
                                    obj4 = obj7;
                                    i16 = i14;
                                    i18 = i82;
                                    bArr3 = bArr;
                                    i17 = i15;
                                    z66Var3 = z66Var;
                                    if (z == 0) {
                                        i77 = i16 | i12;
                                        iM2 = d76.m(bArr3, i18, z66Var3);
                                        if (z66Var3.b != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        sj6.r(obj4, j, z2);
                                        bArr7 = bArr3;
                                        iJ14 = iM2;
                                        z66Var10 = z66Var3;
                                        obj7 = obj4;
                                        unsafe10 = unsafe3;
                                        i76 = i76;
                                        i80 = i17;
                                        i79 = i79;
                                        i75 = 0;
                                    } else {
                                        Object obj9 = obj4;
                                        bArr2 = bArr3;
                                        obj2 = obj9;
                                        unsafe2 = unsafe3;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 8:
                                    unsafe3 = unsafe10;
                                    obj4 = obj7;
                                    i16 = i14;
                                    i18 = i82;
                                    bArr3 = bArr;
                                    z66Var3 = z66Var;
                                    if (z == 2) {
                                        if ((i11 & 536870912) != 0) {
                                            iM2 = d76.j(bArr3, i18, z66Var3);
                                            i20 = z66Var3.a;
                                            if (i20 >= 0) {
                                                c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            i21 = i16 | i12;
                                            if (i20 == 0) {
                                                z66Var3.c = "";
                                                i26 = i21;
                                                i17 = i15;
                                            } else {
                                                length = bArr3.length;
                                                ik6 ik6Var = rk6.a;
                                                if ((iM2 | i20 | ((length - iM2) - i20)) >= 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM2), Integer.valueOf(i20)));
                                                }
                                                i22 = iM2 + i20;
                                                cArr = new char[i20];
                                                i23 = i10;
                                                while (true) {
                                                    i24 = iM2;
                                                    if (iM2 < i22) {
                                                        b3 = bArr3[i24];
                                                        if (fk6.d(b3)) {
                                                            cArr[i23] = (char) b3;
                                                            iM2 = i24 + 1;
                                                            i23++;
                                                        }
                                                    }
                                                }
                                                i25 = i24;
                                                while (i25 < i22) {
                                                    i27 = i25;
                                                    i25 = i27 + 1;
                                                    i21 = i21;
                                                    b = bArr3[i27];
                                                    if (fk6.d(b)) {
                                                        i28 = i23 + 1;
                                                        cArr[i23] = (char) b;
                                                        while (true) {
                                                            i23 = i28;
                                                            if (i25 < i22) {
                                                                b2 = bArr3[i25];
                                                                if (fk6.d(b2)) {
                                                                    i25++;
                                                                    i28 = i23 + 1;
                                                                    cArr[i23] = (char) b2;
                                                                }
                                                            }
                                                        }
                                                        i21 = i21;
                                                    } else {
                                                        int i86 = i15;
                                                        if (b < -32) {
                                                            if (b < -16) {
                                                                i29 = i22;
                                                                if (i25 < i29 - 2) {
                                                                    c76.a("Protocol message had invalid UTF-8.");
                                                                    return i10;
                                                                }
                                                                char[] cArr2 = cArr;
                                                                fk6.a(b, bArr3[i25], bArr3[i27 + 2], bArr3[i27 + 3], cArr2, i23);
                                                                i23 += 2;
                                                                cArr = cArr2;
                                                                i25 = i27 + 4;
                                                            } else {
                                                                if (i25 < i22 - 1) {
                                                                    c76.a("Protocol message had invalid UTF-8.");
                                                                    return i10;
                                                                }
                                                                i29 = i22;
                                                                fk6.b(b, bArr3[i25], bArr3[i27 + 2], cArr, i23);
                                                                i23++;
                                                                i25 = i27 + 3;
                                                            }
                                                            i22 = i29;
                                                        } else {
                                                            if (i25 < i22) {
                                                                c76.a("Protocol message had invalid UTF-8.");
                                                                return i10;
                                                            }
                                                            fk6.c(b, bArr3[i25], cArr, i23);
                                                            i21 = i21;
                                                            i23++;
                                                            i25 = i27 + 2;
                                                        }
                                                        i15 = i86;
                                                    }
                                                }
                                                i26 = i21;
                                                i17 = i15;
                                                z66Var3.c = new String(cArr, i10, i23);
                                                iM2 = i22;
                                            }
                                            i77 = i26;
                                        } else {
                                            i17 = i15;
                                            iM2 = d76.h(bArr3, i18, z66Var3);
                                            i77 = i16 | i12;
                                        }
                                        unsafe3.putObject(obj4, j, z66Var3.c);
                                        bArr7 = bArr3;
                                        iJ14 = iM2;
                                        z66Var10 = z66Var3;
                                        obj7 = obj4;
                                        unsafe10 = unsafe3;
                                        i76 = i76;
                                        i80 = i17;
                                        i79 = i79;
                                        i75 = 0;
                                    } else {
                                        i17 = i15;
                                        Object obj10 = obj4;
                                        bArr2 = bArr3;
                                        obj2 = obj10;
                                        unsafe2 = unsafe3;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 9:
                                    obj5 = obj7;
                                    unsafe4 = unsafe10;
                                    i16 = i14;
                                    if (z == 2) {
                                        i30 = i16 | i12;
                                        Object objM = this.M(obj5, i76);
                                        int iO = d76.o(objM, this.K(i76), bArr, i82, i2, z66Var);
                                        this.n(obj5, i76, objM);
                                        i2 = i2;
                                        z66Var10 = z66Var;
                                        bArr7 = bArr;
                                        iJ14 = iO;
                                        obj7 = obj5;
                                        unsafe10 = unsafe4;
                                        i76 = i76;
                                        i80 = i15;
                                        i75 = i10;
                                        i77 = i30;
                                        i79 = i79;
                                    } else {
                                        i18 = i82;
                                        bArr2 = bArr;
                                        obj2 = obj5;
                                        z66Var3 = z66Var;
                                        unsafe2 = unsafe4;
                                        i17 = i15;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 10:
                                    Object obj11 = obj7;
                                    unsafe5 = unsafe10;
                                    obj2 = obj11;
                                    bArr2 = bArr;
                                    z66Var4 = z66Var;
                                    i16 = i14;
                                    i31 = i82;
                                    if (z == 2) {
                                        i32 = i16 | i12;
                                        iA = d76.a(bArr2, i31, z66Var4);
                                        unsafe5.putObject(obj2, j, z66Var4.c);
                                        Unsafe unsafe11 = unsafe5;
                                        obj7 = obj2;
                                        unsafe10 = unsafe11;
                                        int i87 = i15;
                                        i77 = i32;
                                        bArr7 = bArr2;
                                        i80 = i87;
                                        iJ14 = iA;
                                        z66Var10 = z66Var4;
                                        i75 = i10;
                                        i2 = i2;
                                    } else {
                                        unsafe2 = unsafe5;
                                        i18 = i31;
                                        z66Var3 = z66Var4;
                                        i17 = i15;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 12:
                                    Object obj12 = obj7;
                                    unsafe5 = unsafe10;
                                    obj2 = obj12;
                                    bArr2 = bArr;
                                    z66Var4 = z66Var;
                                    i16 = i14;
                                    i31 = i82;
                                    if (z == 0) {
                                        iJ = d76.j(bArr2, i31, z66Var4);
                                        i33 = z66Var4.a;
                                        bc6 bc6VarJ3 = this.J(i76);
                                        if ((i11 & Integer.MIN_VALUE) != 0 || bc6VarJ3 == null || bc6VarJ3.a(i33)) {
                                            i30 = i16 | i12;
                                            unsafe5.putInt(obj2, j, i33);
                                            obj7 = obj2;
                                            unsafe10 = unsafe5;
                                            iJ14 = iJ;
                                            bArr7 = bArr2;
                                            z66Var10 = z66Var4;
                                            i76 = i76;
                                            i80 = i15;
                                            i75 = i10;
                                            i77 = i30;
                                            i79 = i79;
                                        } else {
                                            z(obj2).j(i78 == true ? 1 : 0, Long.valueOf(i33));
                                            obj7 = obj2;
                                            unsafe10 = unsafe5;
                                            i2 = i2;
                                            iJ14 = iJ;
                                            bArr7 = bArr2;
                                            z66Var10 = z66Var4;
                                            i76 = i76;
                                            i80 = i15;
                                            i75 = i10;
                                            i79 = i79;
                                            i77 = i16;
                                        }
                                    } else {
                                        unsafe2 = unsafe5;
                                        i18 = i31;
                                        z66Var3 = z66Var4;
                                        i17 = i15;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 15:
                                    Object obj13 = obj7;
                                    unsafe5 = unsafe10;
                                    obj2 = obj13;
                                    bArr2 = bArr;
                                    z66Var4 = z66Var;
                                    i16 = i14;
                                    i31 = i82;
                                    if (z == 0) {
                                        i32 = i16 | i12;
                                        iA = d76.j(bArr2, i31, z66Var4);
                                        unsafe5.putInt(obj2, j, d96.a(z66Var4.a));
                                        Unsafe unsafe12 = unsafe5;
                                        obj7 = obj2;
                                        unsafe10 = unsafe12;
                                        int i88 = i15;
                                        i77 = i32;
                                        bArr7 = bArr2;
                                        i80 = i88;
                                        iJ14 = iA;
                                        z66Var10 = z66Var4;
                                        i75 = i10;
                                        i2 = i2;
                                    } else {
                                        unsafe2 = unsafe5;
                                        i18 = i31;
                                        z66Var3 = z66Var4;
                                        i17 = i15;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                case 16:
                                    bArr2 = bArr;
                                    z66Var4 = z66Var;
                                    if (z == 0) {
                                        i30 = i12 | i14;
                                        int iM4 = d76.m(bArr2, i82, z66Var4);
                                        unsafe10.putLong(obj7, j, d96.b(z66Var4.b));
                                        obj7 = obj7;
                                        unsafe10 = unsafe10;
                                        iJ14 = iM4;
                                        bArr7 = bArr2;
                                        z66Var10 = z66Var4;
                                        i76 = i76;
                                        i80 = i15;
                                        i75 = i10;
                                        i77 = i30;
                                        i79 = i79;
                                    } else {
                                        Object obj14 = obj7;
                                        Unsafe unsafe13 = unsafe10;
                                        obj2 = obj14;
                                        unsafe2 = unsafe13;
                                        i18 = i82;
                                        i16 = i14;
                                        z66Var3 = z66Var4;
                                        i17 = i15;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                                default:
                                    if (z == 3) {
                                        int i89 = i14 | i12;
                                        Object objM2 = this.M(obj7, i76);
                                        int iN = d76.n(objM2, this.K(i76), bArr, i82, i2, (i79 << 3) | 4, z66Var);
                                        this.n(obj7, i76, objM2);
                                        iJ14 = iN;
                                        bArr7 = bArr;
                                        z66Var10 = z66Var;
                                        i76 = i76;
                                        i80 = i15;
                                        i79 = i79;
                                        i2 = i2;
                                        i77 = i89;
                                        i75 = i10;
                                    } else {
                                        bArr2 = bArr;
                                        z66Var3 = z66Var;
                                        unsafe2 = unsafe10;
                                        obj2 = obj7;
                                        i16 = i14;
                                        i17 = i15;
                                        i18 = i82;
                                        unsafe = unsafe2;
                                        z66Var2 = z66Var3;
                                        i6 = i78 == true ? 1 : 0;
                                        i80 = i17;
                                        i79 = i79;
                                        i77 = i16;
                                        obj7 = obj2;
                                        i7 = i18;
                                    }
                                    break;
                            }
                        } else {
                            unsafe6 = unsafe10;
                            obj6 = obj7;
                            i35 = i82;
                            i80 = i80;
                            i79 = i79;
                            if (iG == 27) {
                                i36 = i78 == true ? 1 : 0;
                                obj7 = obj6;
                                i37 = i35;
                                if (iG <= 49) {
                                    j3 = i11;
                                    unsafe9 = m;
                                    hc6VarB2 = (hc6) unsafe9.getObject(obj7, j);
                                    if (!hc6VarB2.e()) {
                                        int size2 = hc6VarB2.size();
                                        hc6VarB2 = hc6VarB2.b(size2 != 0 ? size2 + size2 : 10);
                                        unsafe9.putObject(obj7, j, hc6VarB2);
                                    }
                                    hc6Var = hc6VarB2;
                                    switch (iG) {
                                        case 18:
                                        case 35:
                                            bArr6 = bArr;
                                            this = this;
                                            i44 = i37;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            z66Var6 = z66Var;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i2;
                                            if (z == 2) {
                                                int i90 = d76.a;
                                                ch5.a(hc6Var);
                                                iJ3 = d76.j(bArr6, i44, z66Var6);
                                                i46 = z66Var6.a + iJ3;
                                                if (iJ3 >= i46) {
                                                    Double.longBitsToDouble(d76.q(bArr6, iJ3));
                                                    throw null;
                                                }
                                                if (iJ3 != i46) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                iJ14 = iJ3;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                if (z == 1) {
                                                    int i91 = d76.a;
                                                    ch5.a(hc6Var);
                                                    Double.longBitsToDouble(d76.q(bArr6, i44));
                                                    throw null;
                                                }
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            bArr6 = bArr;
                                            this = this;
                                            i44 = i37;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            z66Var6 = z66Var;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i2;
                                            if (z == 2) {
                                                int i92 = d76.a;
                                                ya6Var2 = (ya6) hc6Var;
                                                iJ3 = d76.j(bArr6, i44, z66Var6);
                                                i48 = z66Var6.a + iJ3;
                                                while (iJ3 < i48) {
                                                    ya6Var2.l(Float.intBitsToFloat(d76.c(bArr6, iJ3)));
                                                    iJ3 += 4;
                                                }
                                                if (iJ3 != i48) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                iJ14 = iJ3;
                                            } else if (z == 5) {
                                                i47 = i44 + 4;
                                                int i93 = d76.a;
                                                ya6Var = (ya6) hc6Var;
                                                ya6Var.l(Float.intBitsToFloat(d76.c(bArr6, i44)));
                                                while (i47 < i45) {
                                                    iJ4 = d76.j(bArr6, i47, z66Var6);
                                                    if (i6 == z66Var6.a) {
                                                        ya6Var.l(Float.intBitsToFloat(d76.c(bArr6, iJ4)));
                                                        i47 = iJ4 + 4;
                                                    } else {
                                                        iJ14 = i47;
                                                    }
                                                }
                                                iJ14 = i47;
                                            } else {
                                                iJ14 = i44;
                                            }
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                            break;
                                        case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                                        case 21:
                                        case 37:
                                        case 38:
                                            bArr6 = bArr;
                                            this = this;
                                            i44 = i37;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            z66Var6 = z66Var;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i2;
                                            if (z == 2) {
                                                int i94 = d76.a;
                                                ch5.a(hc6Var);
                                                iJ3 = d76.j(bArr6, i44, z66Var6);
                                                i49 = z66Var6.a + iJ3;
                                                if (iJ3 >= i49) {
                                                    d76.m(bArr6, iJ3, z66Var6);
                                                    throw null;
                                                }
                                                if (iJ3 != i49) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                iJ14 = iJ3;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                if (z == 0) {
                                                    int i95 = d76.a;
                                                    ch5.a(hc6Var);
                                                    d76.m(bArr6, i44, z66Var6);
                                                    long j4 = z66Var6.b;
                                                    throw null;
                                                }
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            break;
                                        case 22:
                                        case AvailableCode.HMS_IS_SPOOF /* 29 */:
                                        case 39:
                                        case 43:
                                            bArr6 = bArr;
                                            i50 = i2;
                                            z66Var7 = z66Var;
                                            this = this;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            if (z == 2) {
                                                if (z == 0) {
                                                    iJ3 = d76.l(i36 == true ? 1 : 0, bArr6, i37, i50, hc6Var, z66Var7);
                                                    i6 = i36 == true ? 1 : 0;
                                                    i45 = i50;
                                                    i44 = i37;
                                                    z66Var6 = z66Var7;
                                                }
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i50;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                iJ3 = d76.g(bArr6, i37, hc6Var, z66Var7);
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                                i6 = i36;
                                                i45 = i50;
                                            }
                                            iJ14 = iJ3;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case PcmRecorder.READ_INTERVAL40MS /* 40 */:
                                        case 46:
                                            bArr6 = bArr;
                                            i50 = i2;
                                            z66Var7 = z66Var;
                                            this = this;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            if (z == 2) {
                                                int i96 = d76.a;
                                                ch5.a(hc6Var);
                                                iJ3 = d76.j(bArr6, i37, z66Var7);
                                                i51 = z66Var7.a + iJ3;
                                                if (iJ3 >= i51) {
                                                    d76.q(bArr6, iJ3);
                                                    throw null;
                                                }
                                                if (iJ3 != i51) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                                i6 = i36;
                                                i45 = i50;
                                                iJ14 = iJ3;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                if (z == 1) {
                                                    int i97 = d76.a;
                                                    ch5.a(hc6Var);
                                                    d76.q(bArr6, i37);
                                                    throw null;
                                                }
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i50;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            bArr6 = bArr;
                                            i50 = i2;
                                            z66Var7 = z66Var;
                                            this = this;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            if (z == 2) {
                                                if (z == 5) {
                                                    iJ3 = i37 + 4;
                                                    int i98 = d76.a;
                                                    vb6Var = (vb6) hc6Var;
                                                    vb6Var.f(d76.c(bArr6, i37));
                                                    while (iJ3 < i50) {
                                                        iJ5 = d76.j(bArr6, iJ3, z66Var7);
                                                        if (i36 == z66Var7.a) {
                                                            vb6Var.f(d76.c(bArr6, iJ5));
                                                            iJ3 = iJ5 + 4;
                                                        }
                                                    }
                                                }
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i50;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                int i99 = d76.a;
                                                vb6Var2 = (vb6) hc6Var;
                                                iJ3 = d76.j(bArr6, i37, z66Var7);
                                                i52 = z66Var7.a + iJ3;
                                                while (iJ3 < i52) {
                                                    vb6Var2.f(d76.c(bArr6, iJ3));
                                                    iJ3 += 4;
                                                }
                                                if (iJ3 != i52) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36;
                                            i45 = i50;
                                            iJ14 = iJ3;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                            break;
                                        case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                                        case 42:
                                            bArr6 = bArr;
                                            i50 = i2;
                                            z66Var7 = z66Var;
                                            this = this;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            if (z == 2) {
                                                int i100 = d76.a;
                                                ch5.a(hc6Var);
                                                iJ3 = d76.j(bArr6, i37, z66Var7);
                                                i53 = z66Var7.a + iJ3;
                                                if (iJ3 >= i53) {
                                                    d76.m(bArr6, iJ3, z66Var7);
                                                    throw null;
                                                }
                                                if (iJ3 != i53) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                                i6 = i36;
                                                i45 = i50;
                                                iJ14 = iJ3;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                if (z == 0) {
                                                    int i101 = d76.a;
                                                    ch5.a(hc6Var);
                                                    d76.m(bArr6, i37, z66Var7);
                                                    long j5 = z66Var7.b;
                                                    throw null;
                                                }
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i50;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            break;
                                        case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                                            bArr6 = bArr;
                                            i50 = i2;
                                            z66Var7 = z66Var;
                                            this = this;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            if (z == 2) {
                                                if ((j3 & 536870912) == 0) {
                                                    iJ3 = d76.j(bArr6, i37, z66Var7);
                                                    i58 = z66Var7.a;
                                                    if (i58 >= 0) {
                                                        c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i58 == 0) {
                                                        hc6Var.add("");
                                                    } else {
                                                        hc6Var.add(new String(bArr6, iJ3, i58, jc6.a));
                                                        iJ3 += i58;
                                                    }
                                                    while (iJ3 < i50) {
                                                        iJ7 = d76.j(bArr6, iJ3, z66Var7);
                                                        if (i36 == z66Var7.a) {
                                                            iJ3 = d76.j(bArr6, iJ7, z66Var7);
                                                            i59 = z66Var7.a;
                                                            if (i59 >= 0) {
                                                                c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                return 0;
                                                            }
                                                            if (i59 == 0) {
                                                                hc6Var.add("");
                                                            } else {
                                                                hc6Var.add(new String(bArr6, iJ3, i59, jc6.a));
                                                                iJ3 += i59;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iJ3 = d76.j(bArr6, i37, z66Var7);
                                                    i54 = z66Var7.a;
                                                    if (i54 >= 0) {
                                                        c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i54 == 0) {
                                                        hc6Var.add("");
                                                    } else {
                                                        i55 = iJ3 + i54;
                                                        if (rk6.g(bArr6, iJ3, i55)) {
                                                            c76.a("Protocol message had invalid UTF-8.");
                                                            return 0;
                                                        }
                                                        hc6Var.add(new String(bArr6, iJ3, i54, jc6.a));
                                                        iJ3 = i55;
                                                    }
                                                    while (iJ3 < i50) {
                                                        iJ6 = d76.j(bArr6, iJ3, z66Var7);
                                                        if (i36 == z66Var7.a) {
                                                            iJ3 = d76.j(bArr6, iJ6, z66Var7);
                                                            i56 = z66Var7.a;
                                                            if (i56 >= 0) {
                                                                c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                return 0;
                                                            }
                                                            if (i56 == 0) {
                                                                hc6Var.add("");
                                                            } else {
                                                                i57 = iJ3 + i56;
                                                                if (rk6.g(bArr6, iJ3, i57)) {
                                                                    c76.a("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                hc6Var.add(new String(bArr6, iJ3, i56, jc6.a));
                                                                iJ3 = i57;
                                                            }
                                                        }
                                                    }
                                                }
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                                i6 = i36;
                                                i45 = i50;
                                                iJ14 = iJ3;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i50;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                            break;
                                        case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                                            bArr6 = bArr;
                                            z66Var8 = z66Var;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            i60 = i76;
                                            if (z == 2) {
                                                this = this;
                                                i76 = i60;
                                                i50 = i2;
                                                i44 = i37;
                                                iJ3 = d76.f(this.K(i76), i36 == true ? 1 : 0, bArr6, i44, i50, hc6Var, z66Var8);
                                                z66Var7 = z66Var8;
                                                i36 = i36 == true ? 1 : 0;
                                                bArr6 = bArr6;
                                                z66Var6 = z66Var7;
                                                i6 = i36;
                                                i45 = i50;
                                                iJ14 = iJ3;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                i76 = i60;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i2;
                                                i44 = i37;
                                                z66Var6 = z66Var8;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            break;
                                        case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                                            bArr6 = bArr;
                                            z66Var8 = z66Var;
                                            i77 = i77;
                                            unsafe = unsafe6;
                                            i61 = i76;
                                            if (z == 2) {
                                                iJ8 = d76.j(bArr6, i37, z66Var8);
                                                i62 = z66Var8.a;
                                                if (i62 >= 0) {
                                                    c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i62 <= bArr6.length - iJ8) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                if (i62 == 0) {
                                                    hc6Var.add(r86.zzb);
                                                } else {
                                                    hc6Var.add(r86.zzr(bArr6, iJ8, i62));
                                                    iJ8 += i62;
                                                }
                                                while (iJ8 < i2) {
                                                    iJ9 = d76.j(bArr6, iJ8, z66Var8);
                                                    if (i36 == z66Var8.a) {
                                                        i45 = i2;
                                                        i6 = i36 == true ? 1 : 0;
                                                        i76 = i61;
                                                        iJ14 = iJ8;
                                                        i44 = i37;
                                                        z66Var6 = z66Var8;
                                                        if (iJ14 != i44) {
                                                            z66Var10 = z66Var6;
                                                            i2 = i45;
                                                            this = this;
                                                            i76 = i76;
                                                            unsafe10 = unsafe;
                                                            i75 = 0;
                                                            bArr7 = bArr6;
                                                            i78 = i6;
                                                            i77 = i77;
                                                        } else {
                                                            z66Var2 = z66Var6;
                                                            i7 = iJ14;
                                                        }
                                                        break;
                                                    } else {
                                                        iJ8 = d76.j(bArr6, iJ9, z66Var8);
                                                        i63 = z66Var8.a;
                                                        if (i63 >= 0) {
                                                            c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i63 <= bArr6.length - iJ8) {
                                                            c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            return 0;
                                                        }
                                                        if (i63 == 0) {
                                                            hc6Var.add(r86.zzb);
                                                        } else {
                                                            hc6Var.add(r86.zzr(bArr6, iJ8, i63));
                                                            iJ8 += i63;
                                                        }
                                                    }
                                                }
                                                i45 = i2;
                                                i6 = i36 == true ? 1 : 0;
                                                i76 = i61;
                                                iJ14 = iJ8;
                                                i44 = i37;
                                                z66Var6 = z66Var8;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                i45 = i2;
                                                i6 = i36 == true ? 1 : 0;
                                                i76 = i61;
                                                i44 = i37;
                                                z66Var6 = z66Var8;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            bArr6 = bArr;
                                            i64 = i2;
                                            z66Var8 = z66Var;
                                            i65 = i37;
                                            unsafe = unsafe6;
                                            if (z == 2) {
                                                iG2 = d76.g(bArr6, i65, hc6Var, z66Var8);
                                                i66 = i36 == true ? 1 : 0;
                                                i37 = i65;
                                            } else if (z == 0) {
                                                this = this;
                                                z66Var6 = z66Var8;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i64;
                                                i44 = i65;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                i37 = i65;
                                                int iL = d76.l(i36 == true ? 1 : 0, bArr6, i37, i64, hc6Var, z66Var8);
                                                i66 = i36 == true ? 1 : 0;
                                                iG2 = iL;
                                            }
                                            bc6VarJ2 = this.J(i76);
                                            xi6Var2 = this.j;
                                            xi6 xi6Var3 = oh6.a;
                                            if (bc6VarJ2 != null) {
                                                i67 = iG2;
                                                i68 = i76;
                                                i77 = i77;
                                            } else if (hc6Var != null) {
                                                size = hc6Var.size();
                                                i67 = iG2;
                                                i77 = i77;
                                                objS2 = null;
                                                i69 = 0;
                                                i70 = 0;
                                                while (i69 < size) {
                                                    num = (Integer) hc6Var.get(i69);
                                                    int i102 = i76;
                                                    iIntValue2 = num.intValue();
                                                    if (bc6VarJ2.a(iIntValue2)) {
                                                        if (i69 != i70) {
                                                            hc6Var.set(i70, num);
                                                        }
                                                        i70++;
                                                    } else {
                                                        objS2 = oh6.s(obj7, i79, iIntValue2, objS2, xi6Var2);
                                                    }
                                                    i69++;
                                                    i76 = i102;
                                                }
                                                i68 = i76;
                                                if (i70 != size) {
                                                    hc6Var.subList(i70, size).clear();
                                                }
                                            } else {
                                                i67 = iG2;
                                                i68 = i76;
                                                i77 = i77;
                                                it = hc6Var.iterator();
                                                objS = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!bc6VarJ2.a(iIntValue)) {
                                                        objS = oh6.s(obj7, i79, iIntValue, objS, xi6Var2);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            i45 = i64;
                                            i6 = i66;
                                            i76 = i68;
                                            iJ14 = i67;
                                            i44 = i37;
                                            z66Var6 = z66Var8;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr6 = bArr;
                                            i64 = i2;
                                            z66Var9 = z66Var;
                                            i65 = i37;
                                            unsafe = unsafe6;
                                            if (z == 2) {
                                                if (z == 0) {
                                                    int i103 = d76.a;
                                                    vb6Var3 = (vb6) hc6Var;
                                                    iJ10 = d76.j(bArr6, i65, z66Var9);
                                                    vb6Var3.f(d96.a(z66Var9.a));
                                                    while (iJ10 < i64) {
                                                        iJ11 = d76.j(bArr6, iJ10, z66Var9);
                                                        if (i36 == z66Var9.a) {
                                                            iJ10 = d76.j(bArr6, iJ11, z66Var9);
                                                            vb6Var3.f(d96.a(z66Var9.a));
                                                        } else {
                                                            iJ14 = iJ10;
                                                        }
                                                    }
                                                    iJ14 = iJ10;
                                                }
                                                this = this;
                                                z66Var6 = z66Var9;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i64;
                                                i44 = i65;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                int i104 = d76.a;
                                                vb6Var4 = (vb6) hc6Var;
                                                iJ12 = d76.j(bArr6, i65, z66Var9);
                                                i71 = z66Var9.a + iJ12;
                                                while (iJ12 < i71) {
                                                    iJ12 = d76.j(bArr6, iJ12, z66Var9);
                                                    vb6Var4.f(d96.a(z66Var9.a));
                                                }
                                                if (iJ12 != i71) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                iJ14 = iJ12;
                                            }
                                            z66Var6 = z66Var9;
                                            i77 = i77;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i64;
                                            i44 = i65;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            bArr6 = bArr;
                                            i64 = i2;
                                            z66Var9 = z66Var;
                                            i65 = i37;
                                            unsafe = unsafe6;
                                            if (z == 2) {
                                                int i105 = d76.a;
                                                ch5.a(hc6Var);
                                                iJ12 = d76.j(bArr6, i65, z66Var9);
                                                i72 = z66Var9.a + iJ12;
                                                if (iJ12 >= i72) {
                                                    d76.m(bArr6, iJ12, z66Var9);
                                                    d96.b(z66Var9.b);
                                                    throw null;
                                                }
                                                if (iJ12 != i72) {
                                                    c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                iJ14 = iJ12;
                                                z66Var6 = z66Var9;
                                                i77 = i77;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i64;
                                                i44 = i65;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                if (z == 0) {
                                                    int i106 = d76.a;
                                                    ch5.a(hc6Var);
                                                    d76.m(bArr6, i65, z66Var9);
                                                    d96.b(z66Var9.b);
                                                    throw null;
                                                }
                                                this = this;
                                                z66Var6 = z66Var9;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i64;
                                                i44 = i65;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            break;
                                        default:
                                            if (z == 3) {
                                                i73 = ((i36 == true ? 1 : 0) & (-8)) | 4;
                                                ih6VarK = this.K(i76);
                                                bArr6 = bArr;
                                                i64 = i2;
                                                unsafe = unsafe6;
                                                iD = d76.d(ih6VarK, bArr6, i37, i64, i73, z66Var);
                                                hc6Var.add(z66Var.c);
                                                while (true) {
                                                    if (iD < i64) {
                                                        i74 = i37;
                                                        iJ13 = d76.j(bArr6, iD, z66Var);
                                                        if (i36 == z66Var.a) {
                                                            iD = d76.d(ih6VarK, bArr6, iJ13, i64, i73, z66Var);
                                                            hc6Var.add(z66Var.c);
                                                            i37 = i74;
                                                            unsafe = unsafe;
                                                        } else {
                                                            i65 = i74;
                                                        }
                                                    } else {
                                                        i65 = i37;
                                                    }
                                                }
                                                this = this;
                                                z66Var6 = z66Var;
                                                iJ14 = iD;
                                                i77 = i77;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i64;
                                                i44 = i65;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            } else {
                                                unsafe = unsafe6;
                                                bArr6 = bArr;
                                                this = this;
                                                i44 = i37;
                                                i77 = i77;
                                                z66Var6 = z66Var;
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i2;
                                                iJ14 = i44;
                                                if (iJ14 != i44) {
                                                    z66Var10 = z66Var6;
                                                    i2 = i45;
                                                    this = this;
                                                    i76 = i76;
                                                    unsafe10 = unsafe;
                                                    i75 = 0;
                                                    bArr7 = bArr6;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    z66Var2 = z66Var6;
                                                    i7 = iJ14;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    gf6Var2 = this;
                                    unsafe = unsafe6;
                                    i35 = i37;
                                    i77 = i77;
                                    i6 = i36 == true ? 1 : 0;
                                    if (iG == 50) {
                                        unsafe8 = m;
                                        j2 = iArr[i76 + 2] & 1048575;
                                        switch (iG) {
                                            case 51:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                unsafe = unsafe;
                                                if (z == 1) {
                                                    iM3 = i39 + 8;
                                                    unsafe8.putObject(obj7, j, Double.valueOf(Double.longBitsToDouble(d76.q(bArr4, i39))));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iM3;
                                                } else {
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_240_180 /* 52 */:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                unsafe = unsafe;
                                                if (z == 5) {
                                                    iM3 = i39 + 4;
                                                    unsafe8.putObject(obj7, j, Float.valueOf(Float.intBitsToFloat(d76.c(bArr4, i39))));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iM3;
                                                } else {
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case 53:
                                            case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_280_210 /* 54 */:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                unsafe = unsafe;
                                                if (z == 0) {
                                                    iM3 = d76.m(bArr4, i39, z66Var2);
                                                    unsafe8.putObject(obj7, j, Long.valueOf(z66Var2.b));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iM3;
                                                } else {
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case SpeechError.TIP_ERROR_IVP_GENERAL /* 55 */:
                                            case 62:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                unsafe = unsafe;
                                                if (z == 0) {
                                                    iM3 = d76.j(bArr4, i39, z66Var2);
                                                    unsafe8.putObject(obj7, j, Integer.valueOf(z66Var2.a));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iM3;
                                                } else {
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case 56:
                                            case SpeechError.TIP_ERROR_MODEL_IS_CREATING /* 65 */:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                unsafe = unsafe;
                                                if (z == 1) {
                                                    iM3 = i39 + 8;
                                                    unsafe8.putObject(obj7, j, Long.valueOf(d76.q(bArr4, i39)));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iM3;
                                                } else {
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case SpeechError.TIP_ERROR_IVP_TRUNCATED /* 57 */:
                                            case 64:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                unsafe = unsafe;
                                                if (z == 5) {
                                                    iM3 = i39 + 4;
                                                    unsafe8.putObject(obj7, j, Integer.valueOf(d76.c(bArr4, i39)));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iM3;
                                                } else {
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case 58:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                unsafe = unsafe;
                                                if (z == 0) {
                                                    iM3 = d76.m(bArr4, i39, z66Var2);
                                                    if (z66Var2.b != 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    unsafe8.putObject(obj7, j, Boolean.valueOf(z3));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iM3;
                                                } else {
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                if (z == 2) {
                                                    iJ2 = d76.j(bArr4, i39, z66Var2);
                                                    i40 = z66Var2.a;
                                                    if (i40 == 0) {
                                                        unsafe8.putObject(obj7, j, "");
                                                    } else {
                                                        i41 = iJ2 + i40;
                                                        if ((i11 & 536870912) == 0 && !rk6.g(bArr4, iJ2, i41)) {
                                                            c76.a("Protocol message had invalid UTF-8.");
                                                            return 0;
                                                        }
                                                        unsafe8.putObject(obj7, j, new String(bArr4, iJ2, i40, jc6.a));
                                                        iJ2 = i41;
                                                    }
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iJ2;
                                                } else {
                                                    unsafe = unsafe;
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case 60:
                                                if (z == 2) {
                                                    Object objN = gf6Var2.N(obj7, i79, i76);
                                                    int iO2 = d76.o(objN, gf6Var2.K(i76), bArr, i35, i2, z66Var);
                                                    bArr4 = bArr;
                                                    z66Var2 = z66Var;
                                                    gf6Var2.o(obj7, i79, i76, objN);
                                                    unsafe = unsafe;
                                                    iJ14 = iO2;
                                                    i38 = i76;
                                                    i39 = i35;
                                                } else {
                                                    z66Var2 = z66Var;
                                                    bArr4 = bArr;
                                                    unsafe = unsafe;
                                                    i38 = i76;
                                                    i39 = i35;
                                                    iJ14 = i39;
                                                }
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                                                bArr5 = bArr;
                                                z66Var5 = z66Var;
                                                i42 = i35;
                                                if (z == 2) {
                                                    iA2 = d76.a(bArr5, i42, z66Var5);
                                                    unsafe8.putObject(obj7, j, z66Var5.c);
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iA2;
                                                    i38 = i76;
                                                    i39 = i42;
                                                    z66Var2 = z66Var5;
                                                    bArr4 = bArr5;
                                                    if (iJ14 != i39) {
                                                        this = this;
                                                        i2 = i2;
                                                        bArr7 = bArr4;
                                                        z66Var10 = z66Var2;
                                                        unsafe10 = unsafe;
                                                        i76 = i38;
                                                        i75 = 0;
                                                        i78 = i6;
                                                        i77 = i77;
                                                    } else {
                                                        i7 = iJ14;
                                                        i76 = i38;
                                                    }
                                                }
                                                unsafe = unsafe;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                iJ14 = i39;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case SpeechError.TIP_ERROR_IVP_NO_ENOUGH_AUDIO /* 63 */:
                                                bArr5 = bArr;
                                                z66Var5 = z66Var;
                                                i42 = i35;
                                                if (z == 0) {
                                                    int iJ15 = d76.j(bArr5, i42, z66Var5);
                                                    i43 = z66Var5.a;
                                                    bc6VarJ = J(i76);
                                                    if (bc6VarJ != null || bc6VarJ.a(i43)) {
                                                        unsafe8.putObject(obj7, j, Integer.valueOf(i43));
                                                        unsafe8.putInt(obj7, j2, i79);
                                                    } else {
                                                        z(obj7).j(i6 == true ? 1 : 0, Long.valueOf(i43));
                                                    }
                                                    iJ14 = iJ15;
                                                    i38 = i76;
                                                    i39 = i42;
                                                    z66Var2 = z66Var5;
                                                    bArr4 = bArr5;
                                                    if (iJ14 != i39) {
                                                        this = this;
                                                        i2 = i2;
                                                        bArr7 = bArr4;
                                                        z66Var10 = z66Var2;
                                                        unsafe10 = unsafe;
                                                        i76 = i38;
                                                        i75 = 0;
                                                        i78 = i6;
                                                        i77 = i77;
                                                    } else {
                                                        i7 = iJ14;
                                                        i76 = i38;
                                                    }
                                                } else {
                                                    unsafe = unsafe;
                                                    i38 = i76;
                                                    i39 = i42;
                                                    z66Var2 = z66Var5;
                                                    bArr4 = bArr5;
                                                    iJ14 = i39;
                                                    if (iJ14 != i39) {
                                                        this = this;
                                                        i2 = i2;
                                                        bArr7 = bArr4;
                                                        z66Var10 = z66Var2;
                                                        unsafe10 = unsafe;
                                                        i76 = i38;
                                                        i75 = 0;
                                                        i78 = i6;
                                                        i77 = i77;
                                                    } else {
                                                        i7 = iJ14;
                                                        i76 = i38;
                                                    }
                                                }
                                                break;
                                            case SpeechError.TIP_ERROR_ALREADY_EXIST /* 66 */:
                                                bArr5 = bArr;
                                                z66Var5 = z66Var;
                                                i42 = i35;
                                                if (z == 0) {
                                                    iA2 = d76.j(bArr5, i42, z66Var5);
                                                    unsafe8.putObject(obj7, j, Integer.valueOf(d96.a(z66Var5.a)));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iA2;
                                                    i38 = i76;
                                                    i39 = i42;
                                                    z66Var2 = z66Var5;
                                                    bArr4 = bArr5;
                                                    if (iJ14 != i39) {
                                                        this = this;
                                                        i2 = i2;
                                                        bArr7 = bArr4;
                                                        z66Var10 = z66Var2;
                                                        unsafe10 = unsafe;
                                                        i76 = i38;
                                                        i75 = 0;
                                                        i78 = i6;
                                                        i77 = i77;
                                                    } else {
                                                        i7 = iJ14;
                                                        i76 = i38;
                                                    }
                                                }
                                                unsafe = unsafe;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                iJ14 = i39;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case SpeechError.TIP_ERROR_NO_GROUP /* 67 */:
                                                bArr5 = bArr;
                                                z66Var5 = z66Var;
                                                i42 = i35;
                                                if (z == 0) {
                                                    iA2 = d76.m(bArr5, i42, z66Var5);
                                                    unsafe8.putObject(obj7, j, Long.valueOf(d96.b(z66Var5.b)));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                    iJ14 = iA2;
                                                    i38 = i76;
                                                    i39 = i42;
                                                    z66Var2 = z66Var5;
                                                    bArr4 = bArr5;
                                                    if (iJ14 != i39) {
                                                        this = this;
                                                        i2 = i2;
                                                        bArr7 = bArr4;
                                                        z66Var10 = z66Var2;
                                                        unsafe10 = unsafe;
                                                        i76 = i38;
                                                        i75 = 0;
                                                        i78 = i6;
                                                        i77 = i77;
                                                    } else {
                                                        i7 = iJ14;
                                                        i76 = i38;
                                                    }
                                                }
                                                unsafe = unsafe;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                iJ14 = i39;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            case SpeechError.TIP_ERROR_GROUP_EMPTY /* 68 */:
                                                if (z == 3) {
                                                    int i107 = ((i6 == true ? 1 : 0) & (-8)) | 4;
                                                    Object objN2 = gf6Var2.N(obj7, i79, i76);
                                                    z66Var5 = z66Var;
                                                    int iN2 = d76.n(objN2, gf6Var2.K(i76), bArr, i35, i2, i107, z66Var5);
                                                    i42 = i35;
                                                    bArr5 = bArr;
                                                    gf6Var2.o(obj7, i79, i76, objN2);
                                                    iJ14 = iN2;
                                                    i38 = i76;
                                                    i39 = i42;
                                                    z66Var2 = z66Var5;
                                                    bArr4 = bArr5;
                                                    if (iJ14 != i39) {
                                                        this = this;
                                                        i2 = i2;
                                                        bArr7 = bArr4;
                                                        z66Var10 = z66Var2;
                                                        unsafe10 = unsafe;
                                                        i76 = i38;
                                                        i75 = 0;
                                                        i78 = i6;
                                                        i77 = i77;
                                                    } else {
                                                        i7 = iJ14;
                                                        i76 = i38;
                                                    }
                                                    break;
                                                }
                                            default:
                                                i38 = i76;
                                                i39 = i35;
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                unsafe = unsafe;
                                                iJ14 = i39;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (z == 2) {
                                            unsafe7 = m;
                                            Object objL = gf6Var2.L(i76);
                                            object = unsafe7.getObject(obj7, j);
                                            if (!((fe6) object).zze()) {
                                                fe6 fe6VarZzb = fe6.zza().zzb();
                                                ie6.a(fe6VarZzb, object);
                                                unsafe7.putObject(obj7, j, fe6VarZzb);
                                            }
                                            ch5.a(objL);
                                            throw null;
                                        }
                                        unsafe = unsafe;
                                        z66Var2 = z66Var;
                                        i7 = i35;
                                    }
                                }
                            } else if (z == 2) {
                                hc6VarB = (hc6) unsafe6.getObject(obj6, j);
                                if (!hc6VarB.e()) {
                                    int size3 = hc6VarB.size();
                                    hc6VarB = hc6VarB.b(size3 != 0 ? size3 + size3 : 10);
                                    unsafe6.putObject(obj6, j, hc6VarB);
                                }
                                bArr7 = bArr;
                                i2 = i2;
                                z66Var10 = z66Var;
                                iJ14 = d76.f(this.K(i76), i78 == true ? 1 : 0, bArr7, i35, i2, hc6VarB, z66Var);
                                unsafe10 = unsafe6;
                                i76 = i76;
                                obj7 = obj;
                                i75 = 0;
                                i78 = i78 == true ? 1 : 0;
                                i79 = i79;
                                i80 = i80;
                            } else {
                                obj7 = obj6;
                                unsafe = unsafe6;
                                i77 = i77;
                                i6 = i78 == true ? 1 : 0;
                                unsafe = unsafe;
                                z66Var2 = z66Var;
                                i7 = i35;
                            }
                        }
                    } else {
                        z66Var2 = z66Var;
                        unsafe = unsafe10;
                        i80 = i80;
                        i76 = i75;
                        i77 = i77;
                        i6 = i78 == true ? 1 : 0;
                        obj7 = obj7;
                        i79 = i83;
                        i7 = i82;
                    }
                    if (i6 == i3 || i3 == 0) {
                        if (this.f) {
                            da6Var = z66Var2.d;
                            da6 da6Var2 = da6.b;
                            uf6 uf6Var = uf6.c;
                            if (da6Var != da6.b) {
                                xe6 xe6Var = this.e;
                                xi6Var = this.j;
                                int i108 = d76.a;
                                qb6VarB = da6Var.b(xe6Var, i79);
                                if (qb6VarB == null) {
                                    i2 = i2;
                                    i8 = i6;
                                    i9 = d76.i(i8 == true ? 1 : 0, bArr, i7, i2, z(obj7), z66Var2);
                                } else {
                                    i8 = i6;
                                    mb6 mb6Var = (mb6) obj7;
                                    mb6Var.F();
                                    i2 = i2;
                                    i9 = d76.b(i8 == true ? 1 : 0, bArr, i7, i2, mb6Var, qb6VarB, xi6Var, z66Var);
                                }
                            } else {
                                i8 = i6;
                                i2 = i2;
                                i9 = d76.i(i8 == true ? 1 : 0, bArr, i7, i2, z(obj7), z66Var);
                            }
                        } else {
                            i8 = i6;
                            i2 = i2;
                            i9 = d76.i(i8 == true ? 1 : 0, bArr, i7, i2, z(obj7), z66Var);
                        }
                        iJ14 = i9;
                        bArr7 = bArr;
                        z66Var10 = z66Var;
                        i79 = i79;
                        this = this;
                        i76 = i76;
                        obj7 = obj7;
                        i80 = i80;
                        i77 = i77;
                        i75 = 0;
                        i78 = i8;
                        unsafe10 = unsafe;
                    } else {
                        gf6Var = this;
                        i2 = i2;
                        iJ14 = i7;
                        obj7 = obj7;
                        i78 = i6;
                        i80 = i80;
                        i4 = 1048575;
                        i77 = i77;
                    }
                }
                i76 = iF;
                i5 = -1;
                if (i76 == i5) {
                    z = (i78 == true ? 1 : 0) & 7;
                    iArr = this.a;
                    i10 = i75;
                    i11 = iArr[i76 + 1];
                    iG = G(i11);
                    j = i11 & 1048575;
                    i79 = i83;
                    if (iG <= 17) {
                        int i810 = iArr[i76 + 2];
                        i12 = 1 << (i810 >>> 20);
                        i13 = i810 & 1048575;
                        if (i13 != i80) {
                            i34 = 1048575;
                            if (i80 != 1048575) {
                                unsafe10.putInt(obj7, i80, i77);
                                i34 = 1048575;
                            }
                            if (i13 == i34) {
                                i14 = i10;
                            } else {
                                i14 = unsafe10.getInt(obj7, i13);
                            }
                            i15 = i13;
                        } else {
                            i14 = i77;
                            i15 = i80;
                        }
                        switch (iG) {
                            case 0:
                                bArr2 = bArr;
                                unsafe2 = unsafe10;
                                obj2 = obj7;
                                i16 = i14;
                                i18 = i82;
                                i17 = i15;
                                z66Var3 = z66Var;
                                if (z == 1) {
                                    i19 = i18 + 8;
                                    i77 = i16 | i12;
                                    sj6.t(obj2, j, Double.longBitsToDouble(d76.q(bArr2, i18)));
                                    obj7 = obj2;
                                    unsafe10 = unsafe2;
                                    iJ14 = i19;
                                    z66Var10 = z66Var3;
                                    bArr7 = bArr2;
                                    i80 = i17;
                                    i75 = 0;
                                    i2 = i2;
                                } else {
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                unsafe2 = unsafe10;
                                obj2 = obj7;
                                i16 = i14;
                                i18 = i82;
                                i17 = i15;
                                z66Var3 = z66Var;
                                if (z == 5) {
                                    i19 = i18 + 4;
                                    i77 = i16 | i12;
                                    sj6.u(obj2, j, Float.intBitsToFloat(d76.c(bArr2, i18)));
                                    obj7 = obj2;
                                    unsafe10 = unsafe2;
                                    iJ14 = i19;
                                    z66Var10 = z66Var3;
                                    bArr7 = bArr2;
                                    i80 = i17;
                                    i75 = 0;
                                    i2 = i2;
                                } else {
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                unsafe3 = unsafe10;
                                obj2 = obj7;
                                i16 = i14;
                                i18 = i82;
                                i17 = i15;
                                z66Var3 = z66Var;
                                if (z == 0) {
                                    i77 = i16 | i12;
                                    iM = d76.m(bArr2, i18, z66Var3);
                                    obj7 = obj2;
                                    unsafe10 = unsafe3;
                                    unsafe10.putLong(obj7, j, z66Var3.b);
                                    i2 = i2;
                                    z66Var10 = z66Var3;
                                    iJ14 = iM;
                                    bArr7 = bArr2;
                                    i76 = i76;
                                    i80 = i17;
                                    i79 = i79;
                                    i75 = 0;
                                } else {
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                unsafe3 = unsafe10;
                                obj2 = obj7;
                                i16 = i14;
                                i18 = i82;
                                i17 = i15;
                                z66Var3 = z66Var;
                                if (z == 0) {
                                    i77 = i16 | i12;
                                    iJ14 = d76.j(bArr2, i18, z66Var3);
                                    unsafe3.putInt(obj2, j, z66Var3.a);
                                    obj7 = obj2;
                                    z66Var10 = z66Var3;
                                    bArr7 = bArr2;
                                    unsafe10 = unsafe3;
                                    i76 = i76;
                                    i80 = i17;
                                    i79 = i79;
                                    i75 = 0;
                                } else {
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 5:
                            case 14:
                                unsafe3 = unsafe10;
                                obj3 = obj7;
                                i16 = i14;
                                i18 = i82;
                                i17 = i15;
                                z66Var3 = z66Var;
                                if (z == 1) {
                                    iM = i18 + 8;
                                    i77 = i16 | i12;
                                    long jQ2 = d76.q(bArr, i18);
                                    obj7 = obj3;
                                    bArr2 = bArr;
                                    unsafe10 = unsafe3;
                                    unsafe10.putLong(obj7, j, jQ2);
                                    i2 = i2;
                                    z66Var10 = z66Var3;
                                    iJ14 = iM;
                                    bArr7 = bArr2;
                                    i76 = i76;
                                    i80 = i17;
                                    i79 = i79;
                                    i75 = 0;
                                } else {
                                    bArr2 = bArr;
                                    obj2 = obj3;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 6:
                            case 13:
                                unsafe3 = unsafe10;
                                obj4 = obj7;
                                i16 = i14;
                                i18 = i82;
                                bArr3 = bArr;
                                i17 = i15;
                                z66Var3 = z66Var;
                                if (z == 5) {
                                    i77 = i16 | i12;
                                    unsafe3.putInt(obj4, j, d76.c(bArr3, i18));
                                    i2 = i2;
                                    iJ14 = i18 + 4;
                                    z66Var10 = z66Var3;
                                    obj7 = obj4;
                                    i76 = i76;
                                    i80 = i17;
                                    i79 = i79;
                                    i75 = 0;
                                    bArr7 = bArr3;
                                    unsafe10 = unsafe3;
                                } else {
                                    Object obj15 = obj4;
                                    bArr2 = bArr3;
                                    obj2 = obj15;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 7:
                                unsafe3 = unsafe10;
                                obj4 = obj7;
                                i16 = i14;
                                i18 = i82;
                                bArr3 = bArr;
                                i17 = i15;
                                z66Var3 = z66Var;
                                if (z == 0) {
                                    i77 = i16 | i12;
                                    iM2 = d76.m(bArr3, i18, z66Var3);
                                    if (z66Var3.b != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    sj6.r(obj4, j, z2);
                                    bArr7 = bArr3;
                                    iJ14 = iM2;
                                    z66Var10 = z66Var3;
                                    obj7 = obj4;
                                    unsafe10 = unsafe3;
                                    i76 = i76;
                                    i80 = i17;
                                    i79 = i79;
                                    i75 = 0;
                                } else {
                                    Object obj16 = obj4;
                                    bArr2 = bArr3;
                                    obj2 = obj16;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 8:
                                unsafe3 = unsafe10;
                                obj4 = obj7;
                                i16 = i14;
                                i18 = i82;
                                bArr3 = bArr;
                                z66Var3 = z66Var;
                                if (z == 2) {
                                    if ((i11 & 536870912) != 0) {
                                        iM2 = d76.j(bArr3, i18, z66Var3);
                                        i20 = z66Var3.a;
                                        if (i20 >= 0) {
                                            c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            return 0;
                                        }
                                        i21 = i16 | i12;
                                        if (i20 == 0) {
                                            z66Var3.c = "";
                                            i26 = i21;
                                            i17 = i15;
                                        } else {
                                            length = bArr3.length;
                                            ik6 ik6Var2 = rk6.a;
                                            if ((iM2 | i20 | ((length - iM2) - i20)) >= 0) {
                                                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iM2), Integer.valueOf(i20)));
                                            }
                                            i22 = iM2 + i20;
                                            cArr = new char[i20];
                                            i23 = i10;
                                            while (true) {
                                                i24 = iM2;
                                                if (iM2 < i22) {
                                                    b3 = bArr3[i24];
                                                    if (fk6.d(b3)) {
                                                        cArr[i23] = (char) b3;
                                                        iM2 = i24 + 1;
                                                        i23++;
                                                    }
                                                }
                                            }
                                            i25 = i24;
                                            while (i25 < i22) {
                                                i27 = i25;
                                                i25 = i27 + 1;
                                                i21 = i21;
                                                b = bArr3[i27];
                                                if (fk6.d(b)) {
                                                    i28 = i23 + 1;
                                                    cArr[i23] = (char) b;
                                                    while (true) {
                                                        i23 = i28;
                                                        if (i25 < i22) {
                                                            b2 = bArr3[i25];
                                                            if (fk6.d(b2)) {
                                                                i25++;
                                                                i28 = i23 + 1;
                                                                cArr[i23] = (char) b2;
                                                            }
                                                        }
                                                    }
                                                    i21 = i21;
                                                } else {
                                                    int i811 = i15;
                                                    if (b < -32) {
                                                        if (b < -16) {
                                                            i29 = i22;
                                                            if (i25 < i29 - 2) {
                                                                c76.a("Protocol message had invalid UTF-8.");
                                                                return i10;
                                                            }
                                                            char[] cArr3 = cArr;
                                                            fk6.a(b, bArr3[i25], bArr3[i27 + 2], bArr3[i27 + 3], cArr3, i23);
                                                            i23 += 2;
                                                            cArr = cArr3;
                                                            i25 = i27 + 4;
                                                        } else {
                                                            if (i25 < i22 - 1) {
                                                                c76.a("Protocol message had invalid UTF-8.");
                                                                return i10;
                                                            }
                                                            i29 = i22;
                                                            fk6.b(b, bArr3[i25], bArr3[i27 + 2], cArr, i23);
                                                            i23++;
                                                            i25 = i27 + 3;
                                                        }
                                                        i22 = i29;
                                                    } else {
                                                        if (i25 < i22) {
                                                            c76.a("Protocol message had invalid UTF-8.");
                                                            return i10;
                                                        }
                                                        fk6.c(b, bArr3[i25], cArr, i23);
                                                        i21 = i21;
                                                        i23++;
                                                        i25 = i27 + 2;
                                                    }
                                                    i15 = i811;
                                                }
                                            }
                                            i26 = i21;
                                            i17 = i15;
                                            z66Var3.c = new String(cArr, i10, i23);
                                            iM2 = i22;
                                        }
                                        i77 = i26;
                                    } else {
                                        i17 = i15;
                                        iM2 = d76.h(bArr3, i18, z66Var3);
                                        i77 = i16 | i12;
                                    }
                                    unsafe3.putObject(obj4, j, z66Var3.c);
                                    bArr7 = bArr3;
                                    iJ14 = iM2;
                                    z66Var10 = z66Var3;
                                    obj7 = obj4;
                                    unsafe10 = unsafe3;
                                    i76 = i76;
                                    i80 = i17;
                                    i79 = i79;
                                    i75 = 0;
                                } else {
                                    i17 = i15;
                                    Object obj17 = obj4;
                                    bArr2 = bArr3;
                                    obj2 = obj17;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 9:
                                obj5 = obj7;
                                unsafe4 = unsafe10;
                                i16 = i14;
                                if (z == 2) {
                                    i30 = i16 | i12;
                                    Object objM3 = this.M(obj5, i76);
                                    int iO3 = d76.o(objM3, this.K(i76), bArr, i82, i2, z66Var);
                                    this.n(obj5, i76, objM3);
                                    i2 = i2;
                                    z66Var10 = z66Var;
                                    bArr7 = bArr;
                                    iJ14 = iO3;
                                    obj7 = obj5;
                                    unsafe10 = unsafe4;
                                    i76 = i76;
                                    i80 = i15;
                                    i75 = i10;
                                    i77 = i30;
                                    i79 = i79;
                                } else {
                                    i18 = i82;
                                    bArr2 = bArr;
                                    obj2 = obj5;
                                    z66Var3 = z66Var;
                                    unsafe2 = unsafe4;
                                    i17 = i15;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 10:
                                Object obj18 = obj7;
                                unsafe5 = unsafe10;
                                obj2 = obj18;
                                bArr2 = bArr;
                                z66Var4 = z66Var;
                                i16 = i14;
                                i31 = i82;
                                if (z == 2) {
                                    i32 = i16 | i12;
                                    iA = d76.a(bArr2, i31, z66Var4);
                                    unsafe5.putObject(obj2, j, z66Var4.c);
                                    Unsafe unsafe14 = unsafe5;
                                    obj7 = obj2;
                                    unsafe10 = unsafe14;
                                    int i812 = i15;
                                    i77 = i32;
                                    bArr7 = bArr2;
                                    i80 = i812;
                                    iJ14 = iA;
                                    z66Var10 = z66Var4;
                                    i75 = i10;
                                    i2 = i2;
                                } else {
                                    unsafe2 = unsafe5;
                                    i18 = i31;
                                    z66Var3 = z66Var4;
                                    i17 = i15;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 12:
                                Object obj19 = obj7;
                                unsafe5 = unsafe10;
                                obj2 = obj19;
                                bArr2 = bArr;
                                z66Var4 = z66Var;
                                i16 = i14;
                                i31 = i82;
                                if (z == 0) {
                                    iJ = d76.j(bArr2, i31, z66Var4);
                                    i33 = z66Var4.a;
                                    bc6 bc6VarJ4 = this.J(i76);
                                    if ((i11 & Integer.MIN_VALUE) != 0) {
                                    }
                                    i30 = i16 | i12;
                                    unsafe5.putInt(obj2, j, i33);
                                    obj7 = obj2;
                                    unsafe10 = unsafe5;
                                    iJ14 = iJ;
                                    bArr7 = bArr2;
                                    z66Var10 = z66Var4;
                                    i76 = i76;
                                    i80 = i15;
                                    i75 = i10;
                                    i77 = i30;
                                    i79 = i79;
                                } else {
                                    unsafe2 = unsafe5;
                                    i18 = i31;
                                    z66Var3 = z66Var4;
                                    i17 = i15;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 15:
                                Object obj110 = obj7;
                                unsafe5 = unsafe10;
                                obj2 = obj110;
                                bArr2 = bArr;
                                z66Var4 = z66Var;
                                i16 = i14;
                                i31 = i82;
                                if (z == 0) {
                                    i32 = i16 | i12;
                                    iA = d76.j(bArr2, i31, z66Var4);
                                    unsafe5.putInt(obj2, j, d96.a(z66Var4.a));
                                    Unsafe unsafe15 = unsafe5;
                                    obj7 = obj2;
                                    unsafe10 = unsafe15;
                                    int i813 = i15;
                                    i77 = i32;
                                    bArr7 = bArr2;
                                    i80 = i813;
                                    iJ14 = iA;
                                    z66Var10 = z66Var4;
                                    i75 = i10;
                                    i2 = i2;
                                } else {
                                    unsafe2 = unsafe5;
                                    i18 = i31;
                                    z66Var3 = z66Var4;
                                    i17 = i15;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            case 16:
                                bArr2 = bArr;
                                z66Var4 = z66Var;
                                if (z == 0) {
                                    i30 = i12 | i14;
                                    int iM5 = d76.m(bArr2, i82, z66Var4);
                                    unsafe10.putLong(obj7, j, d96.b(z66Var4.b));
                                    obj7 = obj7;
                                    unsafe10 = unsafe10;
                                    iJ14 = iM5;
                                    bArr7 = bArr2;
                                    z66Var10 = z66Var4;
                                    i76 = i76;
                                    i80 = i15;
                                    i75 = i10;
                                    i77 = i30;
                                    i79 = i79;
                                } else {
                                    Object obj111 = obj7;
                                    Unsafe unsafe16 = unsafe10;
                                    obj2 = obj111;
                                    unsafe2 = unsafe16;
                                    i18 = i82;
                                    i16 = i14;
                                    z66Var3 = z66Var4;
                                    i17 = i15;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                            default:
                                if (z == 3) {
                                    int i814 = i14 | i12;
                                    Object objM4 = this.M(obj7, i76);
                                    int iN3 = d76.n(objM4, this.K(i76), bArr, i82, i2, (i79 << 3) | 4, z66Var);
                                    this.n(obj7, i76, objM4);
                                    iJ14 = iN3;
                                    bArr7 = bArr;
                                    z66Var10 = z66Var;
                                    i76 = i76;
                                    i80 = i15;
                                    i79 = i79;
                                    i2 = i2;
                                    i77 = i814;
                                    i75 = i10;
                                } else {
                                    bArr2 = bArr;
                                    z66Var3 = z66Var;
                                    unsafe2 = unsafe10;
                                    obj2 = obj7;
                                    i16 = i14;
                                    i17 = i15;
                                    i18 = i82;
                                    unsafe = unsafe2;
                                    z66Var2 = z66Var3;
                                    i6 = i78 == true ? 1 : 0;
                                    i80 = i17;
                                    i79 = i79;
                                    i77 = i16;
                                    obj7 = obj2;
                                    i7 = i18;
                                }
                                break;
                        }
                    } else {
                        unsafe6 = unsafe10;
                        obj6 = obj7;
                        i35 = i82;
                        i80 = i80;
                        i79 = i79;
                        if (iG == 27) {
                            i36 = i78 == true ? 1 : 0;
                            obj7 = obj6;
                            i37 = i35;
                            if (iG <= 49) {
                                j3 = i11;
                                unsafe9 = m;
                                hc6VarB2 = (hc6) unsafe9.getObject(obj7, j);
                                if (!hc6VarB2.e()) {
                                    int size4 = hc6VarB2.size();
                                    hc6VarB2 = hc6VarB2.b(size4 != 0 ? size4 + size4 : 10);
                                    unsafe9.putObject(obj7, j, hc6VarB2);
                                }
                                hc6Var = hc6VarB2;
                                switch (iG) {
                                    case 18:
                                    case 35:
                                        bArr6 = bArr;
                                        this = this;
                                        i44 = i37;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        z66Var6 = z66Var;
                                        i6 = i36 == true ? 1 : 0;
                                        i45 = i2;
                                        if (z == 2) {
                                            int i910 = d76.a;
                                            ch5.a(hc6Var);
                                            iJ3 = d76.j(bArr6, i44, z66Var6);
                                            i46 = z66Var6.a + iJ3;
                                            if (iJ3 >= i46) {
                                                Double.longBitsToDouble(d76.q(bArr6, iJ3));
                                                throw null;
                                            }
                                            if (iJ3 != i46) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            iJ14 = iJ3;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            if (z == 1) {
                                                int i911 = d76.a;
                                                ch5.a(hc6Var);
                                                Double.longBitsToDouble(d76.q(bArr6, i44));
                                                throw null;
                                            }
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        bArr6 = bArr;
                                        this = this;
                                        i44 = i37;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        z66Var6 = z66Var;
                                        i6 = i36 == true ? 1 : 0;
                                        i45 = i2;
                                        if (z == 2) {
                                            int i912 = d76.a;
                                            ya6Var2 = (ya6) hc6Var;
                                            iJ3 = d76.j(bArr6, i44, z66Var6);
                                            i48 = z66Var6.a + iJ3;
                                            while (iJ3 < i48) {
                                                ya6Var2.l(Float.intBitsToFloat(d76.c(bArr6, iJ3)));
                                                iJ3 += 4;
                                            }
                                            if (iJ3 != i48) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            iJ14 = iJ3;
                                        } else if (z == 5) {
                                            i47 = i44 + 4;
                                            int i913 = d76.a;
                                            ya6Var = (ya6) hc6Var;
                                            ya6Var.l(Float.intBitsToFloat(d76.c(bArr6, i44)));
                                            while (i47 < i45) {
                                                iJ4 = d76.j(bArr6, i47, z66Var6);
                                                if (i6 == z66Var6.a) {
                                                    ya6Var.l(Float.intBitsToFloat(d76.c(bArr6, iJ4)));
                                                    i47 = iJ4 + 4;
                                                } else {
                                                    iJ14 = i47;
                                                }
                                            }
                                            iJ14 = i47;
                                        } else {
                                            iJ14 = i44;
                                        }
                                        if (iJ14 != i44) {
                                            z66Var10 = z66Var6;
                                            i2 = i45;
                                            this = this;
                                            i76 = i76;
                                            unsafe10 = unsafe;
                                            i75 = 0;
                                            bArr7 = bArr6;
                                            i78 = i6;
                                            i77 = i77;
                                        } else {
                                            z66Var2 = z66Var6;
                                            i7 = iJ14;
                                        }
                                        break;
                                    case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                                    case 21:
                                    case 37:
                                    case 38:
                                        bArr6 = bArr;
                                        this = this;
                                        i44 = i37;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        z66Var6 = z66Var;
                                        i6 = i36 == true ? 1 : 0;
                                        i45 = i2;
                                        if (z == 2) {
                                            int i914 = d76.a;
                                            ch5.a(hc6Var);
                                            iJ3 = d76.j(bArr6, i44, z66Var6);
                                            i49 = z66Var6.a + iJ3;
                                            if (iJ3 >= i49) {
                                                d76.m(bArr6, iJ3, z66Var6);
                                                throw null;
                                            }
                                            if (iJ3 != i49) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            iJ14 = iJ3;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            if (z == 0) {
                                                int i915 = d76.a;
                                                ch5.a(hc6Var);
                                                d76.m(bArr6, i44, z66Var6);
                                                long j6 = z66Var6.b;
                                                throw null;
                                            }
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        break;
                                    case 22:
                                    case AvailableCode.HMS_IS_SPOOF /* 29 */:
                                    case 39:
                                    case 43:
                                        bArr6 = bArr;
                                        i50 = i2;
                                        z66Var7 = z66Var;
                                        this = this;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        if (z == 2) {
                                            if (z == 0) {
                                                iJ3 = d76.l(i36 == true ? 1 : 0, bArr6, i37, i50, hc6Var, z66Var7);
                                                i6 = i36 == true ? 1 : 0;
                                                i45 = i50;
                                                i44 = i37;
                                                z66Var6 = z66Var7;
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i50;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            iJ3 = d76.g(bArr6, i37, hc6Var, z66Var7);
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36;
                                            i45 = i50;
                                        }
                                        iJ14 = iJ3;
                                        if (iJ14 != i44) {
                                            z66Var10 = z66Var6;
                                            i2 = i45;
                                            this = this;
                                            i76 = i76;
                                            unsafe10 = unsafe;
                                            i75 = 0;
                                            bArr7 = bArr6;
                                            i78 = i6;
                                            i77 = i77;
                                        } else {
                                            z66Var2 = z66Var6;
                                            i7 = iJ14;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case PcmRecorder.READ_INTERVAL40MS /* 40 */:
                                    case 46:
                                        bArr6 = bArr;
                                        i50 = i2;
                                        z66Var7 = z66Var;
                                        this = this;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        if (z == 2) {
                                            int i916 = d76.a;
                                            ch5.a(hc6Var);
                                            iJ3 = d76.j(bArr6, i37, z66Var7);
                                            i51 = z66Var7.a + iJ3;
                                            if (iJ3 >= i51) {
                                                d76.q(bArr6, iJ3);
                                                throw null;
                                            }
                                            if (iJ3 != i51) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36;
                                            i45 = i50;
                                            iJ14 = iJ3;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            if (z == 1) {
                                                int i917 = d76.a;
                                                ch5.a(hc6Var);
                                                d76.q(bArr6, i37);
                                                throw null;
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i50;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        bArr6 = bArr;
                                        i50 = i2;
                                        z66Var7 = z66Var;
                                        this = this;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        if (z == 2) {
                                            if (z == 5) {
                                                iJ3 = i37 + 4;
                                                int i918 = d76.a;
                                                vb6Var = (vb6) hc6Var;
                                                vb6Var.f(d76.c(bArr6, i37));
                                                while (iJ3 < i50) {
                                                    iJ5 = d76.j(bArr6, iJ3, z66Var7);
                                                    if (i36 == z66Var7.a) {
                                                        vb6Var.f(d76.c(bArr6, iJ5));
                                                        iJ3 = iJ5 + 4;
                                                    }
                                                }
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i50;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            int i919 = d76.a;
                                            vb6Var2 = (vb6) hc6Var;
                                            iJ3 = d76.j(bArr6, i37, z66Var7);
                                            i52 = z66Var7.a + iJ3;
                                            while (iJ3 < i52) {
                                                vb6Var2.f(d76.c(bArr6, iJ3));
                                                iJ3 += 4;
                                            }
                                            if (iJ3 != i52) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                        }
                                        i44 = i37;
                                        z66Var6 = z66Var7;
                                        i6 = i36;
                                        i45 = i50;
                                        iJ14 = iJ3;
                                        if (iJ14 != i44) {
                                            z66Var10 = z66Var6;
                                            i2 = i45;
                                            this = this;
                                            i76 = i76;
                                            unsafe10 = unsafe;
                                            i75 = 0;
                                            bArr7 = bArr6;
                                            i78 = i6;
                                            i77 = i77;
                                        } else {
                                            z66Var2 = z66Var6;
                                            i7 = iJ14;
                                        }
                                        break;
                                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                                    case 42:
                                        bArr6 = bArr;
                                        i50 = i2;
                                        z66Var7 = z66Var;
                                        this = this;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        if (z == 2) {
                                            int i109 = d76.a;
                                            ch5.a(hc6Var);
                                            iJ3 = d76.j(bArr6, i37, z66Var7);
                                            i53 = z66Var7.a + iJ3;
                                            if (iJ3 >= i53) {
                                                d76.m(bArr6, iJ3, z66Var7);
                                                throw null;
                                            }
                                            if (iJ3 != i53) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36;
                                            i45 = i50;
                                            iJ14 = iJ3;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            if (z == 0) {
                                                int i1010 = d76.a;
                                                ch5.a(hc6Var);
                                                d76.m(bArr6, i37, z66Var7);
                                                long j7 = z66Var7.b;
                                                throw null;
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i50;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        break;
                                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                                        bArr6 = bArr;
                                        i50 = i2;
                                        z66Var7 = z66Var;
                                        this = this;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        if (z == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                iJ3 = d76.j(bArr6, i37, z66Var7);
                                                i58 = z66Var7.a;
                                                if (i58 >= 0) {
                                                    c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i58 == 0) {
                                                    hc6Var.add("");
                                                } else {
                                                    hc6Var.add(new String(bArr6, iJ3, i58, jc6.a));
                                                    iJ3 += i58;
                                                }
                                                while (iJ3 < i50) {
                                                    iJ7 = d76.j(bArr6, iJ3, z66Var7);
                                                    if (i36 == z66Var7.a) {
                                                        iJ3 = d76.j(bArr6, iJ7, z66Var7);
                                                        i59 = z66Var7.a;
                                                        if (i59 >= 0) {
                                                            c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i59 == 0) {
                                                            hc6Var.add("");
                                                        } else {
                                                            hc6Var.add(new String(bArr6, iJ3, i59, jc6.a));
                                                            iJ3 += i59;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iJ3 = d76.j(bArr6, i37, z66Var7);
                                                i54 = z66Var7.a;
                                                if (i54 >= 0) {
                                                    c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i54 == 0) {
                                                    hc6Var.add("");
                                                } else {
                                                    i55 = iJ3 + i54;
                                                    if (rk6.g(bArr6, iJ3, i55)) {
                                                        c76.a("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                    }
                                                    hc6Var.add(new String(bArr6, iJ3, i54, jc6.a));
                                                    iJ3 = i55;
                                                }
                                                while (iJ3 < i50) {
                                                    iJ6 = d76.j(bArr6, iJ3, z66Var7);
                                                    if (i36 == z66Var7.a) {
                                                        iJ3 = d76.j(bArr6, iJ6, z66Var7);
                                                        i56 = z66Var7.a;
                                                        if (i56 >= 0) {
                                                            c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i56 == 0) {
                                                            hc6Var.add("");
                                                        } else {
                                                            i57 = iJ3 + i56;
                                                            if (rk6.g(bArr6, iJ3, i57)) {
                                                                c76.a("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            hc6Var.add(new String(bArr6, iJ3, i56, jc6.a));
                                                            iJ3 = i57;
                                                        }
                                                    }
                                                }
                                            }
                                            i44 = i37;
                                            z66Var6 = z66Var7;
                                            i6 = i36;
                                            i45 = i50;
                                            iJ14 = iJ3;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        i44 = i37;
                                        z66Var6 = z66Var7;
                                        i6 = i36 == true ? 1 : 0;
                                        i45 = i50;
                                        iJ14 = i44;
                                        if (iJ14 != i44) {
                                            z66Var10 = z66Var6;
                                            i2 = i45;
                                            this = this;
                                            i76 = i76;
                                            unsafe10 = unsafe;
                                            i75 = 0;
                                            bArr7 = bArr6;
                                            i78 = i6;
                                            i77 = i77;
                                        } else {
                                            z66Var2 = z66Var6;
                                            i7 = iJ14;
                                        }
                                        break;
                                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                                        bArr6 = bArr;
                                        z66Var8 = z66Var;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        i60 = i76;
                                        if (z == 2) {
                                            this = this;
                                            i76 = i60;
                                            i50 = i2;
                                            i44 = i37;
                                            iJ3 = d76.f(this.K(i76), i36 == true ? 1 : 0, bArr6, i44, i50, hc6Var, z66Var8);
                                            z66Var7 = z66Var8;
                                            i36 = i36 == true ? 1 : 0;
                                            bArr6 = bArr6;
                                            z66Var6 = z66Var7;
                                            i6 = i36;
                                            i45 = i50;
                                            iJ14 = iJ3;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            i76 = i60;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i2;
                                            i44 = i37;
                                            z66Var6 = z66Var8;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        break;
                                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                                        bArr6 = bArr;
                                        z66Var8 = z66Var;
                                        i77 = i77;
                                        unsafe = unsafe6;
                                        i61 = i76;
                                        if (z == 2) {
                                            iJ8 = d76.j(bArr6, i37, z66Var8);
                                            i62 = z66Var8.a;
                                            if (i62 >= 0) {
                                                c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i62 <= bArr6.length - iJ8) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            if (i62 == 0) {
                                                hc6Var.add(r86.zzb);
                                            } else {
                                                hc6Var.add(r86.zzr(bArr6, iJ8, i62));
                                                iJ8 += i62;
                                            }
                                            while (iJ8 < i2) {
                                                iJ9 = d76.j(bArr6, iJ8, z66Var8);
                                                if (i36 == z66Var8.a) {
                                                    i45 = i2;
                                                    i6 = i36 == true ? 1 : 0;
                                                    i76 = i61;
                                                    iJ14 = iJ8;
                                                    i44 = i37;
                                                    z66Var6 = z66Var8;
                                                    if (iJ14 != i44) {
                                                        z66Var10 = z66Var6;
                                                        i2 = i45;
                                                        this = this;
                                                        i76 = i76;
                                                        unsafe10 = unsafe;
                                                        i75 = 0;
                                                        bArr7 = bArr6;
                                                        i78 = i6;
                                                        i77 = i77;
                                                    } else {
                                                        z66Var2 = z66Var6;
                                                        i7 = iJ14;
                                                    }
                                                    break;
                                                } else {
                                                    iJ8 = d76.j(bArr6, iJ9, z66Var8);
                                                    i63 = z66Var8.a;
                                                    if (i63 >= 0) {
                                                        c76.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i63 <= bArr6.length - iJ8) {
                                                        c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        return 0;
                                                    }
                                                    if (i63 == 0) {
                                                        hc6Var.add(r86.zzb);
                                                    } else {
                                                        hc6Var.add(r86.zzr(bArr6, iJ8, i63));
                                                        iJ8 += i63;
                                                    }
                                                }
                                            }
                                            i45 = i2;
                                            i6 = i36 == true ? 1 : 0;
                                            i76 = i61;
                                            iJ14 = iJ8;
                                            i44 = i37;
                                            z66Var6 = z66Var8;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            i45 = i2;
                                            i6 = i36 == true ? 1 : 0;
                                            i76 = i61;
                                            i44 = i37;
                                            z66Var6 = z66Var8;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        bArr6 = bArr;
                                        i64 = i2;
                                        z66Var8 = z66Var;
                                        i65 = i37;
                                        unsafe = unsafe6;
                                        if (z == 2) {
                                            iG2 = d76.g(bArr6, i65, hc6Var, z66Var8);
                                            i66 = i36 == true ? 1 : 0;
                                            i37 = i65;
                                        } else if (z == 0) {
                                            this = this;
                                            z66Var6 = z66Var8;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i64;
                                            i44 = i65;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            i37 = i65;
                                            int iL2 = d76.l(i36 == true ? 1 : 0, bArr6, i37, i64, hc6Var, z66Var8);
                                            i66 = i36 == true ? 1 : 0;
                                            iG2 = iL2;
                                        }
                                        bc6VarJ2 = this.J(i76);
                                        xi6Var2 = this.j;
                                        xi6 xi6Var4 = oh6.a;
                                        if (bc6VarJ2 != null) {
                                            i67 = iG2;
                                            i68 = i76;
                                            i77 = i77;
                                        } else if (hc6Var != null) {
                                            size = hc6Var.size();
                                            i67 = iG2;
                                            i77 = i77;
                                            objS2 = null;
                                            i69 = 0;
                                            i70 = 0;
                                            while (i69 < size) {
                                                num = (Integer) hc6Var.get(i69);
                                                int i1011 = i76;
                                                iIntValue2 = num.intValue();
                                                if (bc6VarJ2.a(iIntValue2)) {
                                                    if (i69 != i70) {
                                                        hc6Var.set(i70, num);
                                                    }
                                                    i70++;
                                                } else {
                                                    objS2 = oh6.s(obj7, i79, iIntValue2, objS2, xi6Var2);
                                                }
                                                i69++;
                                                i76 = i1011;
                                            }
                                            i68 = i76;
                                            if (i70 != size) {
                                                hc6Var.subList(i70, size).clear();
                                            }
                                        } else {
                                            i67 = iG2;
                                            i68 = i76;
                                            i77 = i77;
                                            it = hc6Var.iterator();
                                            objS = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!bc6VarJ2.a(iIntValue)) {
                                                    objS = oh6.s(obj7, i79, iIntValue, objS, xi6Var2);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        i45 = i64;
                                        i6 = i66;
                                        i76 = i68;
                                        iJ14 = i67;
                                        i44 = i37;
                                        z66Var6 = z66Var8;
                                        if (iJ14 != i44) {
                                            z66Var10 = z66Var6;
                                            i2 = i45;
                                            this = this;
                                            i76 = i76;
                                            unsafe10 = unsafe;
                                            i75 = 0;
                                            bArr7 = bArr6;
                                            i78 = i6;
                                            i77 = i77;
                                        } else {
                                            z66Var2 = z66Var6;
                                            i7 = iJ14;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        bArr6 = bArr;
                                        i64 = i2;
                                        z66Var9 = z66Var;
                                        i65 = i37;
                                        unsafe = unsafe6;
                                        if (z == 2) {
                                            if (z == 0) {
                                                int i1012 = d76.a;
                                                vb6Var3 = (vb6) hc6Var;
                                                iJ10 = d76.j(bArr6, i65, z66Var9);
                                                vb6Var3.f(d96.a(z66Var9.a));
                                                while (iJ10 < i64) {
                                                    iJ11 = d76.j(bArr6, iJ10, z66Var9);
                                                    if (i36 == z66Var9.a) {
                                                        iJ10 = d76.j(bArr6, iJ11, z66Var9);
                                                        vb6Var3.f(d96.a(z66Var9.a));
                                                    } else {
                                                        iJ14 = iJ10;
                                                    }
                                                }
                                                iJ14 = iJ10;
                                            }
                                            this = this;
                                            z66Var6 = z66Var9;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i64;
                                            i44 = i65;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            int i1013 = d76.a;
                                            vb6Var4 = (vb6) hc6Var;
                                            iJ12 = d76.j(bArr6, i65, z66Var9);
                                            i71 = z66Var9.a + iJ12;
                                            while (iJ12 < i71) {
                                                iJ12 = d76.j(bArr6, iJ12, z66Var9);
                                                vb6Var4.f(d96.a(z66Var9.a));
                                            }
                                            if (iJ12 != i71) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            iJ14 = iJ12;
                                        }
                                        z66Var6 = z66Var9;
                                        i77 = i77;
                                        i6 = i36 == true ? 1 : 0;
                                        i45 = i64;
                                        i44 = i65;
                                        if (iJ14 != i44) {
                                            z66Var10 = z66Var6;
                                            i2 = i45;
                                            this = this;
                                            i76 = i76;
                                            unsafe10 = unsafe;
                                            i75 = 0;
                                            bArr7 = bArr6;
                                            i78 = i6;
                                            i77 = i77;
                                        } else {
                                            z66Var2 = z66Var6;
                                            i7 = iJ14;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        bArr6 = bArr;
                                        i64 = i2;
                                        z66Var9 = z66Var;
                                        i65 = i37;
                                        unsafe = unsafe6;
                                        if (z == 2) {
                                            int i1014 = d76.a;
                                            ch5.a(hc6Var);
                                            iJ12 = d76.j(bArr6, i65, z66Var9);
                                            i72 = z66Var9.a + iJ12;
                                            if (iJ12 >= i72) {
                                                d76.m(bArr6, iJ12, z66Var9);
                                                d96.b(z66Var9.b);
                                                throw null;
                                            }
                                            if (iJ12 != i72) {
                                                c76.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                return 0;
                                            }
                                            iJ14 = iJ12;
                                            z66Var6 = z66Var9;
                                            i77 = i77;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i64;
                                            i44 = i65;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            if (z == 0) {
                                                int i1015 = d76.a;
                                                ch5.a(hc6Var);
                                                d76.m(bArr6, i65, z66Var9);
                                                d96.b(z66Var9.b);
                                                throw null;
                                            }
                                            this = this;
                                            z66Var6 = z66Var9;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i64;
                                            i44 = i65;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        break;
                                    default:
                                        if (z == 3) {
                                            i73 = ((i36 == true ? 1 : 0) & (-8)) | 4;
                                            ih6VarK = this.K(i76);
                                            bArr6 = bArr;
                                            i64 = i2;
                                            unsafe = unsafe6;
                                            iD = d76.d(ih6VarK, bArr6, i37, i64, i73, z66Var);
                                            hc6Var.add(z66Var.c);
                                            while (true) {
                                                if (iD < i64) {
                                                    i74 = i37;
                                                    iJ13 = d76.j(bArr6, iD, z66Var);
                                                    if (i36 == z66Var.a) {
                                                        iD = d76.d(ih6VarK, bArr6, iJ13, i64, i73, z66Var);
                                                        hc6Var.add(z66Var.c);
                                                        i37 = i74;
                                                        unsafe = unsafe;
                                                    } else {
                                                        i65 = i74;
                                                    }
                                                } else {
                                                    i65 = i37;
                                                }
                                            }
                                            this = this;
                                            z66Var6 = z66Var;
                                            iJ14 = iD;
                                            i77 = i77;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i64;
                                            i44 = i65;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        } else {
                                            unsafe = unsafe6;
                                            bArr6 = bArr;
                                            this = this;
                                            i44 = i37;
                                            i77 = i77;
                                            z66Var6 = z66Var;
                                            i6 = i36 == true ? 1 : 0;
                                            i45 = i2;
                                            iJ14 = i44;
                                            if (iJ14 != i44) {
                                                z66Var10 = z66Var6;
                                                i2 = i45;
                                                this = this;
                                                i76 = i76;
                                                unsafe10 = unsafe;
                                                i75 = 0;
                                                bArr7 = bArr6;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                z66Var2 = z66Var6;
                                                i7 = iJ14;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                gf6Var2 = this;
                                unsafe = unsafe6;
                                i35 = i37;
                                i77 = i77;
                                i6 = i36 == true ? 1 : 0;
                                if (iG == 50) {
                                    unsafe8 = m;
                                    j2 = iArr[i76 + 2] & 1048575;
                                    switch (iG) {
                                        case 51:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            unsafe = unsafe;
                                            if (z == 1) {
                                                iM3 = i39 + 8;
                                                unsafe8.putObject(obj7, j, Double.valueOf(Double.longBitsToDouble(d76.q(bArr4, i39))));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iM3;
                                            } else {
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_240_180 /* 52 */:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            unsafe = unsafe;
                                            if (z == 5) {
                                                iM3 = i39 + 4;
                                                unsafe8.putObject(obj7, j, Float.valueOf(Float.intBitsToFloat(d76.c(bArr4, i39))));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iM3;
                                            } else {
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case 53:
                                        case TRTCCloudDef.TRTC_VIDEO_RESOLUTION_280_210 /* 54 */:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            unsafe = unsafe;
                                            if (z == 0) {
                                                iM3 = d76.m(bArr4, i39, z66Var2);
                                                unsafe8.putObject(obj7, j, Long.valueOf(z66Var2.b));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iM3;
                                            } else {
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case SpeechError.TIP_ERROR_IVP_GENERAL /* 55 */:
                                        case 62:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            unsafe = unsafe;
                                            if (z == 0) {
                                                iM3 = d76.j(bArr4, i39, z66Var2);
                                                unsafe8.putObject(obj7, j, Integer.valueOf(z66Var2.a));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iM3;
                                            } else {
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case 56:
                                        case SpeechError.TIP_ERROR_MODEL_IS_CREATING /* 65 */:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            unsafe = unsafe;
                                            if (z == 1) {
                                                iM3 = i39 + 8;
                                                unsafe8.putObject(obj7, j, Long.valueOf(d76.q(bArr4, i39)));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iM3;
                                            } else {
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case SpeechError.TIP_ERROR_IVP_TRUNCATED /* 57 */:
                                        case 64:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            unsafe = unsafe;
                                            if (z == 5) {
                                                iM3 = i39 + 4;
                                                unsafe8.putObject(obj7, j, Integer.valueOf(d76.c(bArr4, i39)));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iM3;
                                            } else {
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case 58:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            unsafe = unsafe;
                                            if (z == 0) {
                                                iM3 = d76.m(bArr4, i39, z66Var2);
                                                if (z66Var2.b != 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                unsafe8.putObject(obj7, j, Boolean.valueOf(z3));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iM3;
                                            } else {
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case SpeechError.TIP_ERROR_IVP_TOO_LOW /* 59 */:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            if (z == 2) {
                                                iJ2 = d76.j(bArr4, i39, z66Var2);
                                                i40 = z66Var2.a;
                                                if (i40 == 0) {
                                                    unsafe8.putObject(obj7, j, "");
                                                } else {
                                                    i41 = iJ2 + i40;
                                                    if ((i11 & 536870912) == 0) {
                                                    }
                                                    unsafe8.putObject(obj7, j, new String(bArr4, iJ2, i40, jc6.a));
                                                    iJ2 = i41;
                                                }
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iJ2;
                                            } else {
                                                unsafe = unsafe;
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case 60:
                                            if (z == 2) {
                                                Object objN3 = gf6Var2.N(obj7, i79, i76);
                                                int iO4 = d76.o(objN3, gf6Var2.K(i76), bArr, i35, i2, z66Var);
                                                bArr4 = bArr;
                                                z66Var2 = z66Var;
                                                gf6Var2.o(obj7, i79, i76, objN3);
                                                unsafe = unsafe;
                                                iJ14 = iO4;
                                                i38 = i76;
                                                i39 = i35;
                                            } else {
                                                z66Var2 = z66Var;
                                                bArr4 = bArr;
                                                unsafe = unsafe;
                                                i38 = i76;
                                                i39 = i35;
                                                iJ14 = i39;
                                            }
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case SpeechError.TIP_ERROR_IVP_UTTER_TOO_SHORT /* 61 */:
                                            bArr5 = bArr;
                                            z66Var5 = z66Var;
                                            i42 = i35;
                                            if (z == 2) {
                                                iA2 = d76.a(bArr5, i42, z66Var5);
                                                unsafe8.putObject(obj7, j, z66Var5.c);
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iA2;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                            }
                                            unsafe = unsafe;
                                            i38 = i76;
                                            i39 = i42;
                                            z66Var2 = z66Var5;
                                            bArr4 = bArr5;
                                            iJ14 = i39;
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case SpeechError.TIP_ERROR_IVP_NO_ENOUGH_AUDIO /* 63 */:
                                            bArr5 = bArr;
                                            z66Var5 = z66Var;
                                            i42 = i35;
                                            if (z == 0) {
                                                int iJ16 = d76.j(bArr5, i42, z66Var5);
                                                i43 = z66Var5.a;
                                                bc6VarJ = J(i76);
                                                if (bc6VarJ != null) {
                                                    unsafe8.putObject(obj7, j, Integer.valueOf(i43));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                } else {
                                                    unsafe8.putObject(obj7, j, Integer.valueOf(i43));
                                                    unsafe8.putInt(obj7, j2, i79);
                                                }
                                                iJ14 = iJ16;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                            } else {
                                                unsafe = unsafe;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                iJ14 = i39;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                            }
                                            break;
                                        case SpeechError.TIP_ERROR_ALREADY_EXIST /* 66 */:
                                            bArr5 = bArr;
                                            z66Var5 = z66Var;
                                            i42 = i35;
                                            if (z == 0) {
                                                iA2 = d76.j(bArr5, i42, z66Var5);
                                                unsafe8.putObject(obj7, j, Integer.valueOf(d96.a(z66Var5.a)));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iA2;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                            }
                                            unsafe = unsafe;
                                            i38 = i76;
                                            i39 = i42;
                                            z66Var2 = z66Var5;
                                            bArr4 = bArr5;
                                            iJ14 = i39;
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case SpeechError.TIP_ERROR_NO_GROUP /* 67 */:
                                            bArr5 = bArr;
                                            z66Var5 = z66Var;
                                            i42 = i35;
                                            if (z == 0) {
                                                iA2 = d76.m(bArr5, i42, z66Var5);
                                                unsafe8.putObject(obj7, j, Long.valueOf(d96.b(z66Var5.b)));
                                                unsafe8.putInt(obj7, j2, i79);
                                                iJ14 = iA2;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                            }
                                            unsafe = unsafe;
                                            i38 = i76;
                                            i39 = i42;
                                            z66Var2 = z66Var5;
                                            bArr4 = bArr5;
                                            iJ14 = i39;
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                        case SpeechError.TIP_ERROR_GROUP_EMPTY /* 68 */:
                                            if (z == 3) {
                                                int i1016 = ((i6 == true ? 1 : 0) & (-8)) | 4;
                                                Object objN4 = gf6Var2.N(obj7, i79, i76);
                                                z66Var5 = z66Var;
                                                int iN4 = d76.n(objN4, gf6Var2.K(i76), bArr, i35, i2, i1016, z66Var5);
                                                i42 = i35;
                                                bArr5 = bArr;
                                                gf6Var2.o(obj7, i79, i76, objN4);
                                                iJ14 = iN4;
                                                i38 = i76;
                                                i39 = i42;
                                                z66Var2 = z66Var5;
                                                bArr4 = bArr5;
                                                if (iJ14 != i39) {
                                                    this = this;
                                                    i2 = i2;
                                                    bArr7 = bArr4;
                                                    z66Var10 = z66Var2;
                                                    unsafe10 = unsafe;
                                                    i76 = i38;
                                                    i75 = 0;
                                                    i78 = i6;
                                                    i77 = i77;
                                                } else {
                                                    i7 = iJ14;
                                                    i76 = i38;
                                                }
                                                break;
                                            }
                                        default:
                                            i38 = i76;
                                            i39 = i35;
                                            bArr4 = bArr;
                                            z66Var2 = z66Var;
                                            unsafe = unsafe;
                                            iJ14 = i39;
                                            if (iJ14 != i39) {
                                                this = this;
                                                i2 = i2;
                                                bArr7 = bArr4;
                                                z66Var10 = z66Var2;
                                                unsafe10 = unsafe;
                                                i76 = i38;
                                                i75 = 0;
                                                i78 = i6;
                                                i77 = i77;
                                            } else {
                                                i7 = iJ14;
                                                i76 = i38;
                                            }
                                            break;
                                    }
                                } else {
                                    if (z == 2) {
                                        unsafe7 = m;
                                        Object objL2 = gf6Var2.L(i76);
                                        object = unsafe7.getObject(obj7, j);
                                        if (!((fe6) object).zze()) {
                                            fe6 fe6VarZzb2 = fe6.zza().zzb();
                                            ie6.a(fe6VarZzb2, object);
                                            unsafe7.putObject(obj7, j, fe6VarZzb2);
                                        }
                                        ch5.a(objL2);
                                        throw null;
                                    }
                                    unsafe = unsafe;
                                    z66Var2 = z66Var;
                                    i7 = i35;
                                }
                            }
                        } else if (z == 2) {
                            hc6VarB = (hc6) unsafe6.getObject(obj6, j);
                            if (!hc6VarB.e()) {
                                int size5 = hc6VarB.size();
                                hc6VarB = hc6VarB.b(size5 != 0 ? size5 + size5 : 10);
                                unsafe6.putObject(obj6, j, hc6VarB);
                            }
                            bArr7 = bArr;
                            i2 = i2;
                            z66Var10 = z66Var;
                            iJ14 = d76.f(this.K(i76), i78 == true ? 1 : 0, bArr7, i35, i2, hc6VarB, z66Var);
                            unsafe10 = unsafe6;
                            i76 = i76;
                            obj7 = obj;
                            i75 = 0;
                            i78 = i78 == true ? 1 : 0;
                            i79 = i79;
                            i80 = i80;
                        } else {
                            obj7 = obj6;
                            unsafe = unsafe6;
                            i77 = i77;
                            i6 = i78 == true ? 1 : 0;
                            unsafe = unsafe;
                            z66Var2 = z66Var;
                            i7 = i35;
                        }
                    }
                } else {
                    z66Var2 = z66Var;
                    unsafe = unsafe10;
                    i80 = i80;
                    i76 = i75;
                    i77 = i77;
                    i6 = i78 == true ? 1 : 0;
                    obj7 = obj7;
                    i79 = i83;
                    i7 = i82;
                }
                if (i6 == i3) {
                }
                if (this.f) {
                    da6Var = z66Var2.d;
                    da6 da6Var3 = da6.b;
                    uf6 uf6Var2 = uf6.c;
                    if (da6Var != da6.b) {
                        xe6 xe6Var2 = this.e;
                        xi6Var = this.j;
                        int i1017 = d76.a;
                        qb6VarB = da6Var.b(xe6Var2, i79);
                        if (qb6VarB == null) {
                            i2 = i2;
                            i8 = i6;
                            i9 = d76.i(i8 == true ? 1 : 0, bArr, i7, i2, z(obj7), z66Var2);
                        } else {
                            i8 = i6;
                            mb6 mb6Var2 = (mb6) obj7;
                            mb6Var2.F();
                            i2 = i2;
                            i9 = d76.b(i8 == true ? 1 : 0, bArr, i7, i2, mb6Var2, qb6VarB, xi6Var, z66Var);
                        }
                    } else {
                        i8 = i6;
                        i2 = i2;
                        i9 = d76.i(i8 == true ? 1 : 0, bArr, i7, i2, z(obj7), z66Var);
                    }
                } else {
                    i8 = i6;
                    i2 = i2;
                    i9 = d76.i(i8 == true ? 1 : 0, bArr, i7, i2, z(obj7), z66Var);
                }
                iJ14 = i9;
                bArr7 = bArr;
                z66Var10 = z66Var;
                i79 = i79;
                this = this;
                i76 = i76;
                obj7 = obj7;
                i80 = i80;
                i77 = i77;
                i75 = 0;
                i78 = i8;
                unsafe10 = unsafe;
            } else {
                i3 = i3;
                gf6Var = this;
                unsafe = unsafe10;
                i4 = 1048575;
            }
        }
        if (i80 != i4) {
            unsafe.putInt(obj7, i80, i77);
        }
        for (int i110 = gf6Var.h; i110 < gf6Var.i; i110++) {
            int[] iArr2 = gf6Var.g;
            int[] iArr3 = gf6Var.a;
            int i111 = iArr2[i110];
            int i112 = iArr3[i111];
            Object objK = sj6.k(obj7, gf6Var.H(i111) & 1048575);
            if (objK != null && gf6Var.J(i111) != null) {
                ch5.a(gf6Var.L(i111));
                throw null;
            }
        }
        if (i3 == 0) {
            if (iJ14 != i2) {
                c76.a("Failed to parse the message.");
                return 0;
            }
        } else if (iJ14 > i2 || i78 != i3) {
            c76.a("Failed to parse the message.");
            return 0;
        }
        return iJ14;
    }
}
