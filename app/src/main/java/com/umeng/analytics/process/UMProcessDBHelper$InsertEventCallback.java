package com.umeng.analytics.process;

import android.text.TextUtils;
import com.umeng.commonsdk.utils.FileLockCallback;
import java.io.File;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMProcessDBHelper$InsertEventCallback implements FileLockCallback {
    final /* synthetic */ UMProcessDBHelper a;

    private UMProcessDBHelper$InsertEventCallback(UMProcessDBHelper uMProcessDBHelper) {
        this.a = uMProcessDBHelper;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String str2 = a.c;
        if (str.startsWith(str2)) {
            str = str.replaceFirst(str2, "");
        }
        this.a.insertEvents(str.replace(a.d, ""), (JSONArray) obj);
        return true;
    }

    public /* synthetic */ UMProcessDBHelper$InsertEventCallback(UMProcessDBHelper uMProcessDBHelper, UMProcessDBHelper$1 uMProcessDBHelper$1) {
        this(uMProcessDBHelper);
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i) {
        return false;
    }
}
