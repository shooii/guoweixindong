package com.alibaba.fastjson.parser;

import defpackage.xf2;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface JSONLexer {
    public static final int ARRAY = 2;
    public static final int END = 4;
    public static final char EOI = 26;
    public static final int NOT_MATCH = -1;
    public static final int NOT_MATCH_NAME = -2;
    public static final int OBJECT = 1;
    public static final int UNKNOWN = 0;
    public static final int VALUE = 3;
    public static final int VALUE_NULL = 5;

    BigDecimal decimalValue();

    char getCurrent();

    xf2 getReader();

    int intValue();

    boolean isBlankInput();

    boolean isEOF();

    long longValue();

    void nextToken();

    void nextToken(int i);

    String stringVal();
}
