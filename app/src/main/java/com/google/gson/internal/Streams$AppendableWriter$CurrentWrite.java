package com.google.gson.internal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Streams$AppendableWriter$CurrentWrite implements CharSequence {
    private String cachedString;
    private char[] chars;

    private Streams$AppendableWriter$CurrentWrite() {
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.chars[i];
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.chars.length;
    }

    public void setChars(char[] cArr) {
        this.chars = cArr;
        this.cachedString = null;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return new String(this.chars, i, i2 - i);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        String str = this.cachedString;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.chars);
        this.cachedString = str2;
        return str2;
    }

    public /* synthetic */ Streams$AppendableWriter$CurrentWrite(Streams$1 streams$1) {
        this();
    }
}
