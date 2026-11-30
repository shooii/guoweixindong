package cn.jiguang.m;

import android.accounts.AccountManager;
import android.accounts.AuthenticatorDescription;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.av.g;
import cn.jiguang.av.x;
import cn.jiguang.p.e;
import cn.jiguang.v.l$b;
import cn.jiguang.w.f;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map$Entry;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends cn.jiguang.au.b {
    private static long e;
    private Context a;
    private cn.jiguang.n.a b;
    private String c;
    private final HashMap<String, Boolean> d = new HashMap<>();

    public a(Context context, String str) {
        this.a = context;
        this.c = str;
        this.h = "JWake";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0290  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:146:0x0383  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:155:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:162:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:165:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:170:0x0407  */
    /* JADX WARN: Code duplicated, block: B:172:0x0416  */
    /* JADX WARN: Code duplicated, block: B:180:0x0464 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x0474  */
    /* JADX WARN: Code duplicated, block: B:188:0x0477  */
    /* JADX WARN: Code duplicated, block: B:201:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:206:0x04db  */
    /* JADX WARN: Code duplicated, block: B:207:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:209:0x04e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:224:0x0547  */
    /* JADX WARN: Code duplicated, block: B:226:0x0552  */
    /* JADX WARN: Code duplicated, block: B:229:0x0573 A[Catch: all -> 0x0608, TRY_LEAVE, TryCatch #20 {all -> 0x0608, blocks: (B:227:0x0554, B:229:0x0573), top: B:315:0x0554 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0583 A[Catch: all -> 0x0593, TryCatch #24 {all -> 0x0593, blocks: (B:231:0x057d, B:233:0x0583), top: B:323:0x057d }] */
    /* JADX WARN: Code duplicated, block: B:241:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:245:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:248:0x05d5 A[Catch: all -> 0x05bf, TryCatch #17 {all -> 0x05bf, blocks: (B:242:0x05af, B:246:0x05c3, B:248:0x05d5, B:250:0x05db, B:251:0x05de), top: B:309:0x05af }] */
    /* JADX WARN: Code duplicated, block: B:255:0x05e7 A[Catch: all -> 0x05ed, TryCatch #10 {all -> 0x05ed, blocks: (B:253:0x05e2, B:255:0x05e7, B:258:0x05ef), top: B:295:0x05e2 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0610  */
    /* JADX WARN: Code duplicated, block: B:267:0x063b A[EDGE_INSN: B:267:0x063b->B:268:0x063f BREAK  A[LOOP:3: B:225:0x0550->B:266:0x0631], PHI: r23 r24 r27
  0x063b: PHI (r23v1 java.lang.Integer) = (r23v0 java.lang.Integer), (r23v2 java.lang.Integer) binds: [B:223:0x0545, B:352:0x063b] A[DONT_GENERATE, DONT_INLINE]
  0x063b: PHI (r24v1 java.lang.String) = (r24v0 java.lang.String), (r24v2 java.lang.String) binds: [B:223:0x0545, B:352:0x063b] A[DONT_GENERATE, DONT_INLINE]
  0x063b: PHI (r27v2 java.util.HashMap) = (r27v1 java.util.HashMap), (r27v4 java.util.HashMap) binds: [B:223:0x0545, B:352:0x063b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:283:0x04d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x044f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x03c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x063b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x03fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0543 A[EDGE_INSN: B:357:0x0543->B:222:0x0543 BREAK  A[LOOP:4: B:171:0x0414->B:221:0x052f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0543 A[EDGE_INSN: B:358:0x0543->B:222:0x0543 BREAK  A[LOOP:4: B:171:0x0414->B:221:0x052f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x052f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x052f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c3  */
    /* JADX WARN: Instruction removed from duplicated block: B:233:0x0583, please report this as an issue */
    public static List<cn.jiguang.n.b> a(Context context, List<cn.jiguang.n.c> list) {
        String str;
        HashMap map;
        Integer num;
        boolean z;
        boolean z2;
        Integer num2;
        Integer num3;
        String str2;
        int i;
        int i2;
        int i3;
        String[] strArrSplit;
        int i4;
        int length;
        Integer num4;
        int i5;
        Intent intent;
        Integer num5;
        boolean z3;
        String str3;
        int i6;
        String[] strArr;
        Integer num6;
        int i7;
        boolean zBindService;
        int i8;
        boolean z4;
        int i9;
        Integer num7;
        String str4;
        String[] strArrSplit2;
        int length2;
        int i10;
        String str5;
        String[] strArr2;
        boolean zEquals;
        boolean z5;
        HashMap map2;
        String strB;
        Cursor cursorQuery;
        int i11;
        int i12;
        Intent intent2;
        int i13;
        String str6 = "content://";
        String str7 = "fail to start instrumentation caused by: ";
        Integer num8 = 102;
        Integer num9 = 4;
        Integer num10 = 64;
        Integer num11 = 16;
        Integer num12 = 8;
        Integer num13 = 2;
        int i14 = 1;
        String str8 = null;
        if (cn.jiguang.v.c.c()) {
            f.c("JWake", "is only JOperate sdk wake");
            return null;
        }
        f.c("JWake", "[wake] wakeTargets:" + list);
        cn.jiguang.h.b.b(context, "JWake");
        cn.jiguang.h.b.b(context);
        if (list == null || list.size() <= 0) {
            f.i("JWake", "there are no wakeTarget");
            return null;
        }
        HashMap map3 = new HashMap();
        map3.put("from_package", context.getPackageName());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("di", g.b(context));
        } catch (Throwable unused) {
        }
        ArrayList arrayList = new ArrayList();
        for (cn.jiguang.n.c cVar : list) {
            Integer num14 = num9;
            String str9 = str6;
            f.c("JWake", "start wake target:" + cVar);
            if (cVar == null) {
                str = "wakeTarget is null, continue another wake";
            } else if (cVar.c == 2) {
                str = "command this app is not allow to wake package:" + cVar.a + ",service:" + cVar.b;
            } else {
                try {
                    if (!TextUtils.isEmpty(cVar.l)) {
                        jSONObject.put("u_extra", cVar.l);
                    }
                    map3.put("jg_extras", jSONObject.toString());
                } catch (Throwable unused2) {
                }
                cn.jiguang.n.b bVar = new cn.jiguang.n.b();
                bVar.a = cVar.a;
                JSONObject jSONObject2 = jSONObject;
                if ((cVar.g & 1) == 0 || cVar.e == null || cn.jiguang.p.a.a(context)) {
                    str7 = str7;
                    map = map3;
                    num = num13;
                    z = false;
                } else {
                    try {
                        Bundle bundleA = cn.jiguang.p.c.a((HashMap<String, String>) map3);
                        map = map3;
                        try {
                            bundleA.putInt("type", 8);
                            Intent intent3 = cVar.e;
                            boolean zA = a(context, bundleA, intent3);
                            if (zA || (intent2 = cVar.f) == null) {
                                str7 = str7;
                                num = num13;
                                intent2 = intent3;
                            } else {
                                num = num13;
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    str7 = str7;
                                    try {
                                        sb.append("will wake backupActivity:");
                                        sb.append(intent2);
                                        f.c("JWake", sb.toString());
                                        zA = a(context, bundleA, intent2);
                                    } catch (Throwable th) {
                                        th = th;
                                        z = false;
                                        f.c("JWake", "Fail to start activity caused by:" + th);
                                        bVar.b.put(num12, 101);
                                        if ((cVar.g & 2) != 0) {
                                            z2 = z;
                                        } else {
                                            z2 = z;
                                        }
                                        if (z2) {
                                            f.c("JWake", "wake success, continue wake other target");
                                            arrayList.add(bVar);
                                            num9 = num14;
                                            str6 = str9;
                                            jSONObject = jSONObject2;
                                            map3 = map;
                                            num13 = num;
                                            str7 = str7;
                                        } else {
                                            if ((cVar.g & 8) != 0) {
                                                num2 = num11;
                                                num3 = num12;
                                                str2 = str7;
                                            } else {
                                                num2 = num11;
                                                num3 = num12;
                                                str2 = str7;
                                            }
                                            if (z2) {
                                                f.c("JWake", "instrumentation wake success, continue wake other target");
                                                arrayList.add(bVar);
                                            } else if ((cVar.g & 4) == 0) {
                                                arrayList.add(bVar);
                                                f.c("JWake", "wake end, no service or provider wake, wakeType: " + cVar.g);
                                            } else {
                                                if (TextUtils.isEmpty(cVar.b)) {
                                                    i = 0;
                                                } else if (cVar.c < 26) {
                                                    i = 3;
                                                } else {
                                                    i = 2;
                                                }
                                                if (!TextUtils.isEmpty(cVar.d)) {
                                                    i |= 4;
                                                }
                                                i2 = i;
                                                f.c("JWake", "use OLD wake up ,wake type is :" + i2);
                                                i3 = i2 & 2;
                                                if (i3 != 0) {
                                                    strArrSplit = cVar.b.split("&");
                                                    i4 = i2;
                                                    length = strArrSplit.length;
                                                    num4 = num8;
                                                    i5 = 0;
                                                    while (true) {
                                                        if (i5 < length) {
                                                            num5 = num10;
                                                            str3 = str2;
                                                            arrayList = arrayList;
                                                            num6 = num;
                                                            break;
                                                        }
                                                        String str10 = strArrSplit[i5];
                                                        int i15 = length;
                                                        int i16 = i5;
                                                        ComponentName componentName = new ComponentName(cVar.a, str10);
                                                        intent = new Intent();
                                                        intent.setComponent(componentName);
                                                        intent.setFlags(32);
                                                        Bundle bundleA2 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                                        num5 = num10;
                                                        bundleA2.putInt("type", 2);
                                                        intent.putExtras(bundleA2);
                                                        boolean zEquals2 = TextUtils.equals(str10, "cn.jpush.android.service.DaemonService");
                                                        z3 = !zEquals2;
                                                        str3 = str2;
                                                        if (i3 != 0) {
                                                            i6 = i3;
                                                            strArr = strArrSplit;
                                                            i7 = i14;
                                                            zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                            if (zBindService) {
                                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                                            }
                                                            HashMap<Integer, Integer> map4 = bVar.b;
                                                            if (zBindService) {
                                                                i8 = i7;
                                                            } else {
                                                                i8 = 102;
                                                            }
                                                            Integer numValueOf = Integer.valueOf(i8);
                                                            arrayList = arrayList;
                                                            num6 = num;
                                                            map4.put(num6, numValueOf);
                                                            f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                            if (!zBindService) {
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        i6 = i3;
                                                        arrayList = arrayList;
                                                        strArr = strArrSplit;
                                                        num6 = num;
                                                        if ((i4 & 1) != 0) {
                                                            if (context.startService(intent) != null) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            if (z4) {
                                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                                            }
                                                            HashMap<Integer, Integer> map5 = bVar.b;
                                                            if (z4) {
                                                                i9 = 1;
                                                            } else {
                                                                i9 = 102;
                                                            }
                                                            map5.put(1, Integer.valueOf(i9));
                                                            f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                            if (z4) {
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        i5 = i16 + 1;
                                                        num = num6;
                                                        arrayList = arrayList;
                                                        length = i15;
                                                        num10 = num5;
                                                        str2 = str3;
                                                        i3 = i6;
                                                        strArrSplit = strArr;
                                                        i14 = 1;
                                                    }
                                                } else {
                                                    strArrSplit = cVar.b.split("&");
                                                    i4 = i2;
                                                    length = strArrSplit.length;
                                                    num4 = num8;
                                                    i5 = 0;
                                                    while (true) {
                                                        if (i5 < length) {
                                                            num5 = num10;
                                                            str3 = str2;
                                                            arrayList = arrayList;
                                                            num6 = num;
                                                            break;
                                                        }
                                                        String str11 = strArrSplit[i5];
                                                        int i17 = length;
                                                        int i18 = i5;
                                                        ComponentName componentName2 = new ComponentName(cVar.a, str11);
                                                        intent = new Intent();
                                                        intent.setComponent(componentName2);
                                                        intent.setFlags(32);
                                                        Bundle bundleA3 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                                        num5 = num10;
                                                        bundleA3.putInt("type", 2);
                                                        intent.putExtras(bundleA3);
                                                        boolean zEquals3 = TextUtils.equals(str11, "cn.jpush.android.service.DaemonService");
                                                        z3 = !zEquals3;
                                                        str3 = str2;
                                                        if (i3 != 0) {
                                                            try {
                                                                i6 = i3;
                                                                try {
                                                                    strArr = strArrSplit;
                                                                    i7 = i14;
                                                                    try {
                                                                        zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                                        if (zBindService) {
                                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                                        }
                                                                        HashMap<Integer, Integer> map6 = bVar.b;
                                                                        if (zBindService) {
                                                                            i8 = i7;
                                                                        } else {
                                                                            i8 = 102;
                                                                        }
                                                                        Integer numValueOf2 = Integer.valueOf(i8);
                                                                        arrayList = arrayList;
                                                                        num6 = num;
                                                                        try {
                                                                            map6.put(num6, numValueOf2);
                                                                            f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                                            if (!zBindService) {
                                                                                break;
                                                                            }
                                                                            break;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            f.i("JWake", "bindService throwable:" + th.getMessage());
                                                                            bVar.b.put(num6, 101);
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        num6 = num;
                                                                        f.i("JWake", "bindService throwable:" + th.getMessage());
                                                                        bVar.b.put(num6, 101);
                                                                        if ((i4 & 1) != 0) {
                                                                            try {
                                                                                if (context.startService(intent) != null) {
                                                                                    z4 = true;
                                                                                } else {
                                                                                    z4 = false;
                                                                                }
                                                                                if (z4) {
                                                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                                                }
                                                                                HashMap<Integer, Integer> map7 = bVar.b;
                                                                                if (z4) {
                                                                                    i9 = 1;
                                                                                } else {
                                                                                    i9 = 102;
                                                                                }
                                                                                map7.put(1, Integer.valueOf(i9));
                                                                                f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                                                if (z4) {
                                                                                    break;
                                                                                    if ((i4 & 4) != 0) {
                                                                                        num7 = num14;
                                                                                        str4 = str9;
                                                                                        break;
                                                                                    }
                                                                                    strArrSplit2 = cVar.d.split("&");
                                                                                    length2 = strArrSplit2.length;
                                                                                    i10 = 0;
                                                                                    while (true) {
                                                                                        if (i10 < length2) {
                                                                                            num7 = num14;
                                                                                            str4 = str9;
                                                                                            break;
                                                                                        }
                                                                                        str5 = strArrSplit2[i10];
                                                                                        try {
                                                                                            zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                                                                            z5 = zEquals ^ true;
                                                                                            if (TextUtils.isEmpty(str5)) {
                                                                                                strArr2 = strArrSplit2;
                                                                                                num7 = num14;
                                                                                                str4 = str9;
                                                                                                i10++;
                                                                                                num14 = num7;
                                                                                                str9 = str4;
                                                                                                strArrSplit2 = strArr2;
                                                                                            } else {
                                                                                                ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                                                                                                str4 = str9;
                                                                                                try {
                                                                                                    if (!str5.startsWith(str4)) {
                                                                                                        str5 = str4 + str5;
                                                                                                    }
                                                                                                    strArr2 = strArrSplit2;
                                                                                                    map2 = map;
                                                                                                    try {
                                                                                                        map2.put("type", "4");
                                                                                                        strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                                                                                        if (TextUtils.isEmpty(strB)) {
                                                                                                            map = map2;
                                                                                                        } else {
                                                                                                            map = map2;
                                                                                                            try {
                                                                                                                str5 = str5 + strB;
                                                                                                            } catch (Throwable th4) {
                                                                                                                th = th4;
                                                                                                                num7 = num14;
                                                                                                            }
                                                                                                        }
                                                                                                        cursorQuery = contentResolver.query(Uri.parse(str5), null, null, null, null);
                                                                                                        if (cursorQuery != null) {
                                                                                                            cursorQuery.close();
                                                                                                        }
                                                                                                        num7 = num14;
                                                                                                        try {
                                                                                                            bVar.b.put(num7, 1);
                                                                                                            if (!zEquals) {
                                                                                                                cn.jiguang.h.b.b(context, "JWakedprovider");
                                                                                                            }
                                                                                                            f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                                                                                            break;
                                                                                                        } catch (Throwable th5) {
                                                                                                            th = th5;
                                                                                                            f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                                                                            bVar.b.put(num7, 101);
                                                                                                            i10++;
                                                                                                            num14 = num7;
                                                                                                            str9 = str4;
                                                                                                            strArrSplit2 = strArr2;
                                                                                                        }
                                                                                                    } catch (Throwable th6) {
                                                                                                        th = th6;
                                                                                                        map = map2;
                                                                                                    }
                                                                                                } catch (Throwable th7) {
                                                                                                    th = th7;
                                                                                                    strArr2 = strArrSplit2;
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th8) {
                                                                                            th = th8;
                                                                                            strArr2 = strArrSplit2;
                                                                                            num7 = num14;
                                                                                            str4 = str9;
                                                                                        }
                                                                                        f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                                                        bVar.b.put(num7, 101);
                                                                                        i10++;
                                                                                        num14 = num7;
                                                                                        str9 = str4;
                                                                                        strArrSplit2 = strArr2;
                                                                                    }
                                                                                    f.c("JWake", "wakeResult:" + bVar.toString());
                                                                                    ArrayList arrayList2 = arrayList;
                                                                                    arrayList2.add(bVar);
                                                                                    num9 = num7;
                                                                                    str6 = str4;
                                                                                    num13 = num6;
                                                                                    jSONObject = jSONObject2;
                                                                                    map3 = map;
                                                                                    num11 = num2;
                                                                                    num12 = num3;
                                                                                    num10 = num5;
                                                                                    str7 = str3;
                                                                                    i14 = 1;
                                                                                    str8 = null;
                                                                                    arrayList = arrayList2;
                                                                                    num8 = num4;
                                                                                }
                                                                            } catch (Throwable th9) {
                                                                                f.i("JWake", "startService throwable:" + th9.getMessage());
                                                                                bVar.b.put(1, 101);
                                                                            }
                                                                        }
                                                                        i5 = i18 + 1;
                                                                        num = num6;
                                                                        arrayList = arrayList;
                                                                        length = i17;
                                                                        num10 = num5;
                                                                        str2 = str3;
                                                                        i3 = i6;
                                                                        strArrSplit = strArr;
                                                                        i14 = 1;
                                                                    }
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    strArr = strArrSplit;
                                                                    num6 = num;
                                                                    f.i("JWake", "bindService throwable:" + th.getMessage());
                                                                    bVar.b.put(num6, 101);
                                                                    if ((i4 & 1) != 0) {
                                                                        if (context.startService(intent) != null) {
                                                                            z4 = true;
                                                                        } else {
                                                                            z4 = false;
                                                                        }
                                                                        if (z4) {
                                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                                        }
                                                                        HashMap<Integer, Integer> map8 = bVar.b;
                                                                        if (z4) {
                                                                            i9 = 1;
                                                                        } else {
                                                                            i9 = 102;
                                                                        }
                                                                        map8.put(1, Integer.valueOf(i9));
                                                                        f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                                        if (z4) {
                                                                            break;
                                                                            if ((i4 & 4) != 0) {
                                                                                num7 = num14;
                                                                                str4 = str9;
                                                                                break;
                                                                            }
                                                                            strArrSplit2 = cVar.d.split("&");
                                                                            length2 = strArrSplit2.length;
                                                                            i10 = 0;
                                                                            while (true) {
                                                                                if (i10 < length2) {
                                                                                    num7 = num14;
                                                                                    str4 = str9;
                                                                                    break;
                                                                                }
                                                                                str5 = strArrSplit2[i10];
                                                                                zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                                                                z5 = zEquals ^ true;
                                                                                if (TextUtils.isEmpty(str5)) {
                                                                                    ContentResolver contentResolver2 = context.getApplicationContext().getContentResolver();
                                                                                    str4 = str9;
                                                                                    if (!str5.startsWith(str4)) {
                                                                                        str5 = str4 + str5;
                                                                                    }
                                                                                    strArr2 = strArrSplit2;
                                                                                    map2 = map;
                                                                                    map2.put("type", "4");
                                                                                    strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                                                                    if (TextUtils.isEmpty(strB)) {
                                                                                        map = map2;
                                                                                        str5 = str5 + strB;
                                                                                    } else {
                                                                                        map = map2;
                                                                                    }
                                                                                    cursorQuery = contentResolver2.query(Uri.parse(str5), null, null, null, null);
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    num7 = num14;
                                                                                    bVar.b.put(num7, 1);
                                                                                    if (!zEquals) {
                                                                                        cn.jiguang.h.b.b(context, "JWakedprovider");
                                                                                    }
                                                                                    f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                                                                    break;
                                                                                }
                                                                                strArr2 = strArrSplit2;
                                                                                num7 = num14;
                                                                                str4 = str9;
                                                                                i10++;
                                                                                num14 = num7;
                                                                                str9 = str4;
                                                                                strArrSplit2 = strArr2;
                                                                                f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                                                bVar.b.put(num7, 101);
                                                                                i10++;
                                                                                num14 = num7;
                                                                                str9 = str4;
                                                                                strArrSplit2 = strArr2;
                                                                            }
                                                                            f.c("JWake", "wakeResult:" + bVar.toString());
                                                                            ArrayList arrayList3 = arrayList;
                                                                            arrayList3.add(bVar);
                                                                            num9 = num7;
                                                                            str6 = str4;
                                                                            num13 = num6;
                                                                            jSONObject = jSONObject2;
                                                                            map3 = map;
                                                                            num11 = num2;
                                                                            num12 = num3;
                                                                            num10 = num5;
                                                                            str7 = str3;
                                                                            i14 = 1;
                                                                            str8 = null;
                                                                            arrayList = arrayList3;
                                                                            num8 = num4;
                                                                        }
                                                                    }
                                                                    i5 = i18 + 1;
                                                                    num = num6;
                                                                    arrayList = arrayList;
                                                                    length = i17;
                                                                    num10 = num5;
                                                                    str2 = str3;
                                                                    i3 = i6;
                                                                    strArrSplit = strArr;
                                                                    i14 = 1;
                                                                }
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                                i6 = i3;
                                                            }
                                                        } else {
                                                            i6 = i3;
                                                            arrayList = arrayList;
                                                            strArr = strArrSplit;
                                                            num6 = num;
                                                        }
                                                        if ((i4 & 1) != 0) {
                                                            if (context.startService(intent) != null) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            if (z4) {
                                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                                            }
                                                            HashMap<Integer, Integer> map9 = bVar.b;
                                                            if (z4) {
                                                                i9 = 1;
                                                            } else {
                                                                i9 = 102;
                                                            }
                                                            map9.put(1, Integer.valueOf(i9));
                                                            f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                            if (z4) {
                                                                break;
                                                            }
                                                        }
                                                        i5 = i18 + 1;
                                                        num = num6;
                                                        arrayList = arrayList;
                                                        length = i17;
                                                        num10 = num5;
                                                        str2 = str3;
                                                        i3 = i6;
                                                        strArrSplit = strArr;
                                                        i14 = 1;
                                                    }
                                                }
                                                if ((i4 & 4) != 0) {
                                                    num7 = num14;
                                                    str4 = str9;
                                                    break;
                                                }
                                                strArrSplit2 = cVar.d.split("&");
                                                length2 = strArrSplit2.length;
                                                i10 = 0;
                                                while (true) {
                                                    if (i10 < length2) {
                                                        num7 = num14;
                                                        str4 = str9;
                                                        break;
                                                    }
                                                    str5 = strArrSplit2[i10];
                                                    zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                                    z5 = zEquals ^ true;
                                                    if (TextUtils.isEmpty(str5)) {
                                                        ContentResolver contentResolver3 = context.getApplicationContext().getContentResolver();
                                                        str4 = str9;
                                                        if (!str5.startsWith(str4)) {
                                                            str5 = str4 + str5;
                                                        }
                                                        strArr2 = strArrSplit2;
                                                        map2 = map;
                                                        map2.put("type", "4");
                                                        strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                                        if (TextUtils.isEmpty(strB)) {
                                                            map = map2;
                                                            str5 = str5 + strB;
                                                        } else {
                                                            map = map2;
                                                        }
                                                        cursorQuery = contentResolver3.query(Uri.parse(str5), null, null, null, null);
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        num7 = num14;
                                                        bVar.b.put(num7, 1);
                                                        if (!zEquals) {
                                                            cn.jiguang.h.b.b(context, "JWakedprovider");
                                                        }
                                                        f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                                        break;
                                                    }
                                                    strArr2 = strArrSplit2;
                                                    num7 = num14;
                                                    str4 = str9;
                                                    i10++;
                                                    num14 = num7;
                                                    str9 = str4;
                                                    strArrSplit2 = strArr2;
                                                    f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                    bVar.b.put(num7, 101);
                                                    i10++;
                                                    num14 = num7;
                                                    str9 = str4;
                                                    strArrSplit2 = strArr2;
                                                }
                                                f.c("JWake", "wakeResult:" + bVar.toString());
                                                ArrayList arrayList4 = arrayList;
                                                arrayList4.add(bVar);
                                                num9 = num7;
                                                str6 = str4;
                                                num13 = num6;
                                                jSONObject = jSONObject2;
                                                map3 = map;
                                                num11 = num2;
                                                num12 = num3;
                                                num10 = num5;
                                                str7 = str3;
                                                i14 = 1;
                                                str8 = null;
                                                arrayList = arrayList4;
                                                num8 = num4;
                                            }
                                            str7 = str2;
                                            num9 = num14;
                                            str6 = str9;
                                            jSONObject = jSONObject2;
                                            map3 = map;
                                            num13 = num;
                                            num11 = num2;
                                            num12 = num3;
                                            str8 = null;
                                        }
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    str7 = str7;
                                }
                            }
                            if (zA) {
                                try {
                                    f.c("JWake", "use ACTIVITY wake up ,start activity:" + cVar.a + "," + intent2);
                                    bVar.b.put(num12, 1);
                                    i13 = i14;
                                } catch (Throwable th13) {
                                    th = th13;
                                    z = i14;
                                    f.c("JWake", "Fail to start activity caused by:" + th);
                                    bVar.b.put(num12, 101);
                                }
                            } else {
                                bVar.b.put(num12, 101);
                                i13 = 0;
                            }
                            z = i13;
                        } catch (Throwable th14) {
                            th = th14;
                            num = num13;
                            z = false;
                            f.c("JWake", "Fail to start activity caused by:" + th);
                            bVar.b.put(num12, 101);
                            if ((cVar.g & 2) != 0) {
                                z2 = z;
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                f.c("JWake", "wake success, continue wake other target");
                                arrayList.add(bVar);
                                num9 = num14;
                                str6 = str9;
                                jSONObject = jSONObject2;
                                map3 = map;
                                num13 = num;
                                str7 = str7;
                            } else {
                                if ((cVar.g & 8) != 0) {
                                    num2 = num11;
                                    num3 = num12;
                                    str2 = str7;
                                } else {
                                    num2 = num11;
                                    num3 = num12;
                                    str2 = str7;
                                }
                                if (z2) {
                                    f.c("JWake", "instrumentation wake success, continue wake other target");
                                    arrayList.add(bVar);
                                } else if ((cVar.g & 4) == 0) {
                                    arrayList.add(bVar);
                                    f.c("JWake", "wake end, no service or provider wake, wakeType: " + cVar.g);
                                } else {
                                    if (TextUtils.isEmpty(cVar.b)) {
                                        i = 0;
                                    } else if (cVar.c < 26) {
                                        i = 3;
                                    } else {
                                        i = 2;
                                    }
                                    if (!TextUtils.isEmpty(cVar.d)) {
                                        i |= 4;
                                    }
                                    i2 = i;
                                    f.c("JWake", "use OLD wake up ,wake type is :" + i2);
                                    i3 = i2 & 2;
                                    if (i3 != 0) {
                                        strArrSplit = cVar.b.split("&");
                                        i4 = i2;
                                        length = strArrSplit.length;
                                        num4 = num8;
                                        i5 = 0;
                                        while (true) {
                                            if (i5 < length) {
                                                num5 = num10;
                                                str3 = str2;
                                                arrayList = arrayList;
                                                num6 = num;
                                                break;
                                            }
                                            String str12 = strArrSplit[i5];
                                            int i19 = length;
                                            int i110 = i5;
                                            ComponentName componentName3 = new ComponentName(cVar.a, str12);
                                            intent = new Intent();
                                            intent.setComponent(componentName3);
                                            intent.setFlags(32);
                                            Bundle bundleA4 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                            num5 = num10;
                                            bundleA4.putInt("type", 2);
                                            intent.putExtras(bundleA4);
                                            boolean zEquals4 = TextUtils.equals(str12, "cn.jpush.android.service.DaemonService");
                                            z3 = !zEquals4;
                                            str3 = str2;
                                            if (i3 != 0) {
                                                i6 = i3;
                                                strArr = strArrSplit;
                                                i7 = i14;
                                                zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                if (zBindService) {
                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                }
                                                HashMap<Integer, Integer> map10 = bVar.b;
                                                if (zBindService) {
                                                    i8 = i7;
                                                } else {
                                                    i8 = 102;
                                                }
                                                Integer numValueOf3 = Integer.valueOf(i8);
                                                arrayList = arrayList;
                                                num6 = num;
                                                map10.put(num6, numValueOf3);
                                                f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                if (!zBindService) {
                                                    break;
                                                }
                                                break;
                                                break;
                                            }
                                            i6 = i3;
                                            arrayList = arrayList;
                                            strArr = strArrSplit;
                                            num6 = num;
                                            if ((i4 & 1) != 0) {
                                                if (context.startService(intent) != null) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                }
                                                HashMap<Integer, Integer> map11 = bVar.b;
                                                if (z4) {
                                                    i9 = 1;
                                                } else {
                                                    i9 = 102;
                                                }
                                                map11.put(1, Integer.valueOf(i9));
                                                f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                if (z4) {
                                                    break;
                                                    break;
                                                }
                                            }
                                            i5 = i110 + 1;
                                            num = num6;
                                            arrayList = arrayList;
                                            length = i19;
                                            num10 = num5;
                                            str2 = str3;
                                            i3 = i6;
                                            strArrSplit = strArr;
                                            i14 = 1;
                                        }
                                    } else {
                                        strArrSplit = cVar.b.split("&");
                                        i4 = i2;
                                        length = strArrSplit.length;
                                        num4 = num8;
                                        i5 = 0;
                                        while (true) {
                                            if (i5 < length) {
                                                num5 = num10;
                                                str3 = str2;
                                                arrayList = arrayList;
                                                num6 = num;
                                                break;
                                            }
                                            String str13 = strArrSplit[i5];
                                            int i111 = length;
                                            int i112 = i5;
                                            ComponentName componentName4 = new ComponentName(cVar.a, str13);
                                            intent = new Intent();
                                            intent.setComponent(componentName4);
                                            intent.setFlags(32);
                                            Bundle bundleA5 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                            num5 = num10;
                                            bundleA5.putInt("type", 2);
                                            intent.putExtras(bundleA5);
                                            boolean zEquals5 = TextUtils.equals(str13, "cn.jpush.android.service.DaemonService");
                                            z3 = !zEquals5;
                                            str3 = str2;
                                            if (i3 != 0) {
                                                i6 = i3;
                                                strArr = strArrSplit;
                                                i7 = i14;
                                                zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                if (zBindService) {
                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                }
                                                HashMap<Integer, Integer> map12 = bVar.b;
                                                if (zBindService) {
                                                    i8 = i7;
                                                } else {
                                                    i8 = 102;
                                                }
                                                Integer numValueOf4 = Integer.valueOf(i8);
                                                arrayList = arrayList;
                                                num6 = num;
                                                map12.put(num6, numValueOf4);
                                                f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                if (!zBindService) {
                                                    break;
                                                }
                                                break;
                                                break;
                                            }
                                            i6 = i3;
                                            arrayList = arrayList;
                                            strArr = strArrSplit;
                                            num6 = num;
                                            if ((i4 & 1) != 0) {
                                                if (context.startService(intent) != null) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                }
                                                HashMap<Integer, Integer> map13 = bVar.b;
                                                if (z4) {
                                                    i9 = 1;
                                                } else {
                                                    i9 = 102;
                                                }
                                                map13.put(1, Integer.valueOf(i9));
                                                f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                if (z4) {
                                                    break;
                                                    break;
                                                }
                                            }
                                            i5 = i112 + 1;
                                            num = num6;
                                            arrayList = arrayList;
                                            length = i111;
                                            num10 = num5;
                                            str2 = str3;
                                            i3 = i6;
                                            strArrSplit = strArr;
                                            i14 = 1;
                                        }
                                    }
                                    if ((i4 & 4) != 0) {
                                        num7 = num14;
                                        str4 = str9;
                                        break;
                                    }
                                    strArrSplit2 = cVar.d.split("&");
                                    length2 = strArrSplit2.length;
                                    i10 = 0;
                                    while (true) {
                                        if (i10 < length2) {
                                            num7 = num14;
                                            str4 = str9;
                                            break;
                                        }
                                        str5 = strArrSplit2[i10];
                                        zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                        z5 = zEquals ^ true;
                                        if (TextUtils.isEmpty(str5)) {
                                            ContentResolver contentResolver4 = context.getApplicationContext().getContentResolver();
                                            str4 = str9;
                                            if (!str5.startsWith(str4)) {
                                                str5 = str4 + str5;
                                            }
                                            strArr2 = strArrSplit2;
                                            map2 = map;
                                            map2.put("type", "4");
                                            strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                            if (TextUtils.isEmpty(strB)) {
                                                map = map2;
                                                str5 = str5 + strB;
                                            } else {
                                                map = map2;
                                            }
                                            cursorQuery = contentResolver4.query(Uri.parse(str5), null, null, null, null);
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            num7 = num14;
                                            bVar.b.put(num7, 1);
                                            if (!zEquals) {
                                                cn.jiguang.h.b.b(context, "JWakedprovider");
                                            }
                                            f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                            break;
                                        }
                                        strArr2 = strArrSplit2;
                                        num7 = num14;
                                        str4 = str9;
                                        i10++;
                                        num14 = num7;
                                        str9 = str4;
                                        strArrSplit2 = strArr2;
                                        f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                        bVar.b.put(num7, 101);
                                        i10++;
                                        num14 = num7;
                                        str9 = str4;
                                        strArrSplit2 = strArr2;
                                    }
                                    f.c("JWake", "wakeResult:" + bVar.toString());
                                    ArrayList arrayList5 = arrayList;
                                    arrayList5.add(bVar);
                                    num9 = num7;
                                    str6 = str4;
                                    num13 = num6;
                                    jSONObject = jSONObject2;
                                    map3 = map;
                                    num11 = num2;
                                    num12 = num3;
                                    num10 = num5;
                                    str7 = str3;
                                    i14 = 1;
                                    str8 = null;
                                    arrayList = arrayList5;
                                    num8 = num4;
                                }
                                str7 = str2;
                                num9 = num14;
                                str6 = str9;
                                jSONObject = jSONObject2;
                                map3 = map;
                                num13 = num;
                                num11 = num2;
                                num12 = num3;
                                str8 = null;
                            }
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        map = map3;
                    }
                }
                if ((cVar.g & 2) != 0 || cVar.h == null) {
                    z2 = z;
                } else {
                    try {
                        AccountManager accountManager = (AccountManager) context.getSystemService("account");
                        if (accountManager != null) {
                            AuthenticatorDescription[] authenticatorTypes = accountManager.getAuthenticatorTypes();
                            int i20 = 0;
                            while (true) {
                                if (i20 >= authenticatorTypes.length) {
                                    z2 = z;
                                    i12 = 0;
                                    break;
                                }
                                AuthenticatorDescription authenticatorDescription = authenticatorTypes[i20];
                                AuthenticatorDescription[] authenticatorDescriptionArr = authenticatorTypes;
                                z2 = z;
                                try {
                                    if (authenticatorDescription.type.equals(cVar.h)) {
                                        Bundle bundleA6 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                        try {
                                            bundleA6.putInt("type", 16);
                                            accountManager.addAccount(authenticatorDescription.type, "cn.jiguang.sdk.wake", null, bundleA6, null, null, null);
                                            f.c("JWake", "use ACCOUNT wake up ,start add account to:" + authenticatorDescription.type);
                                            try {
                                                cn.jiguang.h.b.b(context, "JWake_account");
                                                i12 = i14;
                                                z2 = i12;
                                                break;
                                            } catch (Throwable th16) {
                                                th = th16;
                                                z2 = i14;
                                                f.c("JWake", "Fail to add account  caused by:" + th);
                                                bVar.b.put(num11, 101);
                                            }
                                        } catch (Throwable th17) {
                                            th = th17;
                                        }
                                    } else {
                                        i20++;
                                        authenticatorTypes = authenticatorDescriptionArr;
                                        z = z2;
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                }
                                f.c("JWake", "Fail to add account  caused by:" + th);
                                bVar.b.put(num11, 101);
                            }
                            if (i12 == 0) {
                                f.c("JWake", "start add account failed ,not found the target type :" + cVar.h);
                                bVar.b.put(num11, 103);
                            } else {
                                bVar.b.put(num11, 1);
                            }
                        } else {
                            z2 = z;
                            bVar.b.put(num11, num8);
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        z2 = z;
                    }
                }
                if (z2) {
                    f.c("JWake", "wake success, continue wake other target");
                    arrayList.add(bVar);
                    num9 = num14;
                    str6 = str9;
                    jSONObject = jSONObject2;
                    map3 = map;
                    num13 = num;
                    str7 = str7;
                } else {
                    if ((cVar.g & 8) != 0 || TextUtils.isEmpty(cVar.i)) {
                        num2 = num11;
                    } else {
                        try {
                            String[] strArrSplit3 = cVar.i.split("&");
                            int length3 = strArrSplit3.length;
                            num2 = num11;
                            int i21 = 0;
                            while (true) {
                                if (i21 < length3) {
                                    try {
                                        String str14 = strArrSplit3[i21];
                                        int i22 = length3;
                                        try {
                                            Bundle bundleA7 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                            i11 = i21;
                                            try {
                                                bundleA7.putInt("type", 64);
                                                num3 = num12;
                                                try {
                                                    boolean zStartInstrumentation = context.startInstrumentation(new ComponentName(cVar.a, str14), str8, bundleA7);
                                                    try {
                                                        f.c("JWake", "use INSTRUMENTATION wake up ,start instrumentation: " + cVar.a + ", " + str14 + ", state: " + zStartInstrumentation);
                                                        HashMap<Integer, Integer> map14 = bVar.b;
                                                        if (zStartInstrumentation) {
                                                            map14.put(num10, 1);
                                                            cn.jiguang.h.b.b(context, "JWakeinstrument");
                                                            z2 = zStartInstrumentation;
                                                            break;
                                                        }
                                                        map14.put(num10, num8);
                                                        z2 = zStartInstrumentation;
                                                        str2 = str7;
                                                        str7 = str2;
                                                        length3 = i22;
                                                        num12 = num3;
                                                        str8 = null;
                                                        i21 = i11 + 1;
                                                    } catch (Throwable th20) {
                                                        th = th20;
                                                        z2 = zStartInstrumentation;
                                                        try {
                                                            StringBuilder sb2 = new StringBuilder();
                                                            str2 = str7;
                                                            try {
                                                                sb2.append(str2);
                                                                sb2.append(th);
                                                                f.c("JWake", sb2.toString());
                                                                bVar.b.put(num10, 101);
                                                            } catch (Throwable th21) {
                                                                th = th21;
                                                                f.c("JWake", str2 + th);
                                                                bVar.b.put(num10, 101);
                                                                if (z2) {
                                                                    f.c("JWake", "instrumentation wake success, continue wake other target");
                                                                    arrayList.add(bVar);
                                                                } else if ((cVar.g & 4) == 0) {
                                                                    arrayList.add(bVar);
                                                                    f.c("JWake", "wake end, no service or provider wake, wakeType: " + cVar.g);
                                                                } else {
                                                                    if (TextUtils.isEmpty(cVar.b)) {
                                                                        i = 0;
                                                                    } else if (cVar.c < 26) {
                                                                        i = 3;
                                                                    } else {
                                                                        i = 2;
                                                                    }
                                                                    if (!TextUtils.isEmpty(cVar.d)) {
                                                                        i |= 4;
                                                                    }
                                                                    i2 = i;
                                                                    f.c("JWake", "use OLD wake up ,wake type is :" + i2);
                                                                    i3 = i2 & 2;
                                                                    if (i3 != 0) {
                                                                        strArrSplit = cVar.b.split("&");
                                                                        i4 = i2;
                                                                        length = strArrSplit.length;
                                                                        num4 = num8;
                                                                        i5 = 0;
                                                                        while (true) {
                                                                            if (i5 < length) {
                                                                                num5 = num10;
                                                                                str3 = str2;
                                                                                arrayList = arrayList;
                                                                                num6 = num;
                                                                                break;
                                                                            }
                                                                            String str15 = strArrSplit[i5];
                                                                            int i113 = length;
                                                                            int i114 = i5;
                                                                            ComponentName componentName5 = new ComponentName(cVar.a, str15);
                                                                            intent = new Intent();
                                                                            intent.setComponent(componentName5);
                                                                            intent.setFlags(32);
                                                                            Bundle bundleA8 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                                                            num5 = num10;
                                                                            bundleA8.putInt("type", 2);
                                                                            intent.putExtras(bundleA8);
                                                                            boolean zEquals6 = TextUtils.equals(str15, "cn.jpush.android.service.DaemonService");
                                                                            z3 = !zEquals6;
                                                                            str3 = str2;
                                                                            if (i3 != 0) {
                                                                                i6 = i3;
                                                                                strArr = strArrSplit;
                                                                                i7 = i14;
                                                                                zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                                                if (zBindService) {
                                                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                                                }
                                                                                HashMap<Integer, Integer> map15 = bVar.b;
                                                                                if (zBindService) {
                                                                                    i8 = i7;
                                                                                } else {
                                                                                    i8 = 102;
                                                                                }
                                                                                Integer numValueOf5 = Integer.valueOf(i8);
                                                                                arrayList = arrayList;
                                                                                num6 = num;
                                                                                map15.put(num6, numValueOf5);
                                                                                f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                                                if (!zBindService) {
                                                                                    break;
                                                                                }
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i6 = i3;
                                                                            arrayList = arrayList;
                                                                            strArr = strArrSplit;
                                                                            num6 = num;
                                                                            if ((i4 & 1) != 0) {
                                                                                if (context.startService(intent) != null) {
                                                                                    z4 = true;
                                                                                } else {
                                                                                    z4 = false;
                                                                                }
                                                                                if (z4) {
                                                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                                                }
                                                                                HashMap<Integer, Integer> map16 = bVar.b;
                                                                                if (z4) {
                                                                                    i9 = 1;
                                                                                } else {
                                                                                    i9 = 102;
                                                                                }
                                                                                map16.put(1, Integer.valueOf(i9));
                                                                                f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                                                if (z4) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            i5 = i114 + 1;
                                                                            num = num6;
                                                                            arrayList = arrayList;
                                                                            length = i113;
                                                                            num10 = num5;
                                                                            str2 = str3;
                                                                            i3 = i6;
                                                                            strArrSplit = strArr;
                                                                            i14 = 1;
                                                                        }
                                                                    } else {
                                                                        strArrSplit = cVar.b.split("&");
                                                                        i4 = i2;
                                                                        length = strArrSplit.length;
                                                                        num4 = num8;
                                                                        i5 = 0;
                                                                        while (true) {
                                                                            if (i5 < length) {
                                                                                num5 = num10;
                                                                                str3 = str2;
                                                                                arrayList = arrayList;
                                                                                num6 = num;
                                                                                break;
                                                                            }
                                                                            String str16 = strArrSplit[i5];
                                                                            int i115 = length;
                                                                            int i116 = i5;
                                                                            ComponentName componentName6 = new ComponentName(cVar.a, str16);
                                                                            intent = new Intent();
                                                                            intent.setComponent(componentName6);
                                                                            intent.setFlags(32);
                                                                            Bundle bundleA9 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                                                            num5 = num10;
                                                                            bundleA9.putInt("type", 2);
                                                                            intent.putExtras(bundleA9);
                                                                            boolean zEquals7 = TextUtils.equals(str16, "cn.jpush.android.service.DaemonService");
                                                                            z3 = !zEquals7;
                                                                            str3 = str2;
                                                                            if (i3 != 0) {
                                                                                i6 = i3;
                                                                                strArr = strArrSplit;
                                                                                i7 = i14;
                                                                                zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                                                if (zBindService) {
                                                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                                                }
                                                                                HashMap<Integer, Integer> map17 = bVar.b;
                                                                                if (zBindService) {
                                                                                    i8 = i7;
                                                                                } else {
                                                                                    i8 = 102;
                                                                                }
                                                                                Integer numValueOf6 = Integer.valueOf(i8);
                                                                                arrayList = arrayList;
                                                                                num6 = num;
                                                                                map17.put(num6, numValueOf6);
                                                                                f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                                                if (!zBindService) {
                                                                                    break;
                                                                                }
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i6 = i3;
                                                                            arrayList = arrayList;
                                                                            strArr = strArrSplit;
                                                                            num6 = num;
                                                                            if ((i4 & 1) != 0) {
                                                                                if (context.startService(intent) != null) {
                                                                                    z4 = true;
                                                                                } else {
                                                                                    z4 = false;
                                                                                }
                                                                                if (z4) {
                                                                                    cn.jiguang.h.b.b(context, "JWakedservice");
                                                                                }
                                                                                HashMap<Integer, Integer> map18 = bVar.b;
                                                                                if (z4) {
                                                                                    i9 = 1;
                                                                                } else {
                                                                                    i9 = 102;
                                                                                }
                                                                                map18.put(1, Integer.valueOf(i9));
                                                                                f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                                                if (z4) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            i5 = i116 + 1;
                                                                            num = num6;
                                                                            arrayList = arrayList;
                                                                            length = i115;
                                                                            num10 = num5;
                                                                            str2 = str3;
                                                                            i3 = i6;
                                                                            strArrSplit = strArr;
                                                                            i14 = 1;
                                                                        }
                                                                    }
                                                                    if ((i4 & 4) != 0) {
                                                                        num7 = num14;
                                                                        str4 = str9;
                                                                        break;
                                                                    }
                                                                    strArrSplit2 = cVar.d.split("&");
                                                                    length2 = strArrSplit2.length;
                                                                    i10 = 0;
                                                                    while (true) {
                                                                        if (i10 < length2) {
                                                                            num7 = num14;
                                                                            str4 = str9;
                                                                            break;
                                                                        }
                                                                        str5 = strArrSplit2[i10];
                                                                        zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                                                        z5 = zEquals ^ true;
                                                                        if (TextUtils.isEmpty(str5)) {
                                                                            ContentResolver contentResolver5 = context.getApplicationContext().getContentResolver();
                                                                            str4 = str9;
                                                                            if (!str5.startsWith(str4)) {
                                                                                str5 = str4 + str5;
                                                                            }
                                                                            strArr2 = strArrSplit2;
                                                                            map2 = map;
                                                                            map2.put("type", "4");
                                                                            strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                                                            if (TextUtils.isEmpty(strB)) {
                                                                                map = map2;
                                                                                str5 = str5 + strB;
                                                                            } else {
                                                                                map = map2;
                                                                            }
                                                                            cursorQuery = contentResolver5.query(Uri.parse(str5), null, null, null, null);
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            num7 = num14;
                                                                            bVar.b.put(num7, 1);
                                                                            if (!zEquals) {
                                                                                cn.jiguang.h.b.b(context, "JWakedprovider");
                                                                            }
                                                                            f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                                                            break;
                                                                        }
                                                                        strArr2 = strArrSplit2;
                                                                        num7 = num14;
                                                                        str4 = str9;
                                                                        i10++;
                                                                        num14 = num7;
                                                                        str9 = str4;
                                                                        strArrSplit2 = strArr2;
                                                                        f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                                        bVar.b.put(num7, 101);
                                                                        i10++;
                                                                        num14 = num7;
                                                                        str9 = str4;
                                                                        strArrSplit2 = strArr2;
                                                                    }
                                                                    f.c("JWake", "wakeResult:" + bVar.toString());
                                                                    ArrayList arrayList6 = arrayList;
                                                                    arrayList6.add(bVar);
                                                                    num9 = num7;
                                                                    str6 = str4;
                                                                    num13 = num6;
                                                                    jSONObject = jSONObject2;
                                                                    map3 = map;
                                                                    num11 = num2;
                                                                    num12 = num3;
                                                                    num10 = num5;
                                                                    str7 = str3;
                                                                    i14 = 1;
                                                                    str8 = null;
                                                                    arrayList = arrayList6;
                                                                    num8 = num4;
                                                                }
                                                                str7 = str2;
                                                                num9 = num14;
                                                                str6 = str9;
                                                                jSONObject = jSONObject2;
                                                                map3 = map;
                                                                num13 = num;
                                                                num11 = num2;
                                                                num12 = num3;
                                                                str8 = null;
                                                            }
                                                        } catch (Throwable th22) {
                                                            th = th22;
                                                            str2 = str7;
                                                            f.c("JWake", str2 + th);
                                                            bVar.b.put(num10, 101);
                                                            if (z2) {
                                                                f.c("JWake", "instrumentation wake success, continue wake other target");
                                                                arrayList.add(bVar);
                                                            } else if ((cVar.g & 4) == 0) {
                                                                arrayList.add(bVar);
                                                                f.c("JWake", "wake end, no service or provider wake, wakeType: " + cVar.g);
                                                            } else {
                                                                if (TextUtils.isEmpty(cVar.b)) {
                                                                    i = 0;
                                                                } else if (cVar.c < 26) {
                                                                    i = 3;
                                                                } else {
                                                                    i = 2;
                                                                }
                                                                if (!TextUtils.isEmpty(cVar.d)) {
                                                                    i |= 4;
                                                                }
                                                                i2 = i;
                                                                f.c("JWake", "use OLD wake up ,wake type is :" + i2);
                                                                i3 = i2 & 2;
                                                                if (i3 != 0) {
                                                                    strArrSplit = cVar.b.split("&");
                                                                    i4 = i2;
                                                                    length = strArrSplit.length;
                                                                    num4 = num8;
                                                                    i5 = 0;
                                                                    while (true) {
                                                                        if (i5 < length) {
                                                                            num5 = num10;
                                                                            str3 = str2;
                                                                            arrayList = arrayList;
                                                                            num6 = num;
                                                                            break;
                                                                        }
                                                                        String str17 = strArrSplit[i5];
                                                                        int i117 = length;
                                                                        int i118 = i5;
                                                                        ComponentName componentName7 = new ComponentName(cVar.a, str17);
                                                                        intent = new Intent();
                                                                        intent.setComponent(componentName7);
                                                                        intent.setFlags(32);
                                                                        Bundle bundleA10 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                                                        num5 = num10;
                                                                        bundleA10.putInt("type", 2);
                                                                        intent.putExtras(bundleA10);
                                                                        boolean zEquals8 = TextUtils.equals(str17, "cn.jpush.android.service.DaemonService");
                                                                        z3 = !zEquals8;
                                                                        str3 = str2;
                                                                        if (i3 != 0) {
                                                                            i6 = i3;
                                                                            strArr = strArrSplit;
                                                                            i7 = i14;
                                                                            zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                                            if (zBindService) {
                                                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                                                            }
                                                                            HashMap<Integer, Integer> map19 = bVar.b;
                                                                            if (zBindService) {
                                                                                i8 = i7;
                                                                            } else {
                                                                                i8 = 102;
                                                                            }
                                                                            Integer numValueOf7 = Integer.valueOf(i8);
                                                                            arrayList = arrayList;
                                                                            num6 = num;
                                                                            map19.put(num6, numValueOf7);
                                                                            f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                                            if (!zBindService) {
                                                                                break;
                                                                            }
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i6 = i3;
                                                                        arrayList = arrayList;
                                                                        strArr = strArrSplit;
                                                                        num6 = num;
                                                                        if ((i4 & 1) != 0) {
                                                                            if (context.startService(intent) != null) {
                                                                                z4 = true;
                                                                            } else {
                                                                                z4 = false;
                                                                            }
                                                                            if (z4) {
                                                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                                                            }
                                                                            HashMap<Integer, Integer> map110 = bVar.b;
                                                                            if (z4) {
                                                                                i9 = 1;
                                                                            } else {
                                                                                i9 = 102;
                                                                            }
                                                                            map110.put(1, Integer.valueOf(i9));
                                                                            f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                                            if (z4) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                        }
                                                                        i5 = i118 + 1;
                                                                        num = num6;
                                                                        arrayList = arrayList;
                                                                        length = i117;
                                                                        num10 = num5;
                                                                        str2 = str3;
                                                                        i3 = i6;
                                                                        strArrSplit = strArr;
                                                                        i14 = 1;
                                                                    }
                                                                } else {
                                                                    strArrSplit = cVar.b.split("&");
                                                                    i4 = i2;
                                                                    length = strArrSplit.length;
                                                                    num4 = num8;
                                                                    i5 = 0;
                                                                    while (true) {
                                                                        if (i5 < length) {
                                                                            num5 = num10;
                                                                            str3 = str2;
                                                                            arrayList = arrayList;
                                                                            num6 = num;
                                                                            break;
                                                                        }
                                                                        String str18 = strArrSplit[i5];
                                                                        int i119 = length;
                                                                        int i1110 = i5;
                                                                        ComponentName componentName8 = new ComponentName(cVar.a, str18);
                                                                        intent = new Intent();
                                                                        intent.setComponent(componentName8);
                                                                        intent.setFlags(32);
                                                                        Bundle bundleA11 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                                                        num5 = num10;
                                                                        bundleA11.putInt("type", 2);
                                                                        intent.putExtras(bundleA11);
                                                                        boolean zEquals9 = TextUtils.equals(str18, "cn.jpush.android.service.DaemonService");
                                                                        z3 = !zEquals9;
                                                                        str3 = str2;
                                                                        if (i3 != 0) {
                                                                            i6 = i3;
                                                                            strArr = strArrSplit;
                                                                            i7 = i14;
                                                                            zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                                            if (zBindService) {
                                                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                                                            }
                                                                            HashMap<Integer, Integer> map111 = bVar.b;
                                                                            if (zBindService) {
                                                                                i8 = i7;
                                                                            } else {
                                                                                i8 = 102;
                                                                            }
                                                                            Integer numValueOf8 = Integer.valueOf(i8);
                                                                            arrayList = arrayList;
                                                                            num6 = num;
                                                                            map111.put(num6, numValueOf8);
                                                                            f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                                            if (!zBindService) {
                                                                                break;
                                                                            }
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i6 = i3;
                                                                        arrayList = arrayList;
                                                                        strArr = strArrSplit;
                                                                        num6 = num;
                                                                        if ((i4 & 1) != 0) {
                                                                            if (context.startService(intent) != null) {
                                                                                z4 = true;
                                                                            } else {
                                                                                z4 = false;
                                                                            }
                                                                            if (z4) {
                                                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                                                            }
                                                                            HashMap<Integer, Integer> map112 = bVar.b;
                                                                            if (z4) {
                                                                                i9 = 1;
                                                                            } else {
                                                                                i9 = 102;
                                                                            }
                                                                            map112.put(1, Integer.valueOf(i9));
                                                                            f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                                            if (z4) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                        }
                                                                        i5 = i1110 + 1;
                                                                        num = num6;
                                                                        arrayList = arrayList;
                                                                        length = i119;
                                                                        num10 = num5;
                                                                        str2 = str3;
                                                                        i3 = i6;
                                                                        strArrSplit = strArr;
                                                                        i14 = 1;
                                                                    }
                                                                }
                                                                if ((i4 & 4) != 0) {
                                                                    num7 = num14;
                                                                    str4 = str9;
                                                                    break;
                                                                }
                                                                strArrSplit2 = cVar.d.split("&");
                                                                length2 = strArrSplit2.length;
                                                                i10 = 0;
                                                                while (true) {
                                                                    if (i10 < length2) {
                                                                        num7 = num14;
                                                                        str4 = str9;
                                                                        break;
                                                                    }
                                                                    str5 = strArrSplit2[i10];
                                                                    zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                                                    z5 = zEquals ^ true;
                                                                    if (TextUtils.isEmpty(str5)) {
                                                                        ContentResolver contentResolver6 = context.getApplicationContext().getContentResolver();
                                                                        str4 = str9;
                                                                        if (!str5.startsWith(str4)) {
                                                                            str5 = str4 + str5;
                                                                        }
                                                                        strArr2 = strArrSplit2;
                                                                        map2 = map;
                                                                        map2.put("type", "4");
                                                                        strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                                                        if (TextUtils.isEmpty(strB)) {
                                                                            map = map2;
                                                                            str5 = str5 + strB;
                                                                        } else {
                                                                            map = map2;
                                                                        }
                                                                        cursorQuery = contentResolver6.query(Uri.parse(str5), null, null, null, null);
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        num7 = num14;
                                                                        bVar.b.put(num7, 1);
                                                                        if (!zEquals) {
                                                                            cn.jiguang.h.b.b(context, "JWakedprovider");
                                                                        }
                                                                        f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                                                        break;
                                                                    }
                                                                    strArr2 = strArrSplit2;
                                                                    num7 = num14;
                                                                    str4 = str9;
                                                                    i10++;
                                                                    num14 = num7;
                                                                    str9 = str4;
                                                                    strArrSplit2 = strArr2;
                                                                    f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                                    bVar.b.put(num7, 101);
                                                                    i10++;
                                                                    num14 = num7;
                                                                    str9 = str4;
                                                                    strArrSplit2 = strArr2;
                                                                }
                                                                f.c("JWake", "wakeResult:" + bVar.toString());
                                                                ArrayList arrayList7 = arrayList;
                                                                arrayList7.add(bVar);
                                                                num9 = num7;
                                                                str6 = str4;
                                                                num13 = num6;
                                                                jSONObject = jSONObject2;
                                                                map3 = map;
                                                                num11 = num2;
                                                                num12 = num3;
                                                                num10 = num5;
                                                                str7 = str3;
                                                                i14 = 1;
                                                                str8 = null;
                                                                arrayList = arrayList7;
                                                                num8 = num4;
                                                            }
                                                            str7 = str2;
                                                            num9 = num14;
                                                            str6 = str9;
                                                            jSONObject = jSONObject2;
                                                            map3 = map;
                                                            num13 = num;
                                                            num11 = num2;
                                                            num12 = num3;
                                                            str8 = null;
                                                        }
                                                    }
                                                } catch (Throwable th23) {
                                                    th = th23;
                                                }
                                            } catch (Throwable th24) {
                                                th = th24;
                                                num3 = num12;
                                                StringBuilder sb3 = new StringBuilder();
                                                str2 = str7;
                                                sb3.append(str2);
                                                sb3.append(th);
                                                f.c("JWake", sb3.toString());
                                                bVar.b.put(num10, 101);
                                                str7 = str2;
                                                length3 = i22;
                                                num12 = num3;
                                                str8 = null;
                                                i21 = i11 + 1;
                                            }
                                        } catch (Throwable th25) {
                                            th = th25;
                                            i11 = i21;
                                        }
                                    } catch (Throwable th26) {
                                        th = th26;
                                        num3 = num12;
                                        str2 = str7;
                                        f.c("JWake", str2 + th);
                                        bVar.b.put(num10, 101);
                                        if (z2) {
                                            f.c("JWake", "instrumentation wake success, continue wake other target");
                                            arrayList.add(bVar);
                                        } else if ((cVar.g & 4) == 0) {
                                            arrayList.add(bVar);
                                            f.c("JWake", "wake end, no service or provider wake, wakeType: " + cVar.g);
                                        } else {
                                            if (TextUtils.isEmpty(cVar.b)) {
                                                i = 0;
                                            } else if (cVar.c < 26) {
                                                i = 3;
                                            } else {
                                                i = 2;
                                            }
                                            if (!TextUtils.isEmpty(cVar.d)) {
                                                i |= 4;
                                            }
                                            i2 = i;
                                            f.c("JWake", "use OLD wake up ,wake type is :" + i2);
                                            i3 = i2 & 2;
                                            if (i3 != 0) {
                                                strArrSplit = cVar.b.split("&");
                                                i4 = i2;
                                                length = strArrSplit.length;
                                                num4 = num8;
                                                i5 = 0;
                                                while (true) {
                                                    if (i5 < length) {
                                                        num5 = num10;
                                                        str3 = str2;
                                                        arrayList = arrayList;
                                                        num6 = num;
                                                        break;
                                                    }
                                                    String str19 = strArrSplit[i5];
                                                    int i1111 = length;
                                                    int i1112 = i5;
                                                    ComponentName componentName9 = new ComponentName(cVar.a, str19);
                                                    intent = new Intent();
                                                    intent.setComponent(componentName9);
                                                    intent.setFlags(32);
                                                    Bundle bundleA12 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                                    num5 = num10;
                                                    bundleA12.putInt("type", 2);
                                                    intent.putExtras(bundleA12);
                                                    boolean zEquals10 = TextUtils.equals(str19, "cn.jpush.android.service.DaemonService");
                                                    z3 = !zEquals10;
                                                    str3 = str2;
                                                    if (i3 != 0) {
                                                        i6 = i3;
                                                        strArr = strArrSplit;
                                                        i7 = i14;
                                                        zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                        if (zBindService) {
                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                        }
                                                        HashMap<Integer, Integer> map113 = bVar.b;
                                                        if (zBindService) {
                                                            i8 = i7;
                                                        } else {
                                                            i8 = 102;
                                                        }
                                                        Integer numValueOf9 = Integer.valueOf(i8);
                                                        arrayList = arrayList;
                                                        num6 = num;
                                                        map113.put(num6, numValueOf9);
                                                        f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                        if (!zBindService) {
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    i6 = i3;
                                                    arrayList = arrayList;
                                                    strArr = strArrSplit;
                                                    num6 = num;
                                                    if ((i4 & 1) != 0) {
                                                        if (context.startService(intent) != null) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        if (z4) {
                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                        }
                                                        HashMap<Integer, Integer> map114 = bVar.b;
                                                        if (z4) {
                                                            i9 = 1;
                                                        } else {
                                                            i9 = 102;
                                                        }
                                                        map114.put(1, Integer.valueOf(i9));
                                                        f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                        if (z4) {
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    i5 = i1112 + 1;
                                                    num = num6;
                                                    arrayList = arrayList;
                                                    length = i1111;
                                                    num10 = num5;
                                                    str2 = str3;
                                                    i3 = i6;
                                                    strArrSplit = strArr;
                                                    i14 = 1;
                                                }
                                            } else {
                                                strArrSplit = cVar.b.split("&");
                                                i4 = i2;
                                                length = strArrSplit.length;
                                                num4 = num8;
                                                i5 = 0;
                                                while (true) {
                                                    if (i5 < length) {
                                                        num5 = num10;
                                                        str3 = str2;
                                                        arrayList = arrayList;
                                                        num6 = num;
                                                        break;
                                                    }
                                                    String str110 = strArrSplit[i5];
                                                    int i1113 = length;
                                                    int i1114 = i5;
                                                    ComponentName componentName10 = new ComponentName(cVar.a, str110);
                                                    intent = new Intent();
                                                    intent.setComponent(componentName10);
                                                    intent.setFlags(32);
                                                    Bundle bundleA13 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                                    num5 = num10;
                                                    bundleA13.putInt("type", 2);
                                                    intent.putExtras(bundleA13);
                                                    boolean zEquals11 = TextUtils.equals(str110, "cn.jpush.android.service.DaemonService");
                                                    z3 = !zEquals11;
                                                    str3 = str2;
                                                    if (i3 != 0) {
                                                        i6 = i3;
                                                        strArr = strArrSplit;
                                                        i7 = i14;
                                                        zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                                        if (zBindService) {
                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                        }
                                                        HashMap<Integer, Integer> map115 = bVar.b;
                                                        if (zBindService) {
                                                            i8 = i7;
                                                        } else {
                                                            i8 = 102;
                                                        }
                                                        Integer numValueOf10 = Integer.valueOf(i8);
                                                        arrayList = arrayList;
                                                        num6 = num;
                                                        map115.put(num6, numValueOf10);
                                                        f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                                        if (!zBindService) {
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    i6 = i3;
                                                    arrayList = arrayList;
                                                    strArr = strArrSplit;
                                                    num6 = num;
                                                    if ((i4 & 1) != 0) {
                                                        if (context.startService(intent) != null) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        if (z4) {
                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                        }
                                                        HashMap<Integer, Integer> map116 = bVar.b;
                                                        if (z4) {
                                                            i9 = 1;
                                                        } else {
                                                            i9 = 102;
                                                        }
                                                        map116.put(1, Integer.valueOf(i9));
                                                        f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                                        if (z4) {
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    i5 = i1114 + 1;
                                                    num = num6;
                                                    arrayList = arrayList;
                                                    length = i1113;
                                                    num10 = num5;
                                                    str2 = str3;
                                                    i3 = i6;
                                                    strArrSplit = strArr;
                                                    i14 = 1;
                                                }
                                            }
                                            if ((i4 & 4) != 0) {
                                                num7 = num14;
                                                str4 = str9;
                                                break;
                                            }
                                            strArrSplit2 = cVar.d.split("&");
                                            length2 = strArrSplit2.length;
                                            i10 = 0;
                                            while (true) {
                                                if (i10 < length2) {
                                                    num7 = num14;
                                                    str4 = str9;
                                                    break;
                                                }
                                                str5 = strArrSplit2[i10];
                                                zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                                z5 = zEquals ^ true;
                                                if (TextUtils.isEmpty(str5)) {
                                                    ContentResolver contentResolver7 = context.getApplicationContext().getContentResolver();
                                                    str4 = str9;
                                                    if (!str5.startsWith(str4)) {
                                                        str5 = str4 + str5;
                                                    }
                                                    strArr2 = strArrSplit2;
                                                    map2 = map;
                                                    map2.put("type", "4");
                                                    strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                                    if (TextUtils.isEmpty(strB)) {
                                                        map = map2;
                                                        str5 = str5 + strB;
                                                    } else {
                                                        map = map2;
                                                    }
                                                    cursorQuery = contentResolver7.query(Uri.parse(str5), null, null, null, null);
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    num7 = num14;
                                                    bVar.b.put(num7, 1);
                                                    if (!zEquals) {
                                                        cn.jiguang.h.b.b(context, "JWakedprovider");
                                                    }
                                                    f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                                    break;
                                                }
                                                strArr2 = strArrSplit2;
                                                num7 = num14;
                                                str4 = str9;
                                                i10++;
                                                num14 = num7;
                                                str9 = str4;
                                                strArrSplit2 = strArr2;
                                                f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                bVar.b.put(num7, 101);
                                                i10++;
                                                num14 = num7;
                                                str9 = str4;
                                                strArrSplit2 = strArr2;
                                            }
                                            f.c("JWake", "wakeResult:" + bVar.toString());
                                            ArrayList arrayList8 = arrayList;
                                            arrayList8.add(bVar);
                                            num9 = num7;
                                            str6 = str4;
                                            num13 = num6;
                                            jSONObject = jSONObject2;
                                            map3 = map;
                                            num11 = num2;
                                            num12 = num3;
                                            num10 = num5;
                                            str7 = str3;
                                            i14 = 1;
                                            str8 = null;
                                            arrayList = arrayList8;
                                            num8 = num4;
                                        }
                                        str7 = str2;
                                        num9 = num14;
                                        str6 = str9;
                                        jSONObject = jSONObject2;
                                        map3 = map;
                                        num13 = num;
                                        num11 = num2;
                                        num12 = num3;
                                        str8 = null;
                                    }
                                }
                            }
                            str2 = str7;
                        } catch (Throwable th27) {
                            th = th27;
                            num2 = num11;
                        }
                        if (z2) {
                            f.c("JWake", "instrumentation wake success, continue wake other target");
                            arrayList.add(bVar);
                        } else if ((cVar.g & 4) == 0) {
                            arrayList.add(bVar);
                            f.c("JWake", "wake end, no service or provider wake, wakeType: " + cVar.g);
                        } else {
                            if (TextUtils.isEmpty(cVar.b)) {
                                i = 0;
                            } else if (cVar.c < 26) {
                                i = 3;
                            } else {
                                i = 2;
                            }
                            if (!TextUtils.isEmpty(cVar.d)) {
                                i |= 4;
                            }
                            i2 = i;
                            f.c("JWake", "use OLD wake up ,wake type is :" + i2);
                            i3 = i2 & 2;
                            if (i3 != 0 && (i2 & 1) == 0) {
                                i4 = i2;
                                num4 = num8;
                            } else {
                                strArrSplit = cVar.b.split("&");
                                i4 = i2;
                                length = strArrSplit.length;
                                num4 = num8;
                                i5 = 0;
                                while (true) {
                                    if (i5 < length) {
                                        String str111 = strArrSplit[i5];
                                        int i1115 = length;
                                        int i1116 = i5;
                                        ComponentName componentName11 = new ComponentName(cVar.a, str111);
                                        intent = new Intent();
                                        intent.setComponent(componentName11);
                                        intent.setFlags(32);
                                        Bundle bundleA14 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                        num5 = num10;
                                        bundleA14.putInt("type", 2);
                                        intent.putExtras(bundleA14);
                                        boolean zEquals12 = TextUtils.equals(str111, "cn.jpush.android.service.DaemonService");
                                        z3 = !zEquals12;
                                        str3 = str2;
                                        if (i3 != 0) {
                                            i6 = i3;
                                            strArr = strArrSplit;
                                            i7 = i14;
                                            zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                            if (zBindService && !zEquals12) {
                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                            }
                                            HashMap<Integer, Integer> map117 = bVar.b;
                                            if (zBindService) {
                                                i8 = i7;
                                            } else {
                                                i8 = 102;
                                            }
                                            Integer numValueOf11 = Integer.valueOf(i8);
                                            arrayList = arrayList;
                                            num6 = num;
                                            map117.put(num6, numValueOf11);
                                            f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                            if (!zBindService) {
                                                break;
                                            }
                                            break;
                                            break;
                                        }
                                        i6 = i3;
                                        arrayList = arrayList;
                                        strArr = strArrSplit;
                                        num6 = num;
                                        if ((i4 & 1) != 0) {
                                            if (context.startService(intent) != null) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4 && !zEquals12) {
                                                cn.jiguang.h.b.b(context, "JWakedservice");
                                            }
                                            HashMap<Integer, Integer> map118 = bVar.b;
                                            if (z4) {
                                                i9 = 1;
                                            } else {
                                                i9 = 102;
                                            }
                                            map118.put(1, Integer.valueOf(i9));
                                            f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                            if (z4) {
                                                break;
                                                break;
                                            }
                                        }
                                        i5 = i1116 + 1;
                                        num = num6;
                                        arrayList = arrayList;
                                        length = i1115;
                                        num10 = num5;
                                        str2 = str3;
                                        i3 = i6;
                                        strArrSplit = strArr;
                                        i14 = 1;
                                    }
                                }
                                if ((i4 & 4) != 0) {
                                    num7 = num14;
                                    str4 = str9;
                                    break;
                                }
                                strArrSplit2 = cVar.d.split("&");
                                length2 = strArrSplit2.length;
                                i10 = 0;
                                while (true) {
                                    if (i10 < length2) {
                                        num7 = num14;
                                        str4 = str9;
                                        break;
                                    }
                                    str5 = strArrSplit2[i10];
                                    zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                    z5 = zEquals ^ true;
                                    if (TextUtils.isEmpty(str5)) {
                                        ContentResolver contentResolver8 = context.getApplicationContext().getContentResolver();
                                        str4 = str9;
                                        if (!str5.startsWith(str4)) {
                                            str5 = str4 + str5;
                                        }
                                        strArr2 = strArrSplit2;
                                        map2 = map;
                                        map2.put("type", "4");
                                        strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                        if (TextUtils.isEmpty(strB)) {
                                            map = map2;
                                            str5 = str5 + strB;
                                        } else {
                                            map = map2;
                                        }
                                        cursorQuery = contentResolver8.query(Uri.parse(str5), null, null, null, null);
                                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                                            cursorQuery.close();
                                        }
                                        num7 = num14;
                                        bVar.b.put(num7, 1);
                                        if (!zEquals) {
                                            cn.jiguang.h.b.b(context, "JWakedprovider");
                                        }
                                        f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                        break;
                                    }
                                    strArr2 = strArrSplit2;
                                    num7 = num14;
                                    str4 = str9;
                                    i10++;
                                    num14 = num7;
                                    str9 = str4;
                                    strArrSplit2 = strArr2;
                                }
                                f.c("JWake", "wakeResult:" + bVar.toString());
                                ArrayList arrayList9 = arrayList;
                                arrayList9.add(bVar);
                                num9 = num7;
                                str6 = str4;
                                num13 = num6;
                                jSONObject = jSONObject2;
                                map3 = map;
                                num11 = num2;
                                num12 = num3;
                                num10 = num5;
                                str7 = str3;
                                i14 = 1;
                                str8 = null;
                                arrayList = arrayList9;
                                num8 = num4;
                            }
                            num5 = num10;
                            str3 = str2;
                            arrayList = arrayList;
                            num6 = num;
                            if ((i4 & 4) != 0) {
                                num7 = num14;
                                str4 = str9;
                                break;
                            }
                            strArrSplit2 = cVar.d.split("&");
                            length2 = strArrSplit2.length;
                            i10 = 0;
                            while (true) {
                                if (i10 < length2) {
                                    num7 = num14;
                                    str4 = str9;
                                    break;
                                }
                                str5 = strArrSplit2[i10];
                                zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                                z5 = zEquals ^ true;
                                if (TextUtils.isEmpty(str5)) {
                                    ContentResolver contentResolver9 = context.getApplicationContext().getContentResolver();
                                    str4 = str9;
                                    if (!str5.startsWith(str4)) {
                                        str5 = str4 + str5;
                                    }
                                    strArr2 = strArrSplit2;
                                    map2 = map;
                                    map2.put("type", "4");
                                    strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                    if (TextUtils.isEmpty(strB)) {
                                        map = map2;
                                        str5 = str5 + strB;
                                    } else {
                                        map = map2;
                                    }
                                    cursorQuery = contentResolver9.query(Uri.parse(str5), null, null, null, null);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    num7 = num14;
                                    bVar.b.put(num7, 1);
                                    if (!zEquals) {
                                        cn.jiguang.h.b.b(context, "JWakedprovider");
                                    }
                                    f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                    break;
                                }
                                strArr2 = strArrSplit2;
                                num7 = num14;
                                str4 = str9;
                                i10++;
                                num14 = num7;
                                str9 = str4;
                                strArrSplit2 = strArr2;
                            }
                            f.c("JWake", "wakeResult:" + bVar.toString());
                            ArrayList arrayList10 = arrayList;
                            arrayList10.add(bVar);
                            num9 = num7;
                            str6 = str4;
                            num13 = num6;
                            jSONObject = jSONObject2;
                            map3 = map;
                            num11 = num2;
                            num12 = num3;
                            num10 = num5;
                            str7 = str3;
                            i14 = 1;
                            str8 = null;
                            arrayList = arrayList10;
                            num8 = num4;
                        }
                        str7 = str2;
                        num9 = num14;
                        str6 = str9;
                        jSONObject = jSONObject2;
                        map3 = map;
                        num13 = num;
                        num11 = num2;
                        num12 = num3;
                        str8 = null;
                    }
                    num3 = num12;
                    str2 = str7;
                    if (z2) {
                        f.c("JWake", "instrumentation wake success, continue wake other target");
                        arrayList.add(bVar);
                    } else if ((cVar.g & 4) == 0) {
                        arrayList.add(bVar);
                        f.c("JWake", "wake end, no service or provider wake, wakeType: " + cVar.g);
                    } else {
                        if (TextUtils.isEmpty(cVar.b)) {
                            i = 0;
                        } else if (cVar.c < 26) {
                            i = 3;
                        } else {
                            i = 2;
                        }
                        if (!TextUtils.isEmpty(cVar.d)) {
                            i |= 4;
                        }
                        i2 = i;
                        f.c("JWake", "use OLD wake up ,wake type is :" + i2);
                        i3 = i2 & 2;
                        if (i3 != 0) {
                            strArrSplit = cVar.b.split("&");
                            i4 = i2;
                            length = strArrSplit.length;
                            num4 = num8;
                            i5 = 0;
                            while (true) {
                                if (i5 < length) {
                                    num5 = num10;
                                    str3 = str2;
                                    arrayList = arrayList;
                                    num6 = num;
                                    break;
                                }
                                String str112 = strArrSplit[i5];
                                int i1117 = length;
                                int i1118 = i5;
                                ComponentName componentName12 = new ComponentName(cVar.a, str112);
                                intent = new Intent();
                                intent.setComponent(componentName12);
                                intent.setFlags(32);
                                Bundle bundleA15 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                num5 = num10;
                                bundleA15.putInt("type", 2);
                                intent.putExtras(bundleA15);
                                boolean zEquals13 = TextUtils.equals(str112, "cn.jpush.android.service.DaemonService");
                                z3 = !zEquals13;
                                str3 = str2;
                                if (i3 != 0) {
                                    i6 = i3;
                                    strArr = strArrSplit;
                                    i7 = i14;
                                    zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                    if (zBindService) {
                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                    }
                                    HashMap<Integer, Integer> map119 = bVar.b;
                                    if (zBindService) {
                                        i8 = i7;
                                    } else {
                                        i8 = 102;
                                    }
                                    Integer numValueOf12 = Integer.valueOf(i8);
                                    arrayList = arrayList;
                                    num6 = num;
                                    map119.put(num6, numValueOf12);
                                    f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                    if (!zBindService) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                i6 = i3;
                                arrayList = arrayList;
                                strArr = strArrSplit;
                                num6 = num;
                                if ((i4 & 1) != 0) {
                                    if (context.startService(intent) != null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                    }
                                    HashMap<Integer, Integer> map1110 = bVar.b;
                                    if (z4) {
                                        i9 = 1;
                                    } else {
                                        i9 = 102;
                                    }
                                    map1110.put(1, Integer.valueOf(i9));
                                    f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                    if (z4) {
                                        break;
                                        break;
                                    }
                                }
                                i5 = i1118 + 1;
                                num = num6;
                                arrayList = arrayList;
                                length = i1117;
                                num10 = num5;
                                str2 = str3;
                                i3 = i6;
                                strArrSplit = strArr;
                                i14 = 1;
                            }
                        } else {
                            strArrSplit = cVar.b.split("&");
                            i4 = i2;
                            length = strArrSplit.length;
                            num4 = num8;
                            i5 = 0;
                            while (true) {
                                if (i5 < length) {
                                    num5 = num10;
                                    str3 = str2;
                                    arrayList = arrayList;
                                    num6 = num;
                                    break;
                                }
                                String str113 = strArrSplit[i5];
                                int i1119 = length;
                                int i11110 = i5;
                                ComponentName componentName13 = new ComponentName(cVar.a, str113);
                                intent = new Intent();
                                intent.setComponent(componentName13);
                                intent.setFlags(32);
                                Bundle bundleA16 = cn.jiguang.p.c.a((HashMap<String, String>) map);
                                num5 = num10;
                                bundleA16.putInt("type", 2);
                                intent.putExtras(bundleA16);
                                boolean zEquals14 = TextUtils.equals(str113, "cn.jpush.android.service.DaemonService");
                                z3 = !zEquals14;
                                str3 = str2;
                                if (i3 != 0) {
                                    i6 = i3;
                                    strArr = strArrSplit;
                                    i7 = i14;
                                    zBindService = context.getApplicationContext().bindService(intent, new a$b(context), i7);
                                    if (zBindService) {
                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                    }
                                    HashMap<Integer, Integer> map1111 = bVar.b;
                                    if (zBindService) {
                                        i8 = i7;
                                    } else {
                                        i8 = 102;
                                    }
                                    Integer numValueOf13 = Integer.valueOf(i8);
                                    arrayList = arrayList;
                                    num6 = num;
                                    map1111.put(num6, numValueOf13);
                                    f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z3);
                                    if (!zBindService) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                i6 = i3;
                                arrayList = arrayList;
                                strArr = strArrSplit;
                                num6 = num;
                                if ((i4 & 1) != 0) {
                                    if (context.startService(intent) != null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                    }
                                    HashMap<Integer, Integer> map1112 = bVar.b;
                                    if (z4) {
                                        i9 = 1;
                                    } else {
                                        i9 = 102;
                                    }
                                    map1112.put(1, Integer.valueOf(i9));
                                    f.c("JWake", "use startService wake up, state: " + z4 + ", is d config: " + z3);
                                    if (z4) {
                                        break;
                                        break;
                                    }
                                }
                                i5 = i11110 + 1;
                                num = num6;
                                arrayList = arrayList;
                                length = i1119;
                                num10 = num5;
                                str2 = str3;
                                i3 = i6;
                                strArrSplit = strArr;
                                i14 = 1;
                            }
                        }
                        if ((i4 & 4) != 0) {
                            num7 = num14;
                            str4 = str9;
                            break;
                        }
                        strArrSplit2 = cVar.d.split("&");
                        length2 = strArrSplit2.length;
                        i10 = 0;
                        while (true) {
                            if (i10 < length2) {
                                num7 = num14;
                                str4 = str9;
                                break;
                            }
                            str5 = strArrSplit2[i10];
                            zEquals = TextUtils.equals(str5, cVar.a + ".DownloadProvider");
                            z5 = zEquals ^ true;
                            if (TextUtils.isEmpty(str5)) {
                                ContentResolver contentResolver10 = context.getApplicationContext().getContentResolver();
                                str4 = str9;
                                if (!str5.startsWith(str4)) {
                                    str5 = str4 + str5;
                                }
                                strArr2 = strArrSplit2;
                                map2 = map;
                                map2.put("type", "4");
                                strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                if (TextUtils.isEmpty(strB)) {
                                    map = map2;
                                    str5 = str5 + strB;
                                } else {
                                    map = map2;
                                }
                                cursorQuery = contentResolver10.query(Uri.parse(str5), null, null, null, null);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                num7 = num14;
                                bVar.b.put(num7, 1);
                                if (!zEquals) {
                                    cn.jiguang.h.b.b(context, "JWakedprovider");
                                }
                                f.c("JWake", "use provider wake up, state: true, is d config: " + z5);
                                break;
                            }
                            strArr2 = strArrSplit2;
                            num7 = num14;
                            str4 = str9;
                            i10++;
                            num14 = num7;
                            str9 = str4;
                            strArrSplit2 = strArr2;
                            f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                            bVar.b.put(num7, 101);
                            i10++;
                            num14 = num7;
                            str9 = str4;
                            strArrSplit2 = strArr2;
                        }
                        f.c("JWake", "wakeResult:" + bVar.toString());
                        ArrayList arrayList11 = arrayList;
                        arrayList11.add(bVar);
                        num9 = num7;
                        str6 = str4;
                        num13 = num6;
                        jSONObject = jSONObject2;
                        map3 = map;
                        num11 = num2;
                        num12 = num3;
                        num10 = num5;
                        str7 = str3;
                        i14 = 1;
                        str8 = null;
                        arrayList = arrayList11;
                        num8 = num4;
                    }
                    str7 = str2;
                    num9 = num14;
                    str6 = str9;
                    jSONObject = jSONObject2;
                    map3 = map;
                    num13 = num;
                    num11 = num2;
                    num12 = num3;
                    str8 = null;
                }
            }
            f.i("JWake", str);
            num9 = num14;
            str6 = str9;
        }
        return arrayList;
    }

    private static boolean b(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (!str.startsWith("content://")) {
                str = "content://".concat(str);
            }
            Uri uri = Uri.parse(str);
            f.c("JWake", " provider: " + str + ", uri: " + uri);
            if (context.getApplicationContext().getContentResolver().insert(uri, new ContentValues()) != null) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Object c(Context context) {
        boolean zC = cn.jiguang.h.b.c(context);
        f.c("JWake", "isActionUserEnable :" + zC);
        return Boolean.valueOf(zC);
    }

    private List<cn.jiguang.n.c> d() {
        HashMap<String, cn.jiguang.n.c> mapA = cn.jiguang.p.c.a(this.a);
        return a(mapA, cn.jiguang.p.c.a(this.a, mapA), false);
    }

    private static cn.jiguang.n.a e(Context context) {
        try {
            JSONObject jSONObjectA = cn.jiguang.p.b.a(context);
            if (jSONObjectA == null) {
                return null;
            }
            cn.jiguang.p.b.a(context, x.b(jSONObjectA.toString()));
            return cn.jiguang.p.b.a(context, jSONObjectA);
        } catch (Throwable th) {
            f.i("JWake", "[requestConfigNow] failed:" + th.getMessage());
            return null;
        }
    }

    public static /* synthetic */ cn.jiguang.n.a d(Context context) {
        return e(context);
    }

    private boolean c() {
        boolean zC = cn.jiguang.h.b.c(this.a);
        f.c("JWake", "isActionUserEnable :" + zC);
        return zC;
    }

    public static void b(Context context) {
        a(context);
    }

    public static Integer b() {
        return 1;
    }

    public static Object a(Context context, Object obj) {
        if (!(obj instanceof List)) {
            return obj;
        }
        return cn.jiguang.p.c.a(cn.jiguang.p.b.b(context), (List<String>) obj);
    }

    public static List<cn.jiguang.n.c> a(Context context, cn.jiguang.n.a aVar, List<cn.jiguang.n.c> list) {
        if (cn.jiguang.v.c.c()) {
            f.c("JWake", "is only JOperate sdk cmd");
            return new ArrayList();
        }
        if (list == null) {
            return new ArrayList();
        }
        a aVar2 = new a(context, "start");
        aVar2.b = aVar;
        HashMap<String, cn.jiguang.n.c> map = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            cn.jiguang.n.c cVar = list.get(i);
            if (cVar != null) {
                map.put(cVar.a, cVar);
            }
        }
        List<cn.jiguang.n.c> listA = aVar2.a(map, (HashMap<String, cn.jiguang.n.c>) null, true);
        f.c("JWake", "cmdPrepareWakeTargets:" + listA);
        if (listA == null) {
            listA = new ArrayList<>();
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            cn.jiguang.n.c cVar2 = list.get(i2);
            if (cVar2 != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= listA.size()) {
                        cVar2.g = 4;
                        listA.add(cVar2);
                        break;
                    }
                    cn.jiguang.n.c cVar3 = listA.get(i3);
                    cVar3.g = 4 | cVar3.g;
                    if (cVar2.a == cVar3.a) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return listA;
    }

    private static Intent a(String str, int i) throws URISyntaxException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intent uri = Intent.parseUri(str, i);
        Intent intent = new Intent(uri);
        uri.addCategory("android.intent.category.BROWSABLE");
        uri.setComponent(null);
        uri.setSelector(null);
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x024d A[Catch: URISyntaxException -> 0x0228, TRY_LEAVE, TryCatch #1 {URISyntaxException -> 0x0228, blocks: (B:104:0x0244, B:105:0x0249, B:107:0x024d, B:91:0x021e, B:98:0x0232), top: B:147:0x0244 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x028b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0293 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0295  */
    /* JADX WARN: Code duplicated, block: B:117:0x029b  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02db  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:141:0x02eb  */
    /* JADX WARN: Instruction removed from duplicated block: B:107:0x024d, please report this as an issue */
    private List<cn.jiguang.n.c> a(HashMap<String, cn.jiguang.n.c> map, HashMap<String, cn.jiguang.n.c> map2, boolean z) {
        StringBuilder sb;
        String str;
        cn.jiguang.n.c cVarA;
        boolean z2;
        ArrayList arrayList;
        String str2;
        String str3;
        String str4;
        boolean zA;
        Intent intent;
        boolean z3;
        ArrayList arrayList2 = new ArrayList();
        HashMap map3 = (HashMap) this.b.k;
        long jD = cn.jiguang.h.b.d(this.a, "JWake_account");
        long jD2 = cn.jiguang.h.b.d(this.a, "JWake_activity");
        long jD3 = cn.jiguang.h.b.d(this.a, "JWake_dactivity");
        long jD4 = cn.jiguang.h.b.d(this.a, "JWakedservice");
        long jD5 = cn.jiguang.h.b.d(this.a, "JWakedprovider");
        ArrayList arrayList3 = arrayList2;
        long jD6 = cn.jiguang.h.b.d(this.a, "JWakeinstrument");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - jD;
        cn.jiguang.n.a aVar = this.b;
        boolean z4 = j >= aVar.q;
        boolean z5 = true;
        boolean z6 = jCurrentTimeMillis - jD2 >= aVar.s;
        boolean z7 = jCurrentTimeMillis - jD4 >= aVar.t;
        boolean z8 = jCurrentTimeMillis - jD5 >= aVar.u;
        boolean z9 = jCurrentTimeMillis - jD6 >= aVar.v;
        boolean z10 = jCurrentTimeMillis - jD3 >= aVar.r || this.c.equals("start");
        f.c("JWake", "currentTimeMillis:" + jCurrentTimeMillis + ",lastAccountTime:" + jD + ",lastActivityTime:" + jD2 + ",lastDActivityTime:" + jD3 + ",lastDServiceTime:" + jD4 + ",lastDProviderTime: " + jD5 + ", lastInstrumentTime: " + jD6);
        if (map3 != null) {
            Iterator it = map3.entrySet().iterator();
            while (it.hasNext() && arrayList3.size() < this.b.f) {
                Map$Entry map$Entry = (Map$Entry) it.next();
                String str5 = (String) map$Entry.getKey();
                if (!a(str5)) {
                    if (e.a(this.a, str5)) {
                        sb = new StringBuilder("[");
                        sb.append(str5);
                        str = "] is alive now.";
                    } else {
                        cn.jiguang.n.d dVar = (cn.jiguang.n.d) map$Entry.getValue();
                        if (dVar.a == 0) {
                            sb = new StringBuilder();
                            sb.append(str5);
                            str = " not need any method to wake, type is 0";
                        } else if (b(this.a, dVar.g)) {
                            sb = new StringBuilder();
                            sb.append(str5);
                            str = " is alive";
                        } else {
                            Intent intent2 = null;
                            if (map == null || !map.containsKey(str5)) {
                                cVarA = dVar.d ? cn.jiguang.p.c.a(this.a, str5) : null;
                            } else {
                                cVarA = map.get(str5);
                            }
                            if (cVarA == null && map2 != null) {
                                if (map2.containsKey(str5)) {
                                    cVarA = map2.get(str5);
                                }
                            }
                            if (cVarA == null) {
                                f.i("JWake", str5 + " not found targetInfo");
                            } else {
                                cVarA.l = dVar.h;
                                int i = dVar.a;
                                cVarA.g = i;
                                if (!z) {
                                    cVarA.k = dVar.i;
                                }
                                if ((i & 2) == 0 || !z4) {
                                    z2 = false;
                                } else {
                                    cVarA.h = dVar.e;
                                    z2 = z5;
                                }
                                if (!z4) {
                                    f.c("JWake", "not account time");
                                }
                                try {
                                    if ((cVarA.g & 1) != 0) {
                                        if (TextUtils.isEmpty(dVar.f)) {
                                            if (z10) {
                                                intent2 = new Intent();
                                                intent2.setClassName(str5, "cn.jpush.android.service.DActivity");
                                                intent = new Intent();
                                                intent.setClassName(str5, "cn.jpush.android.service.BActivity");
                                                zA = a(intent2, str5, false) | a(intent, str5, false);
                                                z5 = z5;
                                            } else {
                                                f.c("JWake", "not DActivity time");
                                                z3 = false;
                                                intent = null;
                                                zA = z3;
                                            }
                                            if (zA || (intent2 == null && intent == null)) {
                                                f.i("JWake", "do not use Activity wake , activityEnable = " + zA + ",  intent=" + intent2);
                                            } else {
                                                if (intent2 != null) {
                                                    try {
                                                        cVarA.e = intent2;
                                                        cVarA.f = intent;
                                                    } catch (URISyntaxException e2) {
                                                        e = e2;
                                                        f.l("JWake", "parse package:" + str5 + " activity intent error:" + e);
                                                    }
                                                } else {
                                                    cVarA.e = intent;
                                                }
                                                z2 = z5;
                                            }
                                        } else if (z6) {
                                            try {
                                                try {
                                                    Intent intentA = a(dVar.f, 0);
                                                    z5 = z5;
                                                    zA = a(intentA, str5, z5);
                                                    intent = null;
                                                    intent2 = intentA;
                                                    if (zA) {
                                                        f.i("JWake", "do not use Activity wake , activityEnable = " + zA + ",  intent=" + intent2);
                                                    } else {
                                                        f.i("JWake", "do not use Activity wake , activityEnable = " + zA + ",  intent=" + intent2);
                                                    }
                                                } catch (URISyntaxException e3) {
                                                    e = e3;
                                                    f.l("JWake", "parse package:" + str5 + " activity intent error:" + e);
                                                    if ((cVarA.g & 4) != 0) {
                                                        if (TextUtils.isEmpty(dVar.j)) {
                                                            str3 = "Service name is empty";
                                                        } else {
                                                            if (z7) {
                                                                cVarA.b = dVar.j;
                                                                z2 = true;
                                                            } else {
                                                                str3 = "not Service time";
                                                            }
                                                            if (!TextUtils.isEmpty(dVar.k)) {
                                                                str4 = "Provider authority is empty";
                                                            } else if (z8) {
                                                                cVarA.d = dVar.k;
                                                                z2 = true;
                                                            } else {
                                                                str4 = "not Provider time";
                                                            }
                                                            f.c("JWake", str4);
                                                        }
                                                        f.c("JWake", str3);
                                                        if (!TextUtils.isEmpty(dVar.k)) {
                                                            str4 = "Provider authority is empty";
                                                        } else if (z8) {
                                                            cVarA.d = dVar.k;
                                                            z2 = true;
                                                        } else {
                                                            str4 = "not Provider time";
                                                        }
                                                        f.c("JWake", str4);
                                                    }
                                                    if ((cVarA.g & 8) != 0) {
                                                        if (TextUtils.isEmpty(dVar.l)) {
                                                            str2 = "Instrumentation name is empty";
                                                        } else if (!z9) {
                                                            str2 = "not instrumentation time";
                                                        } else if (e.b(this.a, str5)) {
                                                            cVarA.i = dVar.l;
                                                            z2 = true;
                                                        } else {
                                                            str2 = "not instrumentation for forbidding";
                                                        }
                                                        f.c("JWake", str2);
                                                    }
                                                    arrayList = arrayList3;
                                                    if (z2) {
                                                        arrayList.add(cVarA);
                                                    }
                                                    arrayList3 = arrayList;
                                                    z5 = true;
                                                }
                                            } catch (URISyntaxException e4) {
                                                e = e4;
                                                f.l("JWake", "parse package:" + str5 + " activity intent error:" + e);
                                                if ((cVarA.g & 4) != 0) {
                                                    if (TextUtils.isEmpty(dVar.j)) {
                                                        if (z7) {
                                                            cVarA.b = dVar.j;
                                                            z2 = true;
                                                        } else {
                                                            str3 = "not Service time";
                                                        }
                                                        if (!TextUtils.isEmpty(dVar.k)) {
                                                            str4 = "Provider authority is empty";
                                                        } else if (z8) {
                                                            cVarA.d = dVar.k;
                                                            z2 = true;
                                                        } else {
                                                            str4 = "not Provider time";
                                                        }
                                                        f.c("JWake", str4);
                                                    } else {
                                                        str3 = "Service name is empty";
                                                    }
                                                    f.c("JWake", str3);
                                                    if (!TextUtils.isEmpty(dVar.k)) {
                                                        str4 = "Provider authority is empty";
                                                    } else if (z8) {
                                                        cVarA.d = dVar.k;
                                                        z2 = true;
                                                    } else {
                                                        str4 = "not Provider time";
                                                    }
                                                    f.c("JWake", str4);
                                                }
                                                if ((cVarA.g & 8) != 0) {
                                                    if (TextUtils.isEmpty(dVar.l)) {
                                                        str2 = "Instrumentation name is empty";
                                                    } else if (!z9) {
                                                        str2 = "not instrumentation time";
                                                    } else if (e.b(this.a, str5)) {
                                                        cVarA.i = dVar.l;
                                                        z2 = true;
                                                    } else {
                                                        str2 = "not instrumentation for forbidding";
                                                    }
                                                    f.c("JWake", str2);
                                                }
                                                arrayList = arrayList3;
                                                if (z2) {
                                                    arrayList.add(cVarA);
                                                }
                                                arrayList3 = arrayList;
                                                z5 = true;
                                            }
                                        } else {
                                            z3 = false;
                                            f.c("JWake", "not custom Activity time");
                                            intent = null;
                                            zA = z3;
                                            if (zA) {
                                                f.i("JWake", "do not use Activity wake , activityEnable = " + zA + ",  intent=" + intent2);
                                            } else {
                                                f.i("JWake", "do not use Activity wake , activityEnable = " + zA + ",  intent=" + intent2);
                                            }
                                        }
                                    }
                                } catch (URISyntaxException e5) {
                                    e = e5;
                                }
                                if ((cVarA.g & 4) != 0) {
                                    if (TextUtils.isEmpty(dVar.j)) {
                                        if (z7) {
                                            cVarA.b = dVar.j;
                                            z2 = true;
                                        } else {
                                            str3 = "not Service time";
                                        }
                                        if (!TextUtils.isEmpty(dVar.k)) {
                                            str4 = "Provider authority is empty";
                                        } else if (z8) {
                                            cVarA.d = dVar.k;
                                            z2 = true;
                                        } else {
                                            str4 = "not Provider time";
                                        }
                                        f.c("JWake", str4);
                                    } else {
                                        str3 = "Service name is empty";
                                    }
                                    f.c("JWake", str3);
                                    if (!TextUtils.isEmpty(dVar.k)) {
                                        str4 = "Provider authority is empty";
                                    } else if (z8) {
                                        cVarA.d = dVar.k;
                                        z2 = true;
                                    } else {
                                        str4 = "not Provider time";
                                    }
                                    f.c("JWake", str4);
                                }
                                if ((cVarA.g & 8) != 0) {
                                    if (TextUtils.isEmpty(dVar.l)) {
                                        str2 = "Instrumentation name is empty";
                                    } else if (!z9) {
                                        str2 = "not instrumentation time";
                                    } else if (e.b(this.a, str5)) {
                                        cVarA.i = dVar.l;
                                        z2 = true;
                                    } else {
                                        str2 = "not instrumentation for forbidding";
                                    }
                                    f.c("JWake", str2);
                                }
                                arrayList = arrayList3;
                                if (z2) {
                                    arrayList.add(cVarA);
                                }
                                arrayList3 = arrayList;
                                z5 = true;
                            }
                        }
                    }
                    sb.append(str);
                    f.c("JWake", sb.toString());
                }
            }
        }
        return arrayList3;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        String str;
        List<cn.jiguang.n.c> listD;
        cn.jiguang.p.f fVarA;
        Context context;
        try {
            f.c("JWake", "wake with:" + this.c);
            if (!cn.jiguang.d.b.a(this.a)) {
                f.i("JWake", "can't w because not r yet");
                return;
            }
            this.b = cn.jiguang.p.b.b(this.a);
            a(true);
            f.c("JWake", "use config:" + this.b);
            a(this.a, this.b);
            if (c()) {
                cn.jiguang.n.a aVar = this.b;
                if (!aVar.a || !aVar.c) {
                    str = "wake is disabled by server";
                } else if (aVar.y == 15) {
                    str = "all wakeup type is unsupported of app, not wakeup any package";
                } else {
                    if (aVar.i && this.c.equals("start")) {
                        if (a(this.b.z)) {
                            listD = d();
                            fVarA = cn.jiguang.p.f.a();
                            context = this.a;
                            fVarA.a(context, this.b, listD);
                            return;
                        }
                        f.c("JWake", "wake is disabled by unsafe package");
                        return;
                    }
                    if (this.b.h) {
                        long jD = cn.jiguang.h.b.d(this.a, "JWake");
                        long j = this.b.g;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        f.c("JWake", "[wakeUp]currentTimeMillis:" + jCurrentTimeMillis + ",lastBusinessTime:" + jD + ",wakeInterval:" + j);
                        if (jCurrentTimeMillis - jD >= j) {
                            if (!a(this.b.z)) {
                                f.c("JWake", "wake is disabled by unsafe package");
                                return;
                            }
                            listD = d();
                            fVarA = cn.jiguang.p.f.a();
                            context = this.a;
                            fVarA.a(context, this.b, listD);
                            return;
                        }
                        str = "need not wake up";
                    } else {
                        str = "time disabled";
                    }
                }
            } else {
                str = "wake is disabled by user";
            }
            f.c("JWake", str);
        } catch (Throwable th) {
            f.i("JWake", "wake failed:" + th.getMessage());
        }
    }

    public static void a(Context context) {
        try {
            if (cn.jiguang.v.c.c()) {
                f.c("JWake", "is only JOperate sdk reConfig");
            } else {
                cn.jiguang.z.b.a(new a$a(context));
            }
        } catch (Throwable th) {
            f.i("JWake", "[requestConfig failed] " + th.getMessage());
        }
    }

    private static void a(Context context, cn.jiguang.n.a aVar) {
        boolean z = false;
        boolean z2 = aVar.b && aVar.d;
        boolean zC = cn.jiguang.h.b.c(context);
        if (z2 && zC) {
            z = true;
        }
        cn.jiguang.p.a.a(context, z);
        c.a(context, aVar.l);
    }

    public static void a(Context context, String str) {
        try {
            if (!cn.jiguang.v.c.c()) {
                cn.jiguang.z.b.a(new a(context, str));
                return;
            }
            f.c("JWake", "[doAction ] " + str + " : is only JOperate sdk");
        } catch (Throwable th) {
            f.i("JWake", "[doAction failed] " + str + " :" + th.getMessage());
        }
    }

    public static /* synthetic */ void a(a aVar, boolean z) {
        aVar.a(z);
    }

    private void a(boolean z) {
        long j = this.b.l;
        e = cn.jiguang.h.b.d(this.a, "JWakeConfigHelper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        f.c("JWake", "[refeshWakeConfig] currentTimeMillis:" + jCurrentTimeMillis + ",lastBusinessTime:" + e + ",wakeConfigInterval:" + j);
        long j2 = e;
        if (jCurrentTimeMillis - j2 < j) {
            f.c("JWake", "need not get wake config");
        } else {
            if (l$b.a(this.a, z, jCurrentTimeMillis, j2, j, "wake", new a$1(this))) {
                return;
            }
            cn.jiguang.n.a aVarE = e(this.a);
            if (aVarE != null) {
                this.b = aVarE;
            }
            c.a(this.a);
        }
    }

    private static boolean a(Context context, Bundle bundle, Intent intent) {
        try {
            if (intent == null) {
                f.i("JWake", "Fail to start activity ,activityIntent is null !!");
                return false;
            }
            intent.addFlags(276824064);
            intent.putExtras(bundle);
            context.startActivity(intent);
            if (intent.getComponent() == null) {
                return true;
            }
            String className = intent.getComponent().getClassName();
            cn.jiguang.h.b.b(context, ("cn.jpush.android.service.DActivity".equals(className) || "cn.jpush.android.service.BActivity".equals(className)) ? "JWake_dactivity" : "JWake_activity");
            return true;
        } catch (Throwable th) {
            f.c("JWake", "Fail to start activity caused by:" + th);
            return false;
        }
    }

    private boolean a(Intent intent, String str, boolean z) {
        return cn.jiguang.p.a.a(this.a, str, intent, z);
    }

    private boolean a(String str) {
        StringBuilder sb;
        String str2;
        List<String> list = this.b.p;
        if (list != null && list.contains(str)) {
            sb = new StringBuilder();
            sb.append(str);
            str2 = " is in black list";
        } else {
            if (TextUtils.isEmpty(this.b.n)) {
                return false;
            }
            boolean zEquals = this.b.n.equals("exclude");
            cn.jiguang.n.a aVar = this.b;
            if (zEquals) {
                if (!aVar.o.contains(str)) {
                    return false;
                }
                sb = new StringBuilder();
                sb.append(str);
                str2 = " is in excloude list";
            } else {
                if (!aVar.n.equals("include") || this.b.o.contains(str)) {
                    return false;
                }
                sb = new StringBuilder();
                sb.append(str);
                str2 = " is not in include list";
            }
        }
        sb.append(str2);
        f.c("JWake", sb.toString());
        return true;
    }

    private boolean a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (String str : list) {
                        if (this.d.containsKey(str)) {
                            Boolean bool = this.d.get(str);
                            if (bool == null || !bool.booleanValue()) {
                                return true;
                            }
                            f.c("JWake", "checkSafeStatus blackPkgName = " + str);
                            return false;
                        }
                        boolean zE = cn.jiguang.av.a.e(this.a, str);
                        this.d.put(str, Boolean.valueOf(zE));
                        if (zE) {
                            f.c("JWake", "checkSafeStatus blackPkgName = " + str);
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                f.i("JWake", "checkSafeStatus error:" + th);
            }
        }
        return true;
    }
}
