package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:54:0x00c1 A[PHI: r7
  0x00c1: PHI (r7v2 java.lang.String) = 
  (r7v1 java.lang.String)
  (r7v1 java.lang.String)
  (r7v3 java.lang.String)
  (r7v3 java.lang.String)
  (r7v4 java.lang.String)
  (r7v4 java.lang.String)
 binds: [B:21:0x0055, B:23:0x005b, B:26:0x0067, B:28:0x006d, B:36:0x0089, B:38:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    public static String a(ArrayList<String> arrayList) {
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        int i2 = 0;
        while (true) {
            String str = "map";
            if (i2 >= arrayList.size()) {
                Collections.reverse(arrayList);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    String str2 = arrayList.get(i3);
                    if (str2.equals("list")) {
                        int i4 = i3 - 1;
                        arrayList.set(i4, "<" + arrayList.get(i4));
                        arrayList.set(0, arrayList.get(0) + ">");
                    } else if (str2.equals("map")) {
                        int i5 = i3 - 1;
                        arrayList.set(i5, "<" + arrayList.get(i5) + ",");
                        arrayList.set(0, arrayList.get(0) + ">");
                    } else if (str2.equals("Array")) {
                        int i6 = i3 - 1;
                        arrayList.set(i6, "<" + arrayList.get(i6));
                        arrayList.set(0, arrayList.get(0) + ">");
                    }
                }
                Collections.reverse(arrayList);
                int size = arrayList.size();
                while (i < size) {
                    String str3 = arrayList.get(i);
                    i++;
                    stringBuffer.append(str3);
                }
                return stringBuffer.toString();
            }
            String str4 = arrayList.get(i2);
            if (str4.equals("java.lang.Integer") || str4.equals("int")) {
                str = "int32";
            } else if (str4.equals("java.lang.Boolean") || str4.equals("boolean")) {
                str = "bool";
            } else if (str4.equals("java.lang.Byte") || str4.equals("byte")) {
                str = "char";
            } else {
                String str5 = "double";
                if (str4.equals("java.lang.Double") || str4.equals("double")) {
                    str = str5;
                } else {
                    str5 = "float";
                    if (str4.equals("java.lang.Float") || str4.equals("float")) {
                        str = str5;
                    } else if (str4.equals("java.lang.Long") || str4.equals("long")) {
                        str = "int64";
                    } else {
                        str5 = "short";
                        if (str4.equals("java.lang.Short") || str4.equals("short")) {
                            str = str5;
                        } else {
                            if (str4.equals("java.lang.Character")) {
                                xm5.a("can not support java.lang.Character");
                                return null;
                            }
                            if (str4.equals("java.lang.String")) {
                                str = "string";
                            } else if (str4.equals("java.util.List")) {
                                str = "list";
                            } else if (!str4.equals("java.util.Map")) {
                                str = str4;
                            }
                        }
                    }
                }
            }
            arrayList.set(i2, str);
            i2++;
        }
    }
}
