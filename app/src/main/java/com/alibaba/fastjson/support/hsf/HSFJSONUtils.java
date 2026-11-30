package com.alibaba.fastjson.support.hsf;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import defpackage.wq1;
import defpackage.xf2;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class HSFJSONUtils {
    static final long HASH_ARGS_TYPES = wq1.a("argsTypes");
    static final long HASH_ARGS_OBJS = wq1.a("argsObjs");

    public static Object[] parseInvocationArguments(String str, MethodLocator methodLocator) {
        String[] strArr;
        Method methodFindMethod;
        String[] strArr2;
        xf2 xf2VarG1 = xf2.g1(str);
        String str2 = null;
        if (!xf2VarG1.c1()) {
            if (!xf2VarG1.P0()) {
                return null;
            }
            if (!xf2VarG1.P0()) {
                throw new JSONException("illegal format");
            }
            int i = 0;
            ArrayList arrayList = null;
            String str3 = null;
            while (!xf2VarG1.O0()) {
                if (xf2VarG1.w0()) {
                    throw new JSONException("illegal format");
                }
                String strE2 = xf2VarG1.E2();
                if (i == 0) {
                    str2 = strE2;
                } else if (i == 1) {
                    str3 = strE2;
                } else if (i == 2) {
                    arrayList = new ArrayList();
                    arrayList.add(str2);
                    arrayList.add(str3);
                    arrayList.add(strE2);
                } else {
                    arrayList.add(strE2);
                }
                i++;
            }
            xf2VarG1.Q0();
            if (i == 0) {
                strArr = new String[0];
            } else if (i == 1) {
                strArr = new String[]{str2};
            } else if (i == 2) {
                strArr = new String[]{str2, str3};
            } else {
                String[] strArr3 = new String[arrayList.size()];
                arrayList.toArray(strArr3);
                strArr = strArr3;
            }
            return xf2VarG1.A1(methodLocator.findMethod(strArr).getGenericParameterTypes());
        }
        if (xf2VarG1.K1() != HASH_ARGS_TYPES) {
            methodFindMethod = null;
        } else {
            if (!xf2VarG1.P0()) {
                throw new JSONException("illegal format");
            }
            int i2 = 0;
            String str4 = null;
            ArrayList arrayList2 = null;
            String str5 = null;
            while (!xf2VarG1.O0()) {
                if (xf2VarG1.w0()) {
                    throw new JSONException("illegal format");
                }
                String strE3 = xf2VarG1.E2();
                if (i2 == 0) {
                    str4 = strE3;
                } else if (i2 == 1) {
                    str5 = strE3;
                } else if (i2 == 2) {
                    arrayList2 = new ArrayList();
                    arrayList2.add(str4);
                    arrayList2.add(str5);
                    arrayList2.add(strE3);
                } else {
                    arrayList2.add(strE3);
                }
                i2++;
            }
            xf2VarG1.Q0();
            if (i2 == 0) {
                strArr2 = new String[0];
            } else if (i2 == 1) {
                strArr2 = new String[]{str4};
            } else if (i2 == 2) {
                strArr2 = new String[]{str4, str5};
            } else {
                strArr2 = new String[arrayList2.size()];
                arrayList2.toArray(strArr2);
            }
            methodFindMethod = methodLocator.findMethod(strArr2);
        }
        if (methodFindMethod != null) {
            Type[] genericParameterTypes = methodFindMethod.getGenericParameterTypes();
            if (xf2VarG1.K1() == HASH_ARGS_OBJS) {
                return xf2VarG1.A1(genericParameterTypes);
            }
            throw new JSONException("illegal format");
        }
        JSONObject object = JSON.parseObject(str);
        Method methodFindMethod2 = methodLocator.findMethod((String[]) object.getObject("argsTypes", String[].class));
        JSONArray jSONArray = object.getJSONArray("argsObjs");
        if (jSONArray == null) {
            return null;
        }
        Type[] genericParameterTypes2 = methodFindMethod2.getGenericParameterTypes();
        Object[] objArr = new Object[genericParameterTypes2.length];
        for (int i3 = 0; i3 < genericParameterTypes2.length; i3++) {
            objArr[i3] = jSONArray.getObject(i3, genericParameterTypes2[i3]);
        }
        return objArr;
    }
}
