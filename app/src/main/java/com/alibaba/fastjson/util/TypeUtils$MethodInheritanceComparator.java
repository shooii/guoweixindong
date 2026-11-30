package com.alibaba.fastjson.util;

import java.lang.reflect.Method;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class TypeUtils$MethodInheritanceComparator implements Comparator<Method> {
    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(Method method, Method method2) {
        int iCompareTo = method.getName().compareTo(method2.getName());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        Class<?> returnType = method.getReturnType();
        Class<?> returnType2 = method2.getReturnType();
        if (returnType.equals(returnType2)) {
            return 0;
        }
        if (returnType.isAssignableFrom(returnType2)) {
            return -1;
        }
        return returnType2.isAssignableFrom(returnType) ? 1 : 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Method method, Method method2) {
        return compare2(method, method2);
    }
}
