package com.bluetrum.utils;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.preference.PreferenceManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FileUtils {
    public static String getDirFromFilePath(String str) {
        return new File(str).getParent();
    }

    public static String getLastPosition(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString("last_position", "");
    }

    public static List<String> listAssetFiles(Context context, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            String[] list = context.getAssets().list(str);
            if (list != null) {
                for (String str3 : list) {
                    if (str2 == null || str3.endsWith(str2)) {
                        arrayList.add(str + "/" + str3);
                    }
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public static byte[] readFile(String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        byte[] bArr = new byte[fileInputStream.available()];
        fileInputStream.read(bArr);
        fileInputStream.close();
        return bArr;
    }

    public static void saveLastPosition(Context context, String str) {
        SharedPreferences$Editor sharedPreferences$EditorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        sharedPreferences$EditorEdit.putString("last_position", str);
        sharedPreferences$EditorEdit.apply();
    }
}
