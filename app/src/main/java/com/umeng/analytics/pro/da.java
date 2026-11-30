package com.umeng.analytics.pro;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class da {
    private static final String a = "yyyy-MM-dd HH:mm";

    public static long a(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                Date date = new SimpleDateFormat(a, Locale.getDefault()).parse(str);
                if (date != null) {
                    return date.getTime();
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    public static int b() {
        return Calendar.getInstance().get(11);
    }

    public static int a() {
        int i = Calendar.getInstance().get(7);
        if (i == 1) {
            return 7;
        }
        return i - 1;
    }

    public static String a(long j) {
        return new SimpleDateFormat(a, Locale.getDefault()).format(new Date(j));
    }
}
