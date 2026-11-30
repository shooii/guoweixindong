package cn.jiguang.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import cn.jiguang.dy.b$a;
import cn.jiguang.dy.b$c;
import cn.jiguang.internal.JConstants;
import cn.jiguang.u.d;
import cn.jiguang.u.f;
import cn.jiguang.u.h;
import cn.jiguang.u.i;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static final String a;
    private static final String b;
    private static final String c;
    private static final String d;
    private static LinkedList<String> e;
    private static LinkedList<String> f;
    private boolean g;
    private String h;
    private String i;

    static {
        String strB = cn.jiguang.s.a.b(new byte[]{88, 84, 109, 120, 101, Command.COMMAND_AUTO_ANSWER, Command.INFO_BASS_ENGINE_VALUE, 15, 122, 109, Command.COMMAND_WORK_MODE, 116, 7, Command.INFO_ALL_EQ_SETTINGS, 125, 61, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 114, 94, 15, 110, 97, 57, 114, 90, 67, Command.COMMAND_BLUETOOTH_NAME, 123, 119});
        a = strB;
        String strB2 = cn.jiguang.s.a.b(new byte[]{121, 68, 84, 105, 123, Command.COMMAND_ANC_MODE, 62, Command.INFO_BASS_ENGINE_VALUE, 67, 124, Command.COMMAND_OPUS_STATE, 115, Command.COMMAND_IN_EAR_DETECT, 5, 68, Command.COMMAND_ANC_MODE, Command.COMMAND_WORK_MODE, 127, 97, 70, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120, 62, 71, 73, Command.COMMAND_BASS_ENGINE, 107, 124, 114, 4, 83, 120});
        b = strB2;
        String strB3 = cn.jiguang.s.a.b(new byte[]{88, 84, 109, 120, 101, Command.COMMAND_AUTO_ANSWER, Command.INFO_BASS_ENGINE_VALUE, 15, 122, 109, Command.COMMAND_WORK_MODE, 116, 7, Command.INFO_ALL_EQ_SETTINGS, 125, 61, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 114, 94, 15, 110, 97, 57, 117, 8, 78, Command.COMMAND_FIND_DEVICE, 96, 124});
        c = strB3;
        String strB4 = cn.jiguang.s.a.b(new byte[]{121, 68, 84, 105, 123, Command.COMMAND_ANC_MODE, 62, Command.INFO_BASS_ENGINE_VALUE, 67, 124, Command.COMMAND_OPUS_STATE, 115, Command.COMMAND_IN_EAR_DETECT, 5, 68, Command.COMMAND_ANC_MODE, Command.COMMAND_WORK_MODE, 127, 97, 70, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120, 62, 71, 73, Command.COMMAND_BASS_ENGINE, 108, Command.COMMAND_LED_MODE, 127, 3, 72, 115});
        d = strB4;
        e = new LinkedList<>();
        f = new LinkedList<>();
        e.clear();
        f.clear();
        e.add(strB);
        e.add(strB2);
        f.add(strB3);
        f.add(strB4);
    }

    private c() {
        this.g = true;
        this.h = new String(new byte[]{73, Command.COMMAND_LE_AUDIO_BIS_STATUS, 77, 85, 90, 88, 67, 80, 90, 87, 82, 70, 90, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 74, 83});
        this.i = new String(new byte[]{67, 66, 68, 72, 74, 88, 77, 68, 68, 86, 88, 72, Command.COMMAND_LE_AUDIO_BIS_SELECT, 84, 72, 87});
    }

    /* JADX WARN: Code duplicated, block: B:47:0x018c  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x018c, please report this as an issue */
    private File a(Context context, int i, int i2, String str) {
        JSONObject jSONObjectOptJSONObject;
        int i3;
        cn.jiguang.dy.c cVarA;
        cn.jiguang.r.a aVar;
        int i4;
        String str2;
        String str3;
        File fileA = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i5 = jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE);
            if (i5 != 0) {
                cn.jiguang.t.b.f("UPM", "dealUif ERR:" + i5);
                cn.jiguang.t.b.f("UPM", "dealUif ERR:" + jSONObject.getString("message"));
                cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.r.a.g, 2, jSONObject.getString("message"));
                return null;
            }
            jSONObjectOptJSONObject = jSONObject.getJSONArray(JThirdPlatFormInterface.KEY_DATA).optJSONObject(0);
            if (jSONObjectOptJSONObject == null) {
                try {
                    cn.jiguang.dy.c.a().a(context, i, i2, cn.jiguang.r.a.g, 2, "reponseData is empty");
                } catch (Throwable th) {
                    th = th;
                    cn.jiguang.t.b.f("UPM", "dealUif e:" + th);
                    i3 = i;
                    cn.jiguang.dy.c.a().a(context, i3, i2, cn.jiguang.r.a.g, 2, th.getMessage());
                }
            }
            i3 = i;
            if (jSONObjectOptJSONObject == null) {
                cn.jiguang.t.b.f("UPM", "dealUif ERR");
                return null;
            }
            cn.jiguang.r.c cVarA2 = cn.jiguang.r.c.a(jSONObjectOptJSONObject);
            if (cVarA2 != null) {
                int i6 = cVarA2.q;
                cn.jiguang.dy.c.a().a(context, cVarA2.y);
                cn.jiguang.dy.c.a().b(context, cVarA2.z);
                if (i6 == 2) {
                    str3 = "l is newest.";
                } else {
                    if (i6 == 1) {
                        str3 = "p not exist.";
                    } else if (i6 == 3) {
                        c(context, i);
                        a.a(context, i3, "", false);
                    } else if (i6 != 0) {
                        cn.jiguang.t.b.e("UPM", "p status is :" + i6);
                    } else if (a(cVarA2, context)) {
                        cn.jiguang.dy.c cVarA3 = cn.jiguang.dy.c.a();
                        cn.jiguang.r.a aVar2 = cn.jiguang.r.a.f;
                        cVarA3.a(context, i3, i2, aVar2, 0, null);
                        cn.jiguang.dy.c cVarA4 = cn.jiguang.dy.c.a();
                        cn.jiguang.r.a aVar3 = cn.jiguang.r.a.h;
                        cVarA4.a(context, i, i2, aVar3, 0, null);
                        if (TextUtils.isEmpty(cVarA2.r)) {
                            cn.jiguang.t.b.b("UPM", "p:" + i + " du is empty");
                            cn.jiguang.dy.c.a().a(context, i, i2, aVar2, 2, "p:" + i + " du is empty");
                            cn.jiguang.dy.c.a().a(context, i, i2, aVar3, 2, "p:" + i + " du is empty");
                            return null;
                        }
                        fileA = a(context, cVarA2);
                        if (fileA == null || !fileA.exists()) {
                            cn.jiguang.dy.c.a().a(context, i, i2, aVar2, 2, "update plugin failed");
                        }
                    }
                    if (i6 <= 3 || i6 < 0) {
                        cVarA = cn.jiguang.dy.c.a();
                        aVar = cn.jiguang.r.a.g;
                        str2 = "unknown status " + i6;
                        i4 = 2;
                    } else {
                        cVarA = cn.jiguang.dy.c.a();
                        aVar = cn.jiguang.r.a.g;
                        i4 = 1;
                        str2 = null;
                    }
                }
                cn.jiguang.t.b.b("UPM", str3);
                fileA = a.a(context, cVarA2, true);
                if (i6 <= 3) {
                    cVarA = cn.jiguang.dy.c.a();
                    aVar = cn.jiguang.r.a.g;
                    str2 = "unknown status " + i6;
                    i4 = 2;
                } else {
                    cVarA = cn.jiguang.dy.c.a();
                    aVar = cn.jiguang.r.a.g;
                    str2 = "unknown status " + i6;
                    i4 = 2;
                }
            } else {
                cn.jiguang.t.b.b("UPM", "dUif error:" + str);
                cVarA = cn.jiguang.dy.c.a();
                aVar = cn.jiguang.r.a.g;
                i4 = 2;
                str2 = "parsePluginInfo failed";
            }
            cVarA.a(context, i, i2, aVar, i4, str2);
            return fileA;
        } catch (Throwable th2) {
            th = th2;
            jSONObjectOptJSONObject = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [cn.jiguang.dy.c] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v4, types: [cn.jiguang.dy.c] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r14v5, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v7, types: [cn.jiguang.dy.c] */
    /* JADX WARN: Type inference failed for: r27v0, types: [cn.jiguang.q.c] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v28, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v38, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.StringBuilder] */
    private File b(Context context, int i, String str) {
        String str2;
        ?? r2;
        ?? sb;
        ?? r3;
        ?? sb2;
        ?? r4 = i;
        ?? r5 = "request p :";
        try {
            cn.jiguang.t.b.b("UPM", "u p:" + r4 + ",url:" + str);
            ?? A = a(context, i);
            try {
                ?? jSONObject = new JSONObject();
                jSONObject.put(cn.jiguang.dy.a.h, r4);
                jSONObject.put(cn.jiguang.dy.a.i, A);
                String strA = a.a((int) r4, 4);
                try {
                    if (TextUtils.isEmpty(strA)) {
                        cn.jiguang.t.b.b("UPM", "get l_version is null");
                        sb2 = new StringBuilder("pI:");
                        r3 = r4;
                    } else {
                        try {
                            r4 = cn.jiguang.dy.a.j;
                            jSONObject.put(r4, Integer.parseInt(strA));
                            try {
                                ?? A2 = cn.jiguang.dy.c.a();
                                cn.jiguang.r.a aVar = cn.jiguang.r.a.g;
                                str2 = "sU error:";
                                try {
                                    A2.a(context, i, A, aVar, 0, null);
                                    r4 = i;
                                    ?? jSONArray = new JSONArray();
                                    jSONArray.put(jSONObject);
                                    long jA = f.a(context);
                                    if (jA <= 0) {
                                        cn.jiguang.t.b.b("UPM", "missing uid <=0");
                                        sb2 = new StringBuilder("pI:");
                                        r3 = r4;
                                    } else {
                                        String strA2 = h.a(context);
                                        String strB = h.b(context);
                                        PackageInfo packageInfoA = f.a(context, 0);
                                        String str3 = packageInfoA != null ? packageInfoA.versionName : "";
                                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                                        String string = applicationInfo != null ? context.getPackageManager().getApplicationLabel(applicationInfo).toString() : "";
                                        JSONObject jSONObjectA = cn.jiguang.u.a.a(context);
                                        JSONObject jSONObject2 = jSONObjectA != null ? jSONObjectA : null;
                                        ?? jSONObject3 = new JSONObject();
                                        try {
                                            jSONObject3.put(cn.jiguang.dy.a.k, jSONArray);
                                            try {
                                                jSONObject3.put(cn.jiguang.dy.a.a, System.currentTimeMillis());
                                                jSONObject3.put(cn.jiguang.dy.a.b, strA2 == 0 ? "" : strA2);
                                                jSONObject3.put(cn.jiguang.dy.a.c, jA);
                                                jSONObject3.put(cn.jiguang.dy.a.d, strB == null ? "" : strB);
                                                jSONObject3.put(cn.jiguang.dy.a.e, str3 == null ? "" : str3);
                                                jSONObject3.put(cn.jiguang.dy.a.f, string);
                                                jSONObject3.put(cn.jiguang.dy.a.g, context.getPackageName());
                                                jSONObject3.put(cn.jiguang.dy.a.l, jSONObject2 == null ? "" : jSONObject2);
                                                cn.jiguang.t.b.b("UPM", "u:" + str);
                                                String string2 = jSONObject3.toString();
                                                cn.jiguang.t.b.b("UPM", "request p :" + string2);
                                                if (this.g) {
                                                    string2 = i.a(jSONObject3.toString().getBytes(), this.h, this.i);
                                                    cn.jiguang.t.b.b("UPM", "request p after :" + string2);
                                                    if (TextUtils.isEmpty(string2)) {
                                                        r3 = i;
                                                        sb2 = new StringBuilder("pI:");
                                                    }
                                                }
                                                r4 = i;
                                                String strA3 = a(context, str, string2);
                                                cn.jiguang.t.b.b("UPM", "request http response:" + strA3);
                                                if (this.g && !TextUtils.isEmpty(strA3)) {
                                                    String str4 = new String(i.a(strA3, this.h, this.i));
                                                    cn.jiguang.t.b.b("UPM", "request http response after:".concat(str4));
                                                    strA3 = str4;
                                                }
                                                A = TextUtils.isEmpty(strA3);
                                                try {
                                                    if (A == 0) {
                                                        File fileA = a(context, r4, A, strA3);
                                                        cn.jiguang.t.b.b("UPM", "pI:" + r4 + " u finish");
                                                        return fileA;
                                                    }
                                                    cn.jiguang.dy.c.a().a(context, r4, A, aVar, 2, "config response is empty");
                                                    sb = new StringBuilder("pI:");
                                                    r2 = r4;
                                                    sb.append(r2);
                                                    sb.append(" u finish");
                                                    String string3 = sb.toString();
                                                    return null;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    r5 = A;
                                                    try {
                                                        cn.jiguang.t.b.f("UPM", str2 + th.getMessage());
                                                        cn.jiguang.dy.c.a().a(context, r4 == true ? 1 : 0, r5, cn.jiguang.r.a.g, 2, th.getMessage());
                                                        sb = new StringBuilder("pI:");
                                                        r2 = r4;
                                                    } finally {
                                                        cn.jiguang.t.b.b("UPM", "pI:" + (r4 == true ? 1 : 0) + " u finish");
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r4 = i;
                                                r5 = A;
                                                cn.jiguang.t.b.f("UPM", str2 + th.getMessage());
                                                cn.jiguang.dy.c.a().a(context, r4 == true ? 1 : 0, r5, cn.jiguang.r.a.g, 2, th.getMessage());
                                                sb = new StringBuilder("pI:");
                                                r2 = r4;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r4 = r4;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    r4 = i;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r4 = i;
                                r5 = A;
                                str2 = "sU error:";
                                cn.jiguang.t.b.f("UPM", str2 + th.getMessage());
                                cn.jiguang.dy.c.a().a(context, r4 == true ? 1 : 0, r5, cn.jiguang.r.a.g, 2, th.getMessage());
                                sb = new StringBuilder("pI:");
                                r2 = r4;
                                sb.append(r2);
                                sb.append(" u finish");
                                String string4 = sb.toString();
                                return null;
                            }
                        } catch (Throwable th6) {
                            r3 = i;
                            cn.jiguang.t.b.e("UPM", "put l_version error, " + th6.getMessage());
                            sb2 = new StringBuilder("pI:");
                        }
                    }
                    sb2.append(r3);
                    sb2.append(" u finish");
                    cn.jiguang.t.b.b("UPM", sb2.toString());
                    return null;
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            str2 = "sU error:";
            r5 = -1;
        }
    }

    private void c(Context context, int i) {
        a(a.a(context, i));
    }

    public /* synthetic */ c(c$1 c_1) {
        this();
    }

    public static c a() {
        return c$a.a();
    }

    public int a(Context context, int i) {
        cn.jiguang.r.c cVarB = a.b(context, i);
        if (a.a(context, i) != null) {
            return cVarB.o;
        }
        try {
            return Integer.parseInt(a.a(i, 4));
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00ff A[RETURN] */
    private File a(Context context, cn.jiguang.r.c cVar) {
        Context context2;
        cn.jiguang.dy.c cVarA;
        int i;
        cn.jiguang.r.a aVar;
        int i2;
        String str;
        int iA = a(context, cVar.m);
        File fileA = b.a(context, cVar.s, cVar.m, cVar.o);
        File fileB = d.b(context, cVar.r, 10000, fileA.getAbsolutePath());
        String str2 = cVar.r;
        if (fileB != null) {
            cn.jiguang.t.b.b("UPM", "d p :" + str2 + " p:" + fileA);
            context2 = context;
            cn.jiguang.dy.c.a().a(context2, cVar.m, iA, cn.jiguang.r.a.h, 1, null);
            cn.jiguang.dy.c cVarA2 = cn.jiguang.dy.c.a();
            int i3 = cVar.m;
            aVar = cn.jiguang.r.a.i;
            cVarA2.a(context2, i3, iA, aVar, 0, null);
            String strA = cn.jiguang.u.c.a(fileA.getAbsolutePath());
            if (TextUtils.isEmpty(strA) || !strA.equalsIgnoreCase(cVar.s)) {
                cn.jiguang.t.b.b("UPM", "d p m not m, will d: file m:" + strA + ",config m:" + cVar.s);
                cn.jiguang.dy.c.a().a(context2, cVar.m, iA, aVar, 2, "check plugin file md5 failed");
                fileA.delete();
            } else {
                File fileA2 = a.a(context2, cVar.m);
                a.a(context2, cVar.m, cVar.x, true);
                if (fileA2 != null && fileA2.exists()) {
                    cn.jiguang.t.b.b("UPM", "delete old file:" + fileA2.getAbsolutePath());
                    fileA2.delete();
                }
                cn.jiguang.t.b.b("UPM", "d p val succ");
                cVarA = cn.jiguang.dy.c.a();
                i = cVar.m;
                i2 = 1;
                str = null;
            }
            if (fileA.exists()) {
                return fileA;
            }
            return null;
        }
        context2 = context;
        cn.jiguang.t.b.e("UPM", "d p :" + str2 + " fail.");
        cVarA = cn.jiguang.dy.c.a();
        i = cVar.m;
        aVar = cn.jiguang.r.a.h;
        i2 = 2;
        str = "down load plugin fail.";
        cVarA.a(context2, i, iA, aVar, i2, str);
        if (fileA.exists()) {
            return fileA;
        }
        return null;
    }

    private String a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            LinkedList<String> linkedListE = this.g ? f : e;
            if (f.d() && f.e() != null && f.e().size() > 0) {
                linkedListE = f.e();
            }
            a(context, linkedListE);
            Iterator<String> it = linkedListE.iterator();
            while (it.hasNext()) {
                String strB = b(context, it.next(), str2);
                if (!TextUtils.isEmpty(strB)) {
                    return strB;
                }
            }
        }
        return b(context, str, str2);
    }

    private void a(Context context, int i, long j) {
        try {
            context.getSharedPreferences("cn.jiguang.prefs", 0).edit().putLong("plugin_update_time_" + i, j).apply();
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, int i, String str) {
        if (!b(context, i)) {
            a(context, i, 0L);
        }
        a(context, i, str, null, null, false);
    }

    public void a(Context context, int i, String str, b$c b_c, b$a b_a, boolean z) {
        if (b(context, i)) {
            b(context, i, str, b_c, b_a, z);
        }
    }

    private static void a(Context context, List<String> list) {
        if (!f.c(context) || list == null || list.size() < 2 || list.get(0).contains("ipv6")) {
            return;
        }
        Collections.swap(list, 0, 1);
    }

    public static /* synthetic */ void a(c cVar, Context context, int i, String str, b$c b_c, b$a b_a, boolean z) {
        cVar.b(context, i, str, b_c, b_a, z);
    }

    private void a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    private boolean a(cn.jiguang.r.c cVar, Context context) {
        cn.jiguang.t.b.b("UPM", "c nU l p...");
        File fileA = a.a(context, cVar, true);
        cn.jiguang.t.b.b("UPM", "pII:" + fileA);
        if (fileA == null) {
            return true;
        }
        a.a(context, cVar.m, cVar.x, false);
        cn.jiguang.t.b.b("UPM", "p has exist, p is:" + fileA.getAbsolutePath());
        return false;
    }

    private String b(Context context, String str, String str2) {
        return d.a(context, str, 10000, str2);
    }

    private void b(Context context, int i, String str, b$c b_c, b$a b_a, boolean z) {
        Context context2 = context;
        int i2 = i;
        if (b_a != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                SharedPreferences sharedPreferences = context2.getSharedPreferences("cn.jiguang.prefs", 0);
                long j = sharedPreferences.getLong("plugin_update_time_" + i2, 0L);
                long j2 = sharedPreferences.getLong("plugin_update_interval_" + i2, JConstants.DAY);
                c$1 c_1 = new c$1(this, context2, i2, str, b_c, b_a);
                context2 = context;
                i2 = i;
                if (b_a.a(context2, z, jCurrentTimeMillis, j, j2, i2, c_1)) {
                    return;
                }
            } catch (Throwable th) {
                cn.jiguang.t.b.e("UPM", "UpdateAction failed:" + th.getMessage());
                return;
            }
        }
        File fileB = b(context, i, str);
        if (fileB == null) {
            cn.jiguang.t.b.b("UPM", "pluginFile is null");
        }
        if (b_c != 0 && !b_c.a(fileB)) {
            return;
        }
        a(context2, i2, System.currentTimeMillis());
    }

    private boolean b(Context context, int i) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.prefs", 0);
        long j = sharedPreferences.getLong("plugin_update_time_" + i, 0L);
        StringBuilder sb = new StringBuilder("plugin_update_interval_");
        sb.append(i);
        boolean z = j <= 0 || System.currentTimeMillis() > sharedPreferences.getLong(sb.toString(), JConstants.DAY) + j;
        if (!z) {
            cn.jiguang.t.b.b("UPM", "no need update, last is " + cn.jiguang.u.b.a(j));
        }
        return z;
    }
}
