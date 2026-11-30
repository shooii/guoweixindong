package cn.jiguang.ac;

import java.util.HashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class f {
    private static Integer[] a = new Integer[64];
    private String d;
    private int e;
    private String f;
    private boolean h;
    private HashMap b = new HashMap();
    private HashMap c = new HashMap();
    private int g = Integer.MAX_VALUE;

    static {
        int i = 0;
        while (true) {
            Integer[] numArr = a;
            if (i >= numArr.length) {
                return;
            }
            numArr[i] = Integer.valueOf(i);
            i++;
        }
    }

    public f(String str, int i) {
        this.d = str;
        this.e = i;
    }

    public static Integer b(int i) {
        if (i >= 0) {
            Integer[] numArr = a;
            if (i < numArr.length) {
                return numArr[i];
            }
        }
        return Integer.valueOf(i);
    }

    public void a(int i, String str) {
        c(i);
        Integer numB = b(i);
        String strA = a(str);
        this.b.put(strA, numB);
        this.c.put(numB, strA);
    }

    public void c(int i) {
        if (i < 0 || i > this.g) {
            throw new IllegalArgumentException(this.d + " " + i + "is out of range");
        }
    }

    public String d(int i) {
        c(i);
        String str = (String) this.c.get(b(i));
        if (str != null) {
            return str;
        }
        String string = Integer.toString(i);
        if (this.f == null) {
            return string;
        }
        return this.f + string;
    }

    public void a(int i) {
        this.g = i;
    }

    private String a(String str) {
        int i = this.e;
        if (i == 2) {
            return str.toUpperCase();
        }
        return i == 3 ? str.toLowerCase() : str;
    }

    public void a(boolean z) {
        this.h = z;
    }
}
