package org.repackage.com.meizu.flyme.openidsdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
class SupportInfo {
    String a;
    Boolean b;

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.a, str);
    }

    public boolean b() {
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public void b(String str) {
        this.a = str;
    }

    public boolean a() {
        return this.b != null;
    }

    public void a(boolean z) {
        this.b = Boolean.valueOf(z);
    }
}
