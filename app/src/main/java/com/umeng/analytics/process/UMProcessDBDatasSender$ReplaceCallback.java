package com.umeng.analytics.process;

import android.text.TextUtils;
import com.umeng.commonsdk.utils.FileLockCallback;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMProcessDBDatasSender$ReplaceCallback implements FileLockCallback {
    final /* synthetic */ UMProcessDBDatasSender a;

    private UMProcessDBDatasSender$ReplaceCallback(UMProcessDBDatasSender uMProcessDBDatasSender) {
        this.a = uMProcessDBDatasSender;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String str2 = a.c;
        if (str.startsWith(str2)) {
            str = str.replaceFirst(str2, "");
        }
        UMProcessDBHelper.getInstance(UMProcessDBDatasSender.access$000(this.a)).deleteEventDatas(str.replace(a.d, ""), null, null);
        return true;
    }

    public /* synthetic */ UMProcessDBDatasSender$ReplaceCallback(UMProcessDBDatasSender uMProcessDBDatasSender, UMProcessDBDatasSender$1 uMProcessDBDatasSender$1) {
        this(uMProcessDBDatasSender);
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i) {
        return false;
    }
}
