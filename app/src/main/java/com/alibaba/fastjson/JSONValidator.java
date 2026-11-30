package com.alibaba.fastjson;

import defpackage.ae2;
import defpackage.xf2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JSONValidator {
    private char firstChar;
    private xf2 jsonReader;
    private JSONValidator$Type type;
    private Boolean validateResult;

    private JSONValidator(xf2 xf2Var) {
        this.jsonReader = xf2Var;
    }

    public static JSONValidator from(String str) {
        return new JSONValidator(xf2.g1(str));
    }

    public static JSONValidator fromUtf8(byte[] bArr) {
        return new JSONValidator(xf2.i1(bArr));
    }

    public JSONValidator$Type getType() {
        if (this.type == null) {
            validate();
        }
        return this.type;
    }

    public boolean validate() {
        Boolean bool = this.validateResult;
        try {
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                this.firstChar = this.jsonReader.U();
                this.jsonReader.P2();
                this.jsonReader.close();
                char c = this.firstChar;
                if (c == '{') {
                    this.type = JSONValidator$Type.Object;
                } else if (c == '[') {
                    this.type = JSONValidator$Type.Array;
                } else {
                    this.type = JSONValidator$Type.Value;
                }
                boolean zW0 = this.jsonReader.w0();
                this.validateResult = Boolean.valueOf(zW0);
                return zW0;
            } catch (ae2 unused) {
                this.validateResult = Boolean.FALSE;
                this.jsonReader.close();
                return false;
            }
        } catch (Throwable th) {
            this.jsonReader.close();
            throw th;
        }
    }
}
