package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.repackage.com.miui.deviceid.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dq {
    private File[] e;
    private static HashSet<String> d = new HashSet<>();
    public static byte[] a = "FDF1F436161AEF5B".getBytes();
    public static byte[] b = "0102030405060708".getBytes();
    public static String c = "SOCRASH";
    private static final String f = "SOCRASH";

    private static void a(Context context, dq$a dq_a) throws JSONException {
        if (TextUtils.isEmpty(dq_a.b()) || TextUtils.isEmpty(dq_a.c()) || TextUtils.isEmpty(dq_a.d())) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(a(), 0);
        JSONArray jSONArray = new JSONArray(db.a(co.b(db.e(sharedPreferences.getString("SO_ERROR_KEY", "")))));
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject.opt("mk").equals(dq_a.a()) && jSONObject.opt("ak").equals(dq_a.b()) && jSONObject.opt("bk").equals(dq_a.c()) && jSONObject.opt("ik").equals(dq_a.d()) && jSONObject.opt("nk").equals(dq_a.e())) {
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("mk", dq_a.a());
        jSONObject2.putOpt("ak", dq_a.b());
        jSONObject2.putOpt("bk", dq_a.c());
        jSONObject2.putOpt("ik", dq_a.d());
        jSONObject2.putOpt("nk", dq_a.e());
        jSONArray.put(jSONObject2);
        SharedPreferences$Editor sharedPreferences$EditorEdit = sharedPreferences.edit();
        sharedPreferences$EditorEdit.putString("SO_ERROR_KEY", db.g(co.a(db.a(jSONArray.toString()))));
        sharedPreferences$EditorEdit.commit();
    }

    private byte[] b(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            byte[] bArrA = cv.a("a1f5886b7153004c5c99559f5261676f".getBytes(), bArr, "nFy1THrhajaZzz8U".getBytes());
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[bArrA.length - 16];
            System.arraycopy(bArrA, 0, bArr2, 0, 16);
            System.arraycopy(bArrA, 16, bArr3, 0, bArrA.length - 16);
            return !a(cx.a(bArr3, "MD5"), bArr2) ? new byte[0] : bArr3;
        } catch (Throwable unused) {
            return null;
        }
    }

    private File[] b(Context context) {
        File file = new File(dm.a(context));
        if (file.isDirectory()) {
            return file.listFiles();
        }
        return null;
    }

    private void a(Context context, byte[] bArr) {
        List<dq$a> listB;
        if (context == null) {
            return;
        }
        try {
            String str = new String(bArr, "ISO-8859-1");
            if (str.indexOf("{\"") <= 0 || str.indexOf("\"}") <= 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str.substring(str.indexOf("{\""), str.lastIndexOf("\"}") + 2));
            String strOptString = jSONObject.optString("ik");
            String strOptString2 = jSONObject.optString("jk");
            if (!TextUtils.isEmpty(strOptString2) && (listB = dq$a.b(strOptString)) != null) {
                for (int i = 0; i < listB.size(); i++) {
                    dq$a dq_a = listB.get(i);
                    if (strOptString2.contains(dq_a.e())) {
                        a(context, dq_a);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static String a() {
        return cx.b("SO_DYNAMIC_FILE_KEY");
    }

    public void a(Context context) {
        da daVarA;
        try {
            File[] fileArrB = b(context);
            if (fileArrB == null) {
                return;
            }
            this.e = fileArrB;
            try {
                daVarA = new da$a(f, BuildConfig.f, "").a(new String[0]).a();
            } catch (Throwable unused) {
                daVarA = null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < fileArrB.length && i < 10; i++) {
                File file = fileArrB[i];
                if (file != null && file.exists() && file.isFile()) {
                    byte[] bArrB = b(file);
                    if (bArrB != null && bArrB.length != 0 && bArrB.length <= 100000) {
                        String strA = cx.a(bArrB);
                        if (!a(arrayList, strA) && !d.contains(strA)) {
                            a(context, bArrB);
                            d.add(strA);
                            dp.a(daVarA, context, f, cv.b(bArrB));
                            a(file);
                        } else {
                            file.delete();
                        }
                    } else {
                        file.delete();
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    private void a(File file) {
        if (file == null) {
            return;
        }
        try {
            file.delete();
        } catch (Exception unused) {
        }
    }

    private boolean a(List<dq$b> list, String str) {
        if (list == null) {
            return false;
        }
        for (dq$b dq_b : list) {
            if (dq$b.a(dq_b).equals(str)) {
                dq$b.a(dq_b, dq$b.b(dq_b) + 1);
                return true;
            }
        }
        return false;
    }

    private boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0 || bArr.length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }
}
