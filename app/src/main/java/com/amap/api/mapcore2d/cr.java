package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps2d.AMapException;
import java.net.URLDecoder;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cr {
    public static int a = -1;
    public static String b = "";

    /* JADX WARN: Code duplicated, block: B:103:0x020b A[Catch: all -> 0x01b2, TRY_LEAVE, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0223 A[Catch: all -> 0x023c, TryCatch #13 {all -> 0x023c, blocks: (B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232), top: B:164:0x021b, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x022a A[Catch: all -> 0x023c, TryCatch #13 {all -> 0x023c, blocks: (B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232), top: B:164:0x021b, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0232 A[Catch: all -> 0x023c, TRY_LEAVE, TryCatch #13 {all -> 0x023c, blocks: (B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232), top: B:164:0x021b, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0252 A[Catch: all -> 0x01b2, TRY_ENTER, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0281 A[Catch: all -> 0x0288, TRY_LEAVE, TryCatch #16 {all -> 0x0288, blocks: (B:125:0x026a, B:127:0x0281), top: B:168:0x026a, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x029b A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02b1 A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02c7 A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02e0 A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02f6 A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x030f A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0337 A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x033d A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0358 A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x026a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x018f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0195  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a6 A[Catch: all -> 0x01b2, TRY_LEAVE, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01af A[Catch: all -> 0x01b2, TRY_ENTER, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bd A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ce A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01da A[Catch: all -> 0x01b2, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e9 A[Catch: all -> 0x01b2, TRY_LEAVE, TryCatch #8 {all -> 0x01b2, blocks: (B:70:0x019b, B:72:0x01a6, B:75:0x01af, B:101:0x0205, B:103:0x020b, B:119:0x024a, B:122:0x0252, B:123:0x0262, B:133:0x0295, B:135:0x029b, B:136:0x02a9, B:138:0x02b1, B:139:0x02bf, B:141:0x02c7, B:142:0x02d5, B:144:0x02e0, B:145:0x02ee, B:147:0x02f6, B:148:0x0304, B:150:0x030f, B:152:0x0337, B:154:0x033d, B:155:0x0358, B:156:0x035d, B:132:0x028d, B:118:0x0244, B:100:0x0201, B:81:0x01bd, B:82:0x01c1, B:84:0x01ce, B:85:0x01d4, B:87:0x01da, B:89:0x01e0, B:91:0x01e9, B:104:0x021b, B:106:0x0223, B:108:0x0226, B:110:0x022a, B:112:0x0232, B:93:0x01ef, B:95:0x01f5, B:125:0x026a, B:127:0x0281), top: B:163:0x019b, inners: #13, #14, #16 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01f5 A[Catch: all -> 0x01fc, TRY_LEAVE, TryCatch #14 {all -> 0x01fc, blocks: (B:93:0x01ef, B:95:0x01f5), top: B:166:0x01ef, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01fe  */
    public static cr$a a(Context context, da daVar, String str, Map<String, String> map, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        ey eyVarA;
        byte[] bArr;
        String str7;
        JSONObject jSONObject;
        int i;
        String str8;
        String str9;
        String string;
        String str10;
        cr$a$a cr_a_a;
        JSONObject jSONObject2;
        String str11;
        String str12;
        JSONObject jSONObject3;
        String str13;
        cr$a$b cr_a_b;
        da daVarA;
        String[] strArrSplit;
        int i2;
        String str14 = "11K";
        cr$a cr_a = new cr$a();
        cr_a.w = new JSONObject();
        cw.a().a(context);
        String strA = null;
        try {
            er erVar = new er();
            str2 = "off";
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    str3 = "11K";
                    try {
                        sb.append(str);
                        sb.append(";14N;15K;16H");
                        String string2 = sb.toString();
                        try {
                            cr$b cr_b = new cr$b(context, daVar, string2, map);
                            eyVarA = erVar.a(cr_b, cr_b.a());
                            if (eyVarA != null) {
                                try {
                                    bArr = eyVarA.a;
                                } catch (cp e) {
                                    e = e;
                                    str6 = string2;
                                    str4 = "16H";
                                    str5 = "result";
                                    bArr = null;
                                    cr_a.a = e.a();
                                    Cdo.a(daVar, "/v3/iasdkauth", e);
                                    str7 = str6;
                                    if (bArr != null) {
                                        if (TextUtils.isEmpty(strA)) {
                                            strA = db.a(bArr);
                                        }
                                        try {
                                            jSONObject = new JSONObject(strA);
                                            if (jSONObject.has("status")) {
                                                i = jSONObject.getInt("status");
                                                if (i == 1) {
                                                    a = 1;
                                                } else if (i == 0) {
                                                    str8 = "authcsid";
                                                    str9 = "authgsid";
                                                    if (eyVarA != null) {
                                                        str8 = eyVarA.c;
                                                        str9 = eyVarA.d;
                                                    }
                                                    db.a(context, str8, str9, jSONObject);
                                                    a = 0;
                                                    if (jSONObject.has("info")) {
                                                        b = jSONObject.getString("info");
                                                    }
                                                    if (jSONObject.has("infocode")) {
                                                        string = jSONObject.getString("infocode");
                                                    } else {
                                                        string = "";
                                                    }
                                                    Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                                                    if (a == 0) {
                                                        cr_a.a = b;
                                                    }
                                                }
                                                try {
                                                    if (jSONObject.has("ver")) {
                                                        cr_a.b = jSONObject.getInt("ver");
                                                        str10 = str5;
                                                        if (db.a(jSONObject, str10)) {
                                                            cr_a_a = new cr$a$a();
                                                            cr_a_a.a = false;
                                                            cr_a_a.b = false;
                                                            cr_a.x = cr_a_a;
                                                            jSONObject2 = jSONObject.getJSONObject(str10);
                                                            try {
                                                                strArrSplit = str7.split(";");
                                                                if (strArrSplit != null) {
                                                                    for (String str15 : strArrSplit) {
                                                                        if (jSONObject2.has(str15)) {
                                                                            cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th) {
                                                                dl.a(th, "at", "co");
                                                            }
                                                            str11 = str4;
                                                            if (db.a(jSONObject2, str11)) {
                                                                cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                            }
                                                            str12 = str3;
                                                            if (db.a(jSONObject2, str12)) {
                                                                try {
                                                                    jSONObject3 = jSONObject2.getJSONObject(str12);
                                                                    cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                                    str13 = str2;
                                                                    if (jSONObject3.has(str13)) {
                                                                        cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    dl.a(th2, "AuthConfigManager", "loadException");
                                                                }
                                                            }
                                                            if (db.a(jSONObject2, "001")) {
                                                                JSONObject jSONObject4 = jSONObject2.getJSONObject("001");
                                                                cr$a$d cr_a_d = new cr$a$d();
                                                                a(jSONObject4, cr_a_d);
                                                                cr_a.y = cr_a_d;
                                                            }
                                                            if (db.a(jSONObject2, "002")) {
                                                                JSONObject jSONObject5 = jSONObject2.getJSONObject("002");
                                                                cr$a$c cr_a_c = new cr$a$c();
                                                                a(jSONObject5, cr_a_c);
                                                                cr_a.A = cr_a_c;
                                                            }
                                                            if (db.a(jSONObject2, "14S")) {
                                                                JSONObject jSONObject6 = jSONObject2.getJSONObject("14S");
                                                                cr$a$c cr_a_c2 = new cr$a$c();
                                                                a(jSONObject6, cr_a_c2);
                                                                cr_a.B = cr_a_c2;
                                                            }
                                                            a(cr_a, jSONObject2);
                                                            if (db.a(jSONObject2, "14Z")) {
                                                                JSONObject jSONObject7 = jSONObject2.getJSONObject("14Z");
                                                                cr$a$f cr_a_f = new cr$a$f();
                                                                a(jSONObject7, cr_a_f);
                                                                cr_a.G = cr_a_f;
                                                            }
                                                            if (db.a(jSONObject2, "151")) {
                                                                JSONObject jSONObject8 = jSONObject2.getJSONObject("151");
                                                                cr$a$e cr_a_e = new cr$a$e();
                                                                a(jSONObject8, cr_a_e);
                                                                cr_a.z = cr_a_e;
                                                            }
                                                            a(cr_a, jSONObject2);
                                                            if (db.a(jSONObject2, "14N")) {
                                                                JSONObject jSONObject9 = jSONObject2.getJSONObject("14N");
                                                                cr_a_b = new cr$a$b();
                                                                cr_a_b.a = a(jSONObject9.optString("able"), false);
                                                                cr_a_b.b = jSONObject9.optString("url");
                                                                cr_a_b.c = jSONObject9.optString("md5");
                                                                if (cr_a_b.a) {
                                                                    daVarA = dj.a();
                                                                    if (daVarA != null) {
                                                                        ea eaVar = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                        eaVar.a(z);
                                                                        new dz(context, eaVar, daVarA).a();
                                                                    }
                                                                } else {
                                                                    ef.a(context, "aiu");
                                                                }
                                                            }
                                                            a(context, jSONObject2);
                                                        }
                                                    } else {
                                                        str10 = str5;
                                                        if (db.a(jSONObject, str10)) {
                                                            cr_a_a = new cr$a$a();
                                                            cr_a_a.a = false;
                                                            cr_a_a.b = false;
                                                            cr_a.x = cr_a_a;
                                                            jSONObject2 = jSONObject.getJSONObject(str10);
                                                            strArrSplit = str7.split(";");
                                                            if (strArrSplit != null) {
                                                                while (i2 < r8) {
                                                                    if (jSONObject2.has(str15)) {
                                                                        cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                                    }
                                                                }
                                                            }
                                                            str11 = str4;
                                                            if (db.a(jSONObject2, str11)) {
                                                                cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                            }
                                                            str12 = str3;
                                                            if (db.a(jSONObject2, str12)) {
                                                                jSONObject3 = jSONObject2.getJSONObject(str12);
                                                                cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                                str13 = str2;
                                                                if (jSONObject3.has(str13)) {
                                                                    cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                                }
                                                            }
                                                            if (db.a(jSONObject2, "001")) {
                                                                JSONObject jSONObject10 = jSONObject2.getJSONObject("001");
                                                                cr$a$d cr_a_d2 = new cr$a$d();
                                                                a(jSONObject10, cr_a_d2);
                                                                cr_a.y = cr_a_d2;
                                                            }
                                                            if (db.a(jSONObject2, "002")) {
                                                                JSONObject jSONObject11 = jSONObject2.getJSONObject("002");
                                                                cr$a$c cr_a_c3 = new cr$a$c();
                                                                a(jSONObject11, cr_a_c3);
                                                                cr_a.A = cr_a_c3;
                                                            }
                                                            if (db.a(jSONObject2, "14S")) {
                                                                JSONObject jSONObject12 = jSONObject2.getJSONObject("14S");
                                                                cr$a$c cr_a_c4 = new cr$a$c();
                                                                a(jSONObject12, cr_a_c4);
                                                                cr_a.B = cr_a_c4;
                                                            }
                                                            a(cr_a, jSONObject2);
                                                            if (db.a(jSONObject2, "14Z")) {
                                                                JSONObject jSONObject13 = jSONObject2.getJSONObject("14Z");
                                                                cr$a$f cr_a_f2 = new cr$a$f();
                                                                a(jSONObject13, cr_a_f2);
                                                                cr_a.G = cr_a_f2;
                                                            }
                                                            if (db.a(jSONObject2, "151")) {
                                                                JSONObject jSONObject14 = jSONObject2.getJSONObject("151");
                                                                cr$a$e cr_a_e2 = new cr$a$e();
                                                                a(jSONObject14, cr_a_e2);
                                                                cr_a.z = cr_a_e2;
                                                            }
                                                            a(cr_a, jSONObject2);
                                                            if (db.a(jSONObject2, "14N")) {
                                                                JSONObject jSONObject15 = jSONObject2.getJSONObject("14N");
                                                                cr_a_b = new cr$a$b();
                                                                cr_a_b.a = a(jSONObject15.optString("able"), false);
                                                                cr_a_b.b = jSONObject15.optString("url");
                                                                cr_a_b.c = jSONObject15.optString("md5");
                                                                if (cr_a_b.a) {
                                                                    daVarA = dj.a();
                                                                    if (daVarA != null) {
                                                                        ea eaVar2 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                        eaVar2.a(z);
                                                                        new dz(context, eaVar2, daVarA).a();
                                                                    }
                                                                } else {
                                                                    ef.a(context, "aiu");
                                                                }
                                                            }
                                                            a(context, jSONObject2);
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    dl.a(th3, "at", "lc");
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            dl.a(th4, "at", "lc");
                                        }
                                    }
                                    return cr_a;
                                } catch (IllegalBlockSizeException unused) {
                                    str6 = string2;
                                    str4 = "16H";
                                    str5 = "result";
                                    bArr = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    str6 = string2;
                                    str4 = "16H";
                                    str5 = "result";
                                    bArr = null;
                                    Cdo.c(th, "at", "lc");
                                    str7 = str6;
                                    if (bArr != null) {
                                        if (TextUtils.isEmpty(strA)) {
                                            strA = db.a(bArr);
                                        }
                                        jSONObject = new JSONObject(strA);
                                        if (jSONObject.has("status")) {
                                            i = jSONObject.getInt("status");
                                            if (i == 1) {
                                                a = 1;
                                            } else if (i == 0) {
                                                str8 = "authcsid";
                                                str9 = "authgsid";
                                                if (eyVarA != null) {
                                                    str8 = eyVarA.c;
                                                    str9 = eyVarA.d;
                                                }
                                                db.a(context, str8, str9, jSONObject);
                                                a = 0;
                                                if (jSONObject.has("info")) {
                                                    b = jSONObject.getString("info");
                                                }
                                                if (jSONObject.has("infocode")) {
                                                    string = jSONObject.getString("infocode");
                                                } else {
                                                    string = "";
                                                }
                                                Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                                                if (a == 0) {
                                                    cr_a.a = b;
                                                }
                                            }
                                            if (jSONObject.has("ver")) {
                                                cr_a.b = jSONObject.getInt("ver");
                                                str10 = str5;
                                                if (db.a(jSONObject, str10)) {
                                                    cr_a_a = new cr$a$a();
                                                    cr_a_a.a = false;
                                                    cr_a_a.b = false;
                                                    cr_a.x = cr_a_a;
                                                    jSONObject2 = jSONObject.getJSONObject(str10);
                                                    strArrSplit = str7.split(";");
                                                    if (strArrSplit != null) {
                                                        while (i2 < r8) {
                                                            if (jSONObject2.has(str15)) {
                                                                cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                            }
                                                        }
                                                    }
                                                    str11 = str4;
                                                    if (db.a(jSONObject2, str11)) {
                                                        cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                    }
                                                    str12 = str3;
                                                    if (db.a(jSONObject2, str12)) {
                                                        jSONObject3 = jSONObject2.getJSONObject(str12);
                                                        cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                        str13 = str2;
                                                        if (jSONObject3.has(str13)) {
                                                            cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                        }
                                                    }
                                                    if (db.a(jSONObject2, "001")) {
                                                        JSONObject jSONObject16 = jSONObject2.getJSONObject("001");
                                                        cr$a$d cr_a_d3 = new cr$a$d();
                                                        a(jSONObject16, cr_a_d3);
                                                        cr_a.y = cr_a_d3;
                                                    }
                                                    if (db.a(jSONObject2, "002")) {
                                                        JSONObject jSONObject17 = jSONObject2.getJSONObject("002");
                                                        cr$a$c cr_a_c5 = new cr$a$c();
                                                        a(jSONObject17, cr_a_c5);
                                                        cr_a.A = cr_a_c5;
                                                    }
                                                    if (db.a(jSONObject2, "14S")) {
                                                        JSONObject jSONObject18 = jSONObject2.getJSONObject("14S");
                                                        cr$a$c cr_a_c6 = new cr$a$c();
                                                        a(jSONObject18, cr_a_c6);
                                                        cr_a.B = cr_a_c6;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14Z")) {
                                                        JSONObject jSONObject19 = jSONObject2.getJSONObject("14Z");
                                                        cr$a$f cr_a_f3 = new cr$a$f();
                                                        a(jSONObject19, cr_a_f3);
                                                        cr_a.G = cr_a_f3;
                                                    }
                                                    if (db.a(jSONObject2, "151")) {
                                                        JSONObject jSONObject110 = jSONObject2.getJSONObject("151");
                                                        cr$a$e cr_a_e3 = new cr$a$e();
                                                        a(jSONObject110, cr_a_e3);
                                                        cr_a.z = cr_a_e3;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14N")) {
                                                        JSONObject jSONObject111 = jSONObject2.getJSONObject("14N");
                                                        cr_a_b = new cr$a$b();
                                                        cr_a_b.a = a(jSONObject111.optString("able"), false);
                                                        cr_a_b.b = jSONObject111.optString("url");
                                                        cr_a_b.c = jSONObject111.optString("md5");
                                                        if (cr_a_b.a) {
                                                            daVarA = dj.a();
                                                            if (daVarA != null) {
                                                                ea eaVar3 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                eaVar3.a(z);
                                                                new dz(context, eaVar3, daVarA).a();
                                                            }
                                                        } else {
                                                            ef.a(context, "aiu");
                                                        }
                                                    }
                                                    a(context, jSONObject2);
                                                }
                                            } else {
                                                str10 = str5;
                                                if (db.a(jSONObject, str10)) {
                                                    cr_a_a = new cr$a$a();
                                                    cr_a_a.a = false;
                                                    cr_a_a.b = false;
                                                    cr_a.x = cr_a_a;
                                                    jSONObject2 = jSONObject.getJSONObject(str10);
                                                    strArrSplit = str7.split(";");
                                                    if (strArrSplit != null) {
                                                        while (i2 < r8) {
                                                            if (jSONObject2.has(str15)) {
                                                                cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                            }
                                                        }
                                                    }
                                                    str11 = str4;
                                                    if (db.a(jSONObject2, str11)) {
                                                        cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                    }
                                                    str12 = str3;
                                                    if (db.a(jSONObject2, str12)) {
                                                        jSONObject3 = jSONObject2.getJSONObject(str12);
                                                        cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                        str13 = str2;
                                                        if (jSONObject3.has(str13)) {
                                                            cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                        }
                                                    }
                                                    if (db.a(jSONObject2, "001")) {
                                                        JSONObject jSONObject112 = jSONObject2.getJSONObject("001");
                                                        cr$a$d cr_a_d4 = new cr$a$d();
                                                        a(jSONObject112, cr_a_d4);
                                                        cr_a.y = cr_a_d4;
                                                    }
                                                    if (db.a(jSONObject2, "002")) {
                                                        JSONObject jSONObject113 = jSONObject2.getJSONObject("002");
                                                        cr$a$c cr_a_c7 = new cr$a$c();
                                                        a(jSONObject113, cr_a_c7);
                                                        cr_a.A = cr_a_c7;
                                                    }
                                                    if (db.a(jSONObject2, "14S")) {
                                                        JSONObject jSONObject114 = jSONObject2.getJSONObject("14S");
                                                        cr$a$c cr_a_c8 = new cr$a$c();
                                                        a(jSONObject114, cr_a_c8);
                                                        cr_a.B = cr_a_c8;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14Z")) {
                                                        JSONObject jSONObject115 = jSONObject2.getJSONObject("14Z");
                                                        cr$a$f cr_a_f4 = new cr$a$f();
                                                        a(jSONObject115, cr_a_f4);
                                                        cr_a.G = cr_a_f4;
                                                    }
                                                    if (db.a(jSONObject2, "151")) {
                                                        JSONObject jSONObject116 = jSONObject2.getJSONObject("151");
                                                        cr$a$e cr_a_e4 = new cr$a$e();
                                                        a(jSONObject116, cr_a_e4);
                                                        cr_a.z = cr_a_e4;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14N")) {
                                                        JSONObject jSONObject117 = jSONObject2.getJSONObject("14N");
                                                        cr_a_b = new cr$a$b();
                                                        cr_a_b.a = a(jSONObject117.optString("able"), false);
                                                        cr_a_b.b = jSONObject117.optString("url");
                                                        cr_a_b.c = jSONObject117.optString("md5");
                                                        if (cr_a_b.a) {
                                                            daVarA = dj.a();
                                                            if (daVarA != null) {
                                                                ea eaVar4 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                eaVar4.a(z);
                                                                new dz(context, eaVar4, daVarA).a();
                                                            }
                                                        } else {
                                                            ef.a(context, "aiu");
                                                        }
                                                    }
                                                    a(context, jSONObject2);
                                                }
                                            }
                                        }
                                    }
                                    return cr_a;
                                }
                            } else {
                                bArr = null;
                            }
                            try {
                                byte[] bArr2 = new byte[16];
                                byte[] bArr3 = new byte[bArr.length - 16];
                                str6 = string2;
                                str4 = "16H";
                                try {
                                    System.arraycopy(bArr, 0, bArr2, 0, 16);
                                    str5 = "result";
                                    try {
                                        System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
                                        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                                        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                                        cipher.init(2, secretKeySpec, new IvParameterSpec(db.c()));
                                        strA = db.a(cipher.doFinal(bArr3));
                                    } catch (cp e2) {
                                        e = e2;
                                        eyVarA = eyVarA;
                                        cr_a.a = e.a();
                                        Cdo.a(daVar, "/v3/iasdkauth", e);
                                        str7 = str6;
                                        if (bArr != null) {
                                            if (TextUtils.isEmpty(strA)) {
                                                strA = db.a(bArr);
                                            }
                                            jSONObject = new JSONObject(strA);
                                            if (jSONObject.has("status")) {
                                                i = jSONObject.getInt("status");
                                                if (i == 1) {
                                                    a = 1;
                                                } else if (i == 0) {
                                                    str8 = "authcsid";
                                                    str9 = "authgsid";
                                                    if (eyVarA != null) {
                                                        str8 = eyVarA.c;
                                                        str9 = eyVarA.d;
                                                    }
                                                    db.a(context, str8, str9, jSONObject);
                                                    a = 0;
                                                    if (jSONObject.has("info")) {
                                                        b = jSONObject.getString("info");
                                                    }
                                                    if (jSONObject.has("infocode")) {
                                                        string = jSONObject.getString("infocode");
                                                    } else {
                                                        string = "";
                                                    }
                                                    Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                                                    if (a == 0) {
                                                        cr_a.a = b;
                                                    }
                                                }
                                                if (jSONObject.has("ver")) {
                                                    cr_a.b = jSONObject.getInt("ver");
                                                    str10 = str5;
                                                    if (db.a(jSONObject, str10)) {
                                                        cr_a_a = new cr$a$a();
                                                        cr_a_a.a = false;
                                                        cr_a_a.b = false;
                                                        cr_a.x = cr_a_a;
                                                        jSONObject2 = jSONObject.getJSONObject(str10);
                                                        strArrSplit = str7.split(";");
                                                        if (strArrSplit != null) {
                                                            while (i2 < r8) {
                                                                if (jSONObject2.has(str15)) {
                                                                    cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                                }
                                                            }
                                                        }
                                                        str11 = str4;
                                                        if (db.a(jSONObject2, str11)) {
                                                            cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                        }
                                                        str12 = str3;
                                                        if (db.a(jSONObject2, str12)) {
                                                            jSONObject3 = jSONObject2.getJSONObject(str12);
                                                            cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                            str13 = str2;
                                                            if (jSONObject3.has(str13)) {
                                                                cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                            }
                                                        }
                                                        if (db.a(jSONObject2, "001")) {
                                                            JSONObject jSONObject118 = jSONObject2.getJSONObject("001");
                                                            cr$a$d cr_a_d5 = new cr$a$d();
                                                            a(jSONObject118, cr_a_d5);
                                                            cr_a.y = cr_a_d5;
                                                        }
                                                        if (db.a(jSONObject2, "002")) {
                                                            JSONObject jSONObject119 = jSONObject2.getJSONObject("002");
                                                            cr$a$c cr_a_c9 = new cr$a$c();
                                                            a(jSONObject119, cr_a_c9);
                                                            cr_a.A = cr_a_c9;
                                                        }
                                                        if (db.a(jSONObject2, "14S")) {
                                                            JSONObject jSONObject1110 = jSONObject2.getJSONObject("14S");
                                                            cr$a$c cr_a_c10 = new cr$a$c();
                                                            a(jSONObject1110, cr_a_c10);
                                                            cr_a.B = cr_a_c10;
                                                        }
                                                        a(cr_a, jSONObject2);
                                                        if (db.a(jSONObject2, "14Z")) {
                                                            JSONObject jSONObject1111 = jSONObject2.getJSONObject("14Z");
                                                            cr$a$f cr_a_f5 = new cr$a$f();
                                                            a(jSONObject1111, cr_a_f5);
                                                            cr_a.G = cr_a_f5;
                                                        }
                                                        if (db.a(jSONObject2, "151")) {
                                                            JSONObject jSONObject1112 = jSONObject2.getJSONObject("151");
                                                            cr$a$e cr_a_e5 = new cr$a$e();
                                                            a(jSONObject1112, cr_a_e5);
                                                            cr_a.z = cr_a_e5;
                                                        }
                                                        a(cr_a, jSONObject2);
                                                        if (db.a(jSONObject2, "14N")) {
                                                            JSONObject jSONObject1113 = jSONObject2.getJSONObject("14N");
                                                            cr_a_b = new cr$a$b();
                                                            cr_a_b.a = a(jSONObject1113.optString("able"), false);
                                                            cr_a_b.b = jSONObject1113.optString("url");
                                                            cr_a_b.c = jSONObject1113.optString("md5");
                                                            if (cr_a_b.a) {
                                                                daVarA = dj.a();
                                                                if (daVarA != null) {
                                                                    ea eaVar5 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                    eaVar5.a(z);
                                                                    new dz(context, eaVar5, daVarA).a();
                                                                }
                                                            } else {
                                                                ef.a(context, "aiu");
                                                            }
                                                        }
                                                        a(context, jSONObject2);
                                                    }
                                                } else {
                                                    str10 = str5;
                                                    if (db.a(jSONObject, str10)) {
                                                        cr_a_a = new cr$a$a();
                                                        cr_a_a.a = false;
                                                        cr_a_a.b = false;
                                                        cr_a.x = cr_a_a;
                                                        jSONObject2 = jSONObject.getJSONObject(str10);
                                                        strArrSplit = str7.split(";");
                                                        if (strArrSplit != null) {
                                                            while (i2 < r8) {
                                                                if (jSONObject2.has(str15)) {
                                                                    cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                                }
                                                            }
                                                        }
                                                        str11 = str4;
                                                        if (db.a(jSONObject2, str11)) {
                                                            cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                        }
                                                        str12 = str3;
                                                        if (db.a(jSONObject2, str12)) {
                                                            jSONObject3 = jSONObject2.getJSONObject(str12);
                                                            cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                            str13 = str2;
                                                            if (jSONObject3.has(str13)) {
                                                                cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                            }
                                                        }
                                                        if (db.a(jSONObject2, "001")) {
                                                            JSONObject jSONObject1114 = jSONObject2.getJSONObject("001");
                                                            cr$a$d cr_a_d6 = new cr$a$d();
                                                            a(jSONObject1114, cr_a_d6);
                                                            cr_a.y = cr_a_d6;
                                                        }
                                                        if (db.a(jSONObject2, "002")) {
                                                            JSONObject jSONObject1115 = jSONObject2.getJSONObject("002");
                                                            cr$a$c cr_a_c11 = new cr$a$c();
                                                            a(jSONObject1115, cr_a_c11);
                                                            cr_a.A = cr_a_c11;
                                                        }
                                                        if (db.a(jSONObject2, "14S")) {
                                                            JSONObject jSONObject1116 = jSONObject2.getJSONObject("14S");
                                                            cr$a$c cr_a_c12 = new cr$a$c();
                                                            a(jSONObject1116, cr_a_c12);
                                                            cr_a.B = cr_a_c12;
                                                        }
                                                        a(cr_a, jSONObject2);
                                                        if (db.a(jSONObject2, "14Z")) {
                                                            JSONObject jSONObject1117 = jSONObject2.getJSONObject("14Z");
                                                            cr$a$f cr_a_f6 = new cr$a$f();
                                                            a(jSONObject1117, cr_a_f6);
                                                            cr_a.G = cr_a_f6;
                                                        }
                                                        if (db.a(jSONObject2, "151")) {
                                                            JSONObject jSONObject1118 = jSONObject2.getJSONObject("151");
                                                            cr$a$e cr_a_e6 = new cr$a$e();
                                                            a(jSONObject1118, cr_a_e6);
                                                            cr_a.z = cr_a_e6;
                                                        }
                                                        a(cr_a, jSONObject2);
                                                        if (db.a(jSONObject2, "14N")) {
                                                            JSONObject jSONObject1119 = jSONObject2.getJSONObject("14N");
                                                            cr_a_b = new cr$a$b();
                                                            cr_a_b.a = a(jSONObject1119.optString("able"), false);
                                                            cr_a_b.b = jSONObject1119.optString("url");
                                                            cr_a_b.c = jSONObject1119.optString("md5");
                                                            if (cr_a_b.a) {
                                                                daVarA = dj.a();
                                                                if (daVarA != null) {
                                                                    ea eaVar6 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                    eaVar6.a(z);
                                                                    new dz(context, eaVar6, daVarA).a();
                                                                }
                                                            } else {
                                                                ef.a(context, "aiu");
                                                            }
                                                        }
                                                        a(context, jSONObject2);
                                                    }
                                                }
                                            }
                                        }
                                        return cr_a;
                                    } catch (IllegalBlockSizeException unused2) {
                                    } catch (Throwable th6) {
                                        th = th6;
                                        eyVarA = eyVarA;
                                        Cdo.c(th, "at", "lc");
                                        str7 = str6;
                                        if (bArr != null) {
                                            if (TextUtils.isEmpty(strA)) {
                                                strA = db.a(bArr);
                                            }
                                            jSONObject = new JSONObject(strA);
                                            if (jSONObject.has("status")) {
                                                i = jSONObject.getInt("status");
                                                if (i == 1) {
                                                    a = 1;
                                                } else if (i == 0) {
                                                    str8 = "authcsid";
                                                    str9 = "authgsid";
                                                    if (eyVarA != null) {
                                                        str8 = eyVarA.c;
                                                        str9 = eyVarA.d;
                                                    }
                                                    db.a(context, str8, str9, jSONObject);
                                                    a = 0;
                                                    if (jSONObject.has("info")) {
                                                        b = jSONObject.getString("info");
                                                    }
                                                    if (jSONObject.has("infocode")) {
                                                        string = jSONObject.getString("infocode");
                                                    } else {
                                                        string = "";
                                                    }
                                                    Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                                                    if (a == 0) {
                                                        cr_a.a = b;
                                                    }
                                                }
                                                if (jSONObject.has("ver")) {
                                                    cr_a.b = jSONObject.getInt("ver");
                                                    str10 = str5;
                                                    if (db.a(jSONObject, str10)) {
                                                        cr_a_a = new cr$a$a();
                                                        cr_a_a.a = false;
                                                        cr_a_a.b = false;
                                                        cr_a.x = cr_a_a;
                                                        jSONObject2 = jSONObject.getJSONObject(str10);
                                                        strArrSplit = str7.split(";");
                                                        if (strArrSplit != null) {
                                                            while (i2 < r8) {
                                                                if (jSONObject2.has(str15)) {
                                                                    cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                                }
                                                            }
                                                        }
                                                        str11 = str4;
                                                        if (db.a(jSONObject2, str11)) {
                                                            cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                        }
                                                        str12 = str3;
                                                        if (db.a(jSONObject2, str12)) {
                                                            jSONObject3 = jSONObject2.getJSONObject(str12);
                                                            cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                            str13 = str2;
                                                            if (jSONObject3.has(str13)) {
                                                                cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                            }
                                                        }
                                                        if (db.a(jSONObject2, "001")) {
                                                            JSONObject jSONObject11110 = jSONObject2.getJSONObject("001");
                                                            cr$a$d cr_a_d7 = new cr$a$d();
                                                            a(jSONObject11110, cr_a_d7);
                                                            cr_a.y = cr_a_d7;
                                                        }
                                                        if (db.a(jSONObject2, "002")) {
                                                            JSONObject jSONObject11111 = jSONObject2.getJSONObject("002");
                                                            cr$a$c cr_a_c13 = new cr$a$c();
                                                            a(jSONObject11111, cr_a_c13);
                                                            cr_a.A = cr_a_c13;
                                                        }
                                                        if (db.a(jSONObject2, "14S")) {
                                                            JSONObject jSONObject11112 = jSONObject2.getJSONObject("14S");
                                                            cr$a$c cr_a_c14 = new cr$a$c();
                                                            a(jSONObject11112, cr_a_c14);
                                                            cr_a.B = cr_a_c14;
                                                        }
                                                        a(cr_a, jSONObject2);
                                                        if (db.a(jSONObject2, "14Z")) {
                                                            JSONObject jSONObject11113 = jSONObject2.getJSONObject("14Z");
                                                            cr$a$f cr_a_f7 = new cr$a$f();
                                                            a(jSONObject11113, cr_a_f7);
                                                            cr_a.G = cr_a_f7;
                                                        }
                                                        if (db.a(jSONObject2, "151")) {
                                                            JSONObject jSONObject11114 = jSONObject2.getJSONObject("151");
                                                            cr$a$e cr_a_e7 = new cr$a$e();
                                                            a(jSONObject11114, cr_a_e7);
                                                            cr_a.z = cr_a_e7;
                                                        }
                                                        a(cr_a, jSONObject2);
                                                        if (db.a(jSONObject2, "14N")) {
                                                            JSONObject jSONObject11115 = jSONObject2.getJSONObject("14N");
                                                            cr_a_b = new cr$a$b();
                                                            cr_a_b.a = a(jSONObject11115.optString("able"), false);
                                                            cr_a_b.b = jSONObject11115.optString("url");
                                                            cr_a_b.c = jSONObject11115.optString("md5");
                                                            if (cr_a_b.a) {
                                                                daVarA = dj.a();
                                                                if (daVarA != null) {
                                                                    ea eaVar7 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                    eaVar7.a(z);
                                                                    new dz(context, eaVar7, daVarA).a();
                                                                }
                                                            } else {
                                                                ef.a(context, "aiu");
                                                            }
                                                        }
                                                        a(context, jSONObject2);
                                                    }
                                                } else {
                                                    str10 = str5;
                                                    if (db.a(jSONObject, str10)) {
                                                        cr_a_a = new cr$a$a();
                                                        cr_a_a.a = false;
                                                        cr_a_a.b = false;
                                                        cr_a.x = cr_a_a;
                                                        jSONObject2 = jSONObject.getJSONObject(str10);
                                                        strArrSplit = str7.split(";");
                                                        if (strArrSplit != null) {
                                                            while (i2 < r8) {
                                                                if (jSONObject2.has(str15)) {
                                                                    cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                                }
                                                            }
                                                        }
                                                        str11 = str4;
                                                        if (db.a(jSONObject2, str11)) {
                                                            cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                        }
                                                        str12 = str3;
                                                        if (db.a(jSONObject2, str12)) {
                                                            jSONObject3 = jSONObject2.getJSONObject(str12);
                                                            cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                            str13 = str2;
                                                            if (jSONObject3.has(str13)) {
                                                                cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                            }
                                                        }
                                                        if (db.a(jSONObject2, "001")) {
                                                            JSONObject jSONObject11116 = jSONObject2.getJSONObject("001");
                                                            cr$a$d cr_a_d8 = new cr$a$d();
                                                            a(jSONObject11116, cr_a_d8);
                                                            cr_a.y = cr_a_d8;
                                                        }
                                                        if (db.a(jSONObject2, "002")) {
                                                            JSONObject jSONObject11117 = jSONObject2.getJSONObject("002");
                                                            cr$a$c cr_a_c15 = new cr$a$c();
                                                            a(jSONObject11117, cr_a_c15);
                                                            cr_a.A = cr_a_c15;
                                                        }
                                                        if (db.a(jSONObject2, "14S")) {
                                                            JSONObject jSONObject11118 = jSONObject2.getJSONObject("14S");
                                                            cr$a$c cr_a_c16 = new cr$a$c();
                                                            a(jSONObject11118, cr_a_c16);
                                                            cr_a.B = cr_a_c16;
                                                        }
                                                        a(cr_a, jSONObject2);
                                                        if (db.a(jSONObject2, "14Z")) {
                                                            JSONObject jSONObject11119 = jSONObject2.getJSONObject("14Z");
                                                            cr$a$f cr_a_f8 = new cr$a$f();
                                                            a(jSONObject11119, cr_a_f8);
                                                            cr_a.G = cr_a_f8;
                                                        }
                                                        if (db.a(jSONObject2, "151")) {
                                                            JSONObject jSONObject111110 = jSONObject2.getJSONObject("151");
                                                            cr$a$e cr_a_e8 = new cr$a$e();
                                                            a(jSONObject111110, cr_a_e8);
                                                            cr_a.z = cr_a_e8;
                                                        }
                                                        a(cr_a, jSONObject2);
                                                        if (db.a(jSONObject2, "14N")) {
                                                            JSONObject jSONObject111111 = jSONObject2.getJSONObject("14N");
                                                            cr_a_b = new cr$a$b();
                                                            cr_a_b.a = a(jSONObject111111.optString("able"), false);
                                                            cr_a_b.b = jSONObject111111.optString("url");
                                                            cr_a_b.c = jSONObject111111.optString("md5");
                                                            if (cr_a_b.a) {
                                                                daVarA = dj.a();
                                                                if (daVarA != null) {
                                                                    ea eaVar8 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                    eaVar8.a(z);
                                                                    new dz(context, eaVar8, daVarA).a();
                                                                }
                                                            } else {
                                                                ef.a(context, "aiu");
                                                            }
                                                        }
                                                        a(context, jSONObject2);
                                                    }
                                                }
                                            }
                                        }
                                        return cr_a;
                                    }
                                } catch (cp e3) {
                                    e = e3;
                                    str5 = "result";
                                    eyVarA = eyVarA;
                                    cr_a.a = e.a();
                                    Cdo.a(daVar, "/v3/iasdkauth", e);
                                    str7 = str6;
                                    if (bArr != null) {
                                        if (TextUtils.isEmpty(strA)) {
                                            strA = db.a(bArr);
                                        }
                                        jSONObject = new JSONObject(strA);
                                        if (jSONObject.has("status")) {
                                            i = jSONObject.getInt("status");
                                            if (i == 1) {
                                                a = 1;
                                            } else if (i == 0) {
                                                str8 = "authcsid";
                                                str9 = "authgsid";
                                                if (eyVarA != null) {
                                                    str8 = eyVarA.c;
                                                    str9 = eyVarA.d;
                                                }
                                                db.a(context, str8, str9, jSONObject);
                                                a = 0;
                                                if (jSONObject.has("info")) {
                                                    b = jSONObject.getString("info");
                                                }
                                                if (jSONObject.has("infocode")) {
                                                    string = jSONObject.getString("infocode");
                                                } else {
                                                    string = "";
                                                }
                                                Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                                                if (a == 0) {
                                                    cr_a.a = b;
                                                }
                                            }
                                            if (jSONObject.has("ver")) {
                                                cr_a.b = jSONObject.getInt("ver");
                                                str10 = str5;
                                                if (db.a(jSONObject, str10)) {
                                                    cr_a_a = new cr$a$a();
                                                    cr_a_a.a = false;
                                                    cr_a_a.b = false;
                                                    cr_a.x = cr_a_a;
                                                    jSONObject2 = jSONObject.getJSONObject(str10);
                                                    strArrSplit = str7.split(";");
                                                    if (strArrSplit != null) {
                                                        while (i2 < r8) {
                                                            if (jSONObject2.has(str15)) {
                                                                cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                            }
                                                        }
                                                    }
                                                    str11 = str4;
                                                    if (db.a(jSONObject2, str11)) {
                                                        cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                    }
                                                    str12 = str3;
                                                    if (db.a(jSONObject2, str12)) {
                                                        jSONObject3 = jSONObject2.getJSONObject(str12);
                                                        cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                        str13 = str2;
                                                        if (jSONObject3.has(str13)) {
                                                            cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                        }
                                                    }
                                                    if (db.a(jSONObject2, "001")) {
                                                        JSONObject jSONObject111112 = jSONObject2.getJSONObject("001");
                                                        cr$a$d cr_a_d9 = new cr$a$d();
                                                        a(jSONObject111112, cr_a_d9);
                                                        cr_a.y = cr_a_d9;
                                                    }
                                                    if (db.a(jSONObject2, "002")) {
                                                        JSONObject jSONObject111113 = jSONObject2.getJSONObject("002");
                                                        cr$a$c cr_a_c17 = new cr$a$c();
                                                        a(jSONObject111113, cr_a_c17);
                                                        cr_a.A = cr_a_c17;
                                                    }
                                                    if (db.a(jSONObject2, "14S")) {
                                                        JSONObject jSONObject111114 = jSONObject2.getJSONObject("14S");
                                                        cr$a$c cr_a_c18 = new cr$a$c();
                                                        a(jSONObject111114, cr_a_c18);
                                                        cr_a.B = cr_a_c18;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14Z")) {
                                                        JSONObject jSONObject111115 = jSONObject2.getJSONObject("14Z");
                                                        cr$a$f cr_a_f9 = new cr$a$f();
                                                        a(jSONObject111115, cr_a_f9);
                                                        cr_a.G = cr_a_f9;
                                                    }
                                                    if (db.a(jSONObject2, "151")) {
                                                        JSONObject jSONObject111116 = jSONObject2.getJSONObject("151");
                                                        cr$a$e cr_a_e9 = new cr$a$e();
                                                        a(jSONObject111116, cr_a_e9);
                                                        cr_a.z = cr_a_e9;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14N")) {
                                                        JSONObject jSONObject111117 = jSONObject2.getJSONObject("14N");
                                                        cr_a_b = new cr$a$b();
                                                        cr_a_b.a = a(jSONObject111117.optString("able"), false);
                                                        cr_a_b.b = jSONObject111117.optString("url");
                                                        cr_a_b.c = jSONObject111117.optString("md5");
                                                        if (cr_a_b.a) {
                                                            daVarA = dj.a();
                                                            if (daVarA != null) {
                                                                ea eaVar9 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                eaVar9.a(z);
                                                                new dz(context, eaVar9, daVarA).a();
                                                            }
                                                        } else {
                                                            ef.a(context, "aiu");
                                                        }
                                                    }
                                                    a(context, jSONObject2);
                                                }
                                            } else {
                                                str10 = str5;
                                                if (db.a(jSONObject, str10)) {
                                                    cr_a_a = new cr$a$a();
                                                    cr_a_a.a = false;
                                                    cr_a_a.b = false;
                                                    cr_a.x = cr_a_a;
                                                    jSONObject2 = jSONObject.getJSONObject(str10);
                                                    strArrSplit = str7.split(";");
                                                    if (strArrSplit != null) {
                                                        while (i2 < r8) {
                                                            if (jSONObject2.has(str15)) {
                                                                cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                            }
                                                        }
                                                    }
                                                    str11 = str4;
                                                    if (db.a(jSONObject2, str11)) {
                                                        cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                    }
                                                    str12 = str3;
                                                    if (db.a(jSONObject2, str12)) {
                                                        jSONObject3 = jSONObject2.getJSONObject(str12);
                                                        cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                        str13 = str2;
                                                        if (jSONObject3.has(str13)) {
                                                            cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                        }
                                                    }
                                                    if (db.a(jSONObject2, "001")) {
                                                        JSONObject jSONObject111118 = jSONObject2.getJSONObject("001");
                                                        cr$a$d cr_a_d10 = new cr$a$d();
                                                        a(jSONObject111118, cr_a_d10);
                                                        cr_a.y = cr_a_d10;
                                                    }
                                                    if (db.a(jSONObject2, "002")) {
                                                        JSONObject jSONObject111119 = jSONObject2.getJSONObject("002");
                                                        cr$a$c cr_a_c19 = new cr$a$c();
                                                        a(jSONObject111119, cr_a_c19);
                                                        cr_a.A = cr_a_c19;
                                                    }
                                                    if (db.a(jSONObject2, "14S")) {
                                                        JSONObject jSONObject1111110 = jSONObject2.getJSONObject("14S");
                                                        cr$a$c cr_a_c110 = new cr$a$c();
                                                        a(jSONObject1111110, cr_a_c110);
                                                        cr_a.B = cr_a_c110;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14Z")) {
                                                        JSONObject jSONObject1111111 = jSONObject2.getJSONObject("14Z");
                                                        cr$a$f cr_a_f10 = new cr$a$f();
                                                        a(jSONObject1111111, cr_a_f10);
                                                        cr_a.G = cr_a_f10;
                                                    }
                                                    if (db.a(jSONObject2, "151")) {
                                                        JSONObject jSONObject1111112 = jSONObject2.getJSONObject("151");
                                                        cr$a$e cr_a_e10 = new cr$a$e();
                                                        a(jSONObject1111112, cr_a_e10);
                                                        cr_a.z = cr_a_e10;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14N")) {
                                                        JSONObject jSONObject1111113 = jSONObject2.getJSONObject("14N");
                                                        cr_a_b = new cr$a$b();
                                                        cr_a_b.a = a(jSONObject1111113.optString("able"), false);
                                                        cr_a_b.b = jSONObject1111113.optString("url");
                                                        cr_a_b.c = jSONObject1111113.optString("md5");
                                                        if (cr_a_b.a) {
                                                            daVarA = dj.a();
                                                            if (daVarA != null) {
                                                                ea eaVar10 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                eaVar10.a(z);
                                                                new dz(context, eaVar10, daVarA).a();
                                                            }
                                                        } else {
                                                            ef.a(context, "aiu");
                                                        }
                                                    }
                                                    a(context, jSONObject2);
                                                }
                                            }
                                        }
                                    }
                                    return cr_a;
                                } catch (IllegalBlockSizeException unused3) {
                                    str5 = "result";
                                } catch (Throwable th7) {
                                    th = th7;
                                    str5 = "result";
                                    eyVarA = eyVarA;
                                    Cdo.c(th, "at", "lc");
                                    str7 = str6;
                                    if (bArr != null) {
                                        if (TextUtils.isEmpty(strA)) {
                                            strA = db.a(bArr);
                                        }
                                        jSONObject = new JSONObject(strA);
                                        if (jSONObject.has("status")) {
                                            i = jSONObject.getInt("status");
                                            if (i == 1) {
                                                a = 1;
                                            } else if (i == 0) {
                                                str8 = "authcsid";
                                                str9 = "authgsid";
                                                if (eyVarA != null) {
                                                    str8 = eyVarA.c;
                                                    str9 = eyVarA.d;
                                                }
                                                db.a(context, str8, str9, jSONObject);
                                                a = 0;
                                                if (jSONObject.has("info")) {
                                                    b = jSONObject.getString("info");
                                                }
                                                if (jSONObject.has("infocode")) {
                                                    string = jSONObject.getString("infocode");
                                                } else {
                                                    string = "";
                                                }
                                                Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                                                if (a == 0) {
                                                    cr_a.a = b;
                                                }
                                            }
                                            if (jSONObject.has("ver")) {
                                                cr_a.b = jSONObject.getInt("ver");
                                                str10 = str5;
                                                if (db.a(jSONObject, str10)) {
                                                    cr_a_a = new cr$a$a();
                                                    cr_a_a.a = false;
                                                    cr_a_a.b = false;
                                                    cr_a.x = cr_a_a;
                                                    jSONObject2 = jSONObject.getJSONObject(str10);
                                                    strArrSplit = str7.split(";");
                                                    if (strArrSplit != null) {
                                                        while (i2 < r8) {
                                                            if (jSONObject2.has(str15)) {
                                                                cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                            }
                                                        }
                                                    }
                                                    str11 = str4;
                                                    if (db.a(jSONObject2, str11)) {
                                                        cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                    }
                                                    str12 = str3;
                                                    if (db.a(jSONObject2, str12)) {
                                                        jSONObject3 = jSONObject2.getJSONObject(str12);
                                                        cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                        str13 = str2;
                                                        if (jSONObject3.has(str13)) {
                                                            cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                        }
                                                    }
                                                    if (db.a(jSONObject2, "001")) {
                                                        JSONObject jSONObject1111114 = jSONObject2.getJSONObject("001");
                                                        cr$a$d cr_a_d11 = new cr$a$d();
                                                        a(jSONObject1111114, cr_a_d11);
                                                        cr_a.y = cr_a_d11;
                                                    }
                                                    if (db.a(jSONObject2, "002")) {
                                                        JSONObject jSONObject1111115 = jSONObject2.getJSONObject("002");
                                                        cr$a$c cr_a_c111 = new cr$a$c();
                                                        a(jSONObject1111115, cr_a_c111);
                                                        cr_a.A = cr_a_c111;
                                                    }
                                                    if (db.a(jSONObject2, "14S")) {
                                                        JSONObject jSONObject1111116 = jSONObject2.getJSONObject("14S");
                                                        cr$a$c cr_a_c112 = new cr$a$c();
                                                        a(jSONObject1111116, cr_a_c112);
                                                        cr_a.B = cr_a_c112;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14Z")) {
                                                        JSONObject jSONObject1111117 = jSONObject2.getJSONObject("14Z");
                                                        cr$a$f cr_a_f11 = new cr$a$f();
                                                        a(jSONObject1111117, cr_a_f11);
                                                        cr_a.G = cr_a_f11;
                                                    }
                                                    if (db.a(jSONObject2, "151")) {
                                                        JSONObject jSONObject1111118 = jSONObject2.getJSONObject("151");
                                                        cr$a$e cr_a_e11 = new cr$a$e();
                                                        a(jSONObject1111118, cr_a_e11);
                                                        cr_a.z = cr_a_e11;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14N")) {
                                                        JSONObject jSONObject1111119 = jSONObject2.getJSONObject("14N");
                                                        cr_a_b = new cr$a$b();
                                                        cr_a_b.a = a(jSONObject1111119.optString("able"), false);
                                                        cr_a_b.b = jSONObject1111119.optString("url");
                                                        cr_a_b.c = jSONObject1111119.optString("md5");
                                                        if (cr_a_b.a) {
                                                            daVarA = dj.a();
                                                            if (daVarA != null) {
                                                                ea eaVar11 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                eaVar11.a(z);
                                                                new dz(context, eaVar11, daVarA).a();
                                                            }
                                                        } else {
                                                            ef.a(context, "aiu");
                                                        }
                                                    }
                                                    a(context, jSONObject2);
                                                }
                                            } else {
                                                str10 = str5;
                                                if (db.a(jSONObject, str10)) {
                                                    cr_a_a = new cr$a$a();
                                                    cr_a_a.a = false;
                                                    cr_a_a.b = false;
                                                    cr_a.x = cr_a_a;
                                                    jSONObject2 = jSONObject.getJSONObject(str10);
                                                    strArrSplit = str7.split(";");
                                                    if (strArrSplit != null) {
                                                        while (i2 < r8) {
                                                            if (jSONObject2.has(str15)) {
                                                                cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                                            }
                                                        }
                                                    }
                                                    str11 = str4;
                                                    if (db.a(jSONObject2, str11)) {
                                                        cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                                    }
                                                    str12 = str3;
                                                    if (db.a(jSONObject2, str12)) {
                                                        jSONObject3 = jSONObject2.getJSONObject(str12);
                                                        cr_a_a.a = a(jSONObject3.getString("able"), false);
                                                        str13 = str2;
                                                        if (jSONObject3.has(str13)) {
                                                            cr_a_a.c = jSONObject3.getJSONObject(str13);
                                                        }
                                                    }
                                                    if (db.a(jSONObject2, "001")) {
                                                        JSONObject jSONObject11111110 = jSONObject2.getJSONObject("001");
                                                        cr$a$d cr_a_d12 = new cr$a$d();
                                                        a(jSONObject11111110, cr_a_d12);
                                                        cr_a.y = cr_a_d12;
                                                    }
                                                    if (db.a(jSONObject2, "002")) {
                                                        JSONObject jSONObject11111111 = jSONObject2.getJSONObject("002");
                                                        cr$a$c cr_a_c113 = new cr$a$c();
                                                        a(jSONObject11111111, cr_a_c113);
                                                        cr_a.A = cr_a_c113;
                                                    }
                                                    if (db.a(jSONObject2, "14S")) {
                                                        JSONObject jSONObject11111112 = jSONObject2.getJSONObject("14S");
                                                        cr$a$c cr_a_c114 = new cr$a$c();
                                                        a(jSONObject11111112, cr_a_c114);
                                                        cr_a.B = cr_a_c114;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14Z")) {
                                                        JSONObject jSONObject11111113 = jSONObject2.getJSONObject("14Z");
                                                        cr$a$f cr_a_f12 = new cr$a$f();
                                                        a(jSONObject11111113, cr_a_f12);
                                                        cr_a.G = cr_a_f12;
                                                    }
                                                    if (db.a(jSONObject2, "151")) {
                                                        JSONObject jSONObject11111114 = jSONObject2.getJSONObject("151");
                                                        cr$a$e cr_a_e12 = new cr$a$e();
                                                        a(jSONObject11111114, cr_a_e12);
                                                        cr_a.z = cr_a_e12;
                                                    }
                                                    a(cr_a, jSONObject2);
                                                    if (db.a(jSONObject2, "14N")) {
                                                        JSONObject jSONObject11111115 = jSONObject2.getJSONObject("14N");
                                                        cr_a_b = new cr$a$b();
                                                        cr_a_b.a = a(jSONObject11111115.optString("able"), false);
                                                        cr_a_b.b = jSONObject11111115.optString("url");
                                                        cr_a_b.c = jSONObject11111115.optString("md5");
                                                        if (cr_a_b.a) {
                                                            daVarA = dj.a();
                                                            if (daVarA != null) {
                                                                ea eaVar12 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                                                eaVar12.a(z);
                                                                new dz(context, eaVar12, daVarA).a();
                                                            }
                                                        } else {
                                                            ef.a(context, "aiu");
                                                        }
                                                    }
                                                    a(context, jSONObject2);
                                                }
                                            }
                                        }
                                    }
                                    return cr_a;
                                }
                            } catch (cp e4) {
                                e = e4;
                                str6 = string2;
                                str4 = "16H";
                            } catch (IllegalBlockSizeException unused4) {
                                str6 = string2;
                                str4 = "16H";
                            } catch (Throwable th8) {
                                th = th8;
                                str6 = string2;
                                str4 = "16H";
                            }
                            eyVarA = eyVarA;
                        } catch (cp e5) {
                            throw e5;
                        } catch (Throwable unused5) {
                            throw new cp(AMapException.ERROR_UNKNOWN);
                        }
                    } catch (cp e6) {
                        throw e6;
                    } catch (Throwable unused6) {
                    }
                } catch (cp e7) {
                    throw e7;
                } catch (Throwable unused7) {
                }
            } catch (cp e8) {
                e = e8;
                str6 = str14;
                eyVarA = null;
                bArr = null;
                cr_a.a = e.a();
                Cdo.a(daVar, "/v3/iasdkauth", e);
                str7 = str6;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strA)) {
                        strA = db.a(bArr);
                    }
                    jSONObject = new JSONObject(strA);
                    if (jSONObject.has("status")) {
                        i = jSONObject.getInt("status");
                        if (i == 1) {
                            a = 1;
                        } else if (i == 0) {
                            str8 = "authcsid";
                            str9 = "authgsid";
                            if (eyVarA != null) {
                                str8 = eyVarA.c;
                                str9 = eyVarA.d;
                            }
                            db.a(context, str8, str9, jSONObject);
                            a = 0;
                            if (jSONObject.has("info")) {
                                b = jSONObject.getString("info");
                            }
                            if (jSONObject.has("infocode")) {
                                string = jSONObject.getString("infocode");
                            } else {
                                string = "";
                            }
                            Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                            if (a == 0) {
                                cr_a.a = b;
                            }
                        }
                        if (jSONObject.has("ver")) {
                            cr_a.b = jSONObject.getInt("ver");
                            str10 = str5;
                            if (db.a(jSONObject, str10)) {
                                cr_a_a = new cr$a$a();
                                cr_a_a.a = false;
                                cr_a_a.b = false;
                                cr_a.x = cr_a_a;
                                jSONObject2 = jSONObject.getJSONObject(str10);
                                strArrSplit = str7.split(";");
                                if (strArrSplit != null) {
                                    while (i2 < r8) {
                                        if (jSONObject2.has(str15)) {
                                            cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                        }
                                    }
                                }
                                str11 = str4;
                                if (db.a(jSONObject2, str11)) {
                                    cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                }
                                str12 = str3;
                                if (db.a(jSONObject2, str12)) {
                                    jSONObject3 = jSONObject2.getJSONObject(str12);
                                    cr_a_a.a = a(jSONObject3.getString("able"), false);
                                    str13 = str2;
                                    if (jSONObject3.has(str13)) {
                                        cr_a_a.c = jSONObject3.getJSONObject(str13);
                                    }
                                }
                                if (db.a(jSONObject2, "001")) {
                                    JSONObject jSONObject11111116 = jSONObject2.getJSONObject("001");
                                    cr$a$d cr_a_d13 = new cr$a$d();
                                    a(jSONObject11111116, cr_a_d13);
                                    cr_a.y = cr_a_d13;
                                }
                                if (db.a(jSONObject2, "002")) {
                                    JSONObject jSONObject11111117 = jSONObject2.getJSONObject("002");
                                    cr$a$c cr_a_c115 = new cr$a$c();
                                    a(jSONObject11111117, cr_a_c115);
                                    cr_a.A = cr_a_c115;
                                }
                                if (db.a(jSONObject2, "14S")) {
                                    JSONObject jSONObject11111118 = jSONObject2.getJSONObject("14S");
                                    cr$a$c cr_a_c116 = new cr$a$c();
                                    a(jSONObject11111118, cr_a_c116);
                                    cr_a.B = cr_a_c116;
                                }
                                a(cr_a, jSONObject2);
                                if (db.a(jSONObject2, "14Z")) {
                                    JSONObject jSONObject11111119 = jSONObject2.getJSONObject("14Z");
                                    cr$a$f cr_a_f13 = new cr$a$f();
                                    a(jSONObject11111119, cr_a_f13);
                                    cr_a.G = cr_a_f13;
                                }
                                if (db.a(jSONObject2, "151")) {
                                    JSONObject jSONObject111111110 = jSONObject2.getJSONObject("151");
                                    cr$a$e cr_a_e13 = new cr$a$e();
                                    a(jSONObject111111110, cr_a_e13);
                                    cr_a.z = cr_a_e13;
                                }
                                a(cr_a, jSONObject2);
                                if (db.a(jSONObject2, "14N")) {
                                    JSONObject jSONObject111111111 = jSONObject2.getJSONObject("14N");
                                    cr_a_b = new cr$a$b();
                                    cr_a_b.a = a(jSONObject111111111.optString("able"), false);
                                    cr_a_b.b = jSONObject111111111.optString("url");
                                    cr_a_b.c = jSONObject111111111.optString("md5");
                                    if (cr_a_b.a) {
                                        daVarA = dj.a();
                                        if (daVarA != null) {
                                            ea eaVar13 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                            eaVar13.a(z);
                                            new dz(context, eaVar13, daVarA).a();
                                        }
                                    } else {
                                        ef.a(context, "aiu");
                                    }
                                }
                                a(context, jSONObject2);
                            }
                        } else {
                            str10 = str5;
                            if (db.a(jSONObject, str10)) {
                                cr_a_a = new cr$a$a();
                                cr_a_a.a = false;
                                cr_a_a.b = false;
                                cr_a.x = cr_a_a;
                                jSONObject2 = jSONObject.getJSONObject(str10);
                                strArrSplit = str7.split(";");
                                if (strArrSplit != null) {
                                    while (i2 < r8) {
                                        if (jSONObject2.has(str15)) {
                                            cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                        }
                                    }
                                }
                                str11 = str4;
                                if (db.a(jSONObject2, str11)) {
                                    cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                }
                                str12 = str3;
                                if (db.a(jSONObject2, str12)) {
                                    jSONObject3 = jSONObject2.getJSONObject(str12);
                                    cr_a_a.a = a(jSONObject3.getString("able"), false);
                                    str13 = str2;
                                    if (jSONObject3.has(str13)) {
                                        cr_a_a.c = jSONObject3.getJSONObject(str13);
                                    }
                                }
                                if (db.a(jSONObject2, "001")) {
                                    JSONObject jSONObject111111112 = jSONObject2.getJSONObject("001");
                                    cr$a$d cr_a_d14 = new cr$a$d();
                                    a(jSONObject111111112, cr_a_d14);
                                    cr_a.y = cr_a_d14;
                                }
                                if (db.a(jSONObject2, "002")) {
                                    JSONObject jSONObject111111113 = jSONObject2.getJSONObject("002");
                                    cr$a$c cr_a_c117 = new cr$a$c();
                                    a(jSONObject111111113, cr_a_c117);
                                    cr_a.A = cr_a_c117;
                                }
                                if (db.a(jSONObject2, "14S")) {
                                    JSONObject jSONObject111111114 = jSONObject2.getJSONObject("14S");
                                    cr$a$c cr_a_c118 = new cr$a$c();
                                    a(jSONObject111111114, cr_a_c118);
                                    cr_a.B = cr_a_c118;
                                }
                                a(cr_a, jSONObject2);
                                if (db.a(jSONObject2, "14Z")) {
                                    JSONObject jSONObject111111115 = jSONObject2.getJSONObject("14Z");
                                    cr$a$f cr_a_f14 = new cr$a$f();
                                    a(jSONObject111111115, cr_a_f14);
                                    cr_a.G = cr_a_f14;
                                }
                                if (db.a(jSONObject2, "151")) {
                                    JSONObject jSONObject111111116 = jSONObject2.getJSONObject("151");
                                    cr$a$e cr_a_e14 = new cr$a$e();
                                    a(jSONObject111111116, cr_a_e14);
                                    cr_a.z = cr_a_e14;
                                }
                                a(cr_a, jSONObject2);
                                if (db.a(jSONObject2, "14N")) {
                                    JSONObject jSONObject111111117 = jSONObject2.getJSONObject("14N");
                                    cr_a_b = new cr$a$b();
                                    cr_a_b.a = a(jSONObject111111117.optString("able"), false);
                                    cr_a_b.b = jSONObject111111117.optString("url");
                                    cr_a_b.c = jSONObject111111117.optString("md5");
                                    if (cr_a_b.a) {
                                        daVarA = dj.a();
                                        if (daVarA != null) {
                                            ea eaVar14 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                            eaVar14.a(z);
                                            new dz(context, eaVar14, daVarA).a();
                                        }
                                    } else {
                                        ef.a(context, "aiu");
                                    }
                                }
                                a(context, jSONObject2);
                            }
                        }
                    }
                }
                return cr_a;
            } catch (IllegalBlockSizeException unused8) {
                str6 = str14;
                eyVarA = null;
                bArr = null;
            } catch (Throwable th9) {
                th = th9;
                str6 = str14;
                eyVarA = null;
                bArr = null;
                Cdo.c(th, "at", "lc");
                str7 = str6;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strA)) {
                        strA = db.a(bArr);
                    }
                    jSONObject = new JSONObject(strA);
                    if (jSONObject.has("status")) {
                        i = jSONObject.getInt("status");
                        if (i == 1) {
                            a = 1;
                        } else if (i == 0) {
                            str8 = "authcsid";
                            str9 = "authgsid";
                            if (eyVarA != null) {
                                str8 = eyVarA.c;
                                str9 = eyVarA.d;
                            }
                            db.a(context, str8, str9, jSONObject);
                            a = 0;
                            if (jSONObject.has("info")) {
                                b = jSONObject.getString("info");
                            }
                            if (jSONObject.has("infocode")) {
                                string = jSONObject.getString("infocode");
                            } else {
                                string = "";
                            }
                            Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                            if (a == 0) {
                                cr_a.a = b;
                            }
                        }
                        if (jSONObject.has("ver")) {
                            cr_a.b = jSONObject.getInt("ver");
                            str10 = str5;
                            if (db.a(jSONObject, str10)) {
                                cr_a_a = new cr$a$a();
                                cr_a_a.a = false;
                                cr_a_a.b = false;
                                cr_a.x = cr_a_a;
                                jSONObject2 = jSONObject.getJSONObject(str10);
                                strArrSplit = str7.split(";");
                                if (strArrSplit != null) {
                                    while (i2 < r8) {
                                        if (jSONObject2.has(str15)) {
                                            cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                        }
                                    }
                                }
                                str11 = str4;
                                if (db.a(jSONObject2, str11)) {
                                    cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                }
                                str12 = str3;
                                if (db.a(jSONObject2, str12)) {
                                    jSONObject3 = jSONObject2.getJSONObject(str12);
                                    cr_a_a.a = a(jSONObject3.getString("able"), false);
                                    str13 = str2;
                                    if (jSONObject3.has(str13)) {
                                        cr_a_a.c = jSONObject3.getJSONObject(str13);
                                    }
                                }
                                if (db.a(jSONObject2, "001")) {
                                    JSONObject jSONObject111111118 = jSONObject2.getJSONObject("001");
                                    cr$a$d cr_a_d15 = new cr$a$d();
                                    a(jSONObject111111118, cr_a_d15);
                                    cr_a.y = cr_a_d15;
                                }
                                if (db.a(jSONObject2, "002")) {
                                    JSONObject jSONObject111111119 = jSONObject2.getJSONObject("002");
                                    cr$a$c cr_a_c119 = new cr$a$c();
                                    a(jSONObject111111119, cr_a_c119);
                                    cr_a.A = cr_a_c119;
                                }
                                if (db.a(jSONObject2, "14S")) {
                                    JSONObject jSONObject1111111110 = jSONObject2.getJSONObject("14S");
                                    cr$a$c cr_a_c1110 = new cr$a$c();
                                    a(jSONObject1111111110, cr_a_c1110);
                                    cr_a.B = cr_a_c1110;
                                }
                                a(cr_a, jSONObject2);
                                if (db.a(jSONObject2, "14Z")) {
                                    JSONObject jSONObject1111111111 = jSONObject2.getJSONObject("14Z");
                                    cr$a$f cr_a_f15 = new cr$a$f();
                                    a(jSONObject1111111111, cr_a_f15);
                                    cr_a.G = cr_a_f15;
                                }
                                if (db.a(jSONObject2, "151")) {
                                    JSONObject jSONObject1111111112 = jSONObject2.getJSONObject("151");
                                    cr$a$e cr_a_e15 = new cr$a$e();
                                    a(jSONObject1111111112, cr_a_e15);
                                    cr_a.z = cr_a_e15;
                                }
                                a(cr_a, jSONObject2);
                                if (db.a(jSONObject2, "14N")) {
                                    JSONObject jSONObject1111111113 = jSONObject2.getJSONObject("14N");
                                    cr_a_b = new cr$a$b();
                                    cr_a_b.a = a(jSONObject1111111113.optString("able"), false);
                                    cr_a_b.b = jSONObject1111111113.optString("url");
                                    cr_a_b.c = jSONObject1111111113.optString("md5");
                                    if (cr_a_b.a) {
                                        daVarA = dj.a();
                                        if (daVarA != null) {
                                            ea eaVar15 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                            eaVar15.a(z);
                                            new dz(context, eaVar15, daVarA).a();
                                        }
                                    } else {
                                        ef.a(context, "aiu");
                                    }
                                }
                                a(context, jSONObject2);
                            }
                        } else {
                            str10 = str5;
                            if (db.a(jSONObject, str10)) {
                                cr_a_a = new cr$a$a();
                                cr_a_a.a = false;
                                cr_a_a.b = false;
                                cr_a.x = cr_a_a;
                                jSONObject2 = jSONObject.getJSONObject(str10);
                                strArrSplit = str7.split(";");
                                if (strArrSplit != null) {
                                    while (i2 < r8) {
                                        if (jSONObject2.has(str15)) {
                                            cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                        }
                                    }
                                }
                                str11 = str4;
                                if (db.a(jSONObject2, str11)) {
                                    cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                                }
                                str12 = str3;
                                if (db.a(jSONObject2, str12)) {
                                    jSONObject3 = jSONObject2.getJSONObject(str12);
                                    cr_a_a.a = a(jSONObject3.getString("able"), false);
                                    str13 = str2;
                                    if (jSONObject3.has(str13)) {
                                        cr_a_a.c = jSONObject3.getJSONObject(str13);
                                    }
                                }
                                if (db.a(jSONObject2, "001")) {
                                    JSONObject jSONObject1111111114 = jSONObject2.getJSONObject("001");
                                    cr$a$d cr_a_d16 = new cr$a$d();
                                    a(jSONObject1111111114, cr_a_d16);
                                    cr_a.y = cr_a_d16;
                                }
                                if (db.a(jSONObject2, "002")) {
                                    JSONObject jSONObject1111111115 = jSONObject2.getJSONObject("002");
                                    cr$a$c cr_a_c1111 = new cr$a$c();
                                    a(jSONObject1111111115, cr_a_c1111);
                                    cr_a.A = cr_a_c1111;
                                }
                                if (db.a(jSONObject2, "14S")) {
                                    JSONObject jSONObject1111111116 = jSONObject2.getJSONObject("14S");
                                    cr$a$c cr_a_c1112 = new cr$a$c();
                                    a(jSONObject1111111116, cr_a_c1112);
                                    cr_a.B = cr_a_c1112;
                                }
                                a(cr_a, jSONObject2);
                                if (db.a(jSONObject2, "14Z")) {
                                    JSONObject jSONObject1111111117 = jSONObject2.getJSONObject("14Z");
                                    cr$a$f cr_a_f16 = new cr$a$f();
                                    a(jSONObject1111111117, cr_a_f16);
                                    cr_a.G = cr_a_f16;
                                }
                                if (db.a(jSONObject2, "151")) {
                                    JSONObject jSONObject1111111118 = jSONObject2.getJSONObject("151");
                                    cr$a$e cr_a_e16 = new cr$a$e();
                                    a(jSONObject1111111118, cr_a_e16);
                                    cr_a.z = cr_a_e16;
                                }
                                a(cr_a, jSONObject2);
                                if (db.a(jSONObject2, "14N")) {
                                    JSONObject jSONObject1111111119 = jSONObject2.getJSONObject("14N");
                                    cr_a_b = new cr$a$b();
                                    cr_a_b.a = a(jSONObject1111111119.optString("able"), false);
                                    cr_a_b.b = jSONObject1111111119.optString("url");
                                    cr_a_b.c = jSONObject1111111119.optString("md5");
                                    if (cr_a_b.a) {
                                        daVarA = dj.a();
                                        if (daVarA != null) {
                                            ea eaVar16 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                            eaVar16.a(z);
                                            new dz(context, eaVar16, daVarA).a();
                                        }
                                    } else {
                                        ef.a(context, "aiu");
                                    }
                                }
                                a(context, jSONObject2);
                            }
                        }
                    }
                }
                return cr_a;
            }
        } catch (cp e9) {
            e = e9;
            str2 = "off";
            str3 = "11K";
            str4 = "16H";
            str5 = "result";
            str14 = str;
        } catch (IllegalBlockSizeException unused9) {
            str2 = "off";
            str3 = "11K";
            str4 = "16H";
            str5 = "result";
            str14 = str;
        } catch (Throwable th10) {
            th = th10;
            str2 = "off";
            str3 = "11K";
            str4 = "16H";
            str5 = "result";
            str14 = str;
        }
        str7 = str6;
        if (bArr != null) {
            if (TextUtils.isEmpty(strA)) {
                strA = db.a(bArr);
            }
            jSONObject = new JSONObject(strA);
            if (jSONObject.has("status")) {
                i = jSONObject.getInt("status");
                if (i == 1) {
                    a = 1;
                } else if (i == 0) {
                    str8 = "authcsid";
                    str9 = "authgsid";
                    if (eyVarA != null) {
                        str8 = eyVarA.c;
                        str9 = eyVarA.d;
                    }
                    db.a(context, str8, str9, jSONObject);
                    a = 0;
                    if (jSONObject.has("info")) {
                        b = jSONObject.getString("info");
                    }
                    if (jSONObject.has("infocode")) {
                        string = jSONObject.getString("infocode");
                    } else {
                        string = "";
                    }
                    Cdo.a(daVar, "/v3/iasdkauth", b, str9, string);
                    if (a == 0) {
                        cr_a.a = b;
                    }
                }
                if (jSONObject.has("ver")) {
                    cr_a.b = jSONObject.getInt("ver");
                    str10 = str5;
                    if (db.a(jSONObject, str10)) {
                        cr_a_a = new cr$a$a();
                        cr_a_a.a = false;
                        cr_a_a.b = false;
                        cr_a.x = cr_a_a;
                        jSONObject2 = jSONObject.getJSONObject(str10);
                        strArrSplit = str7.split(";");
                        if (strArrSplit != null && strArrSplit.length > 0) {
                            while (i2 < r8) {
                                if (jSONObject2.has(str15)) {
                                    cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                }
                            }
                        }
                        str11 = str4;
                        if (db.a(jSONObject2, str11)) {
                            cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                        }
                        str12 = str3;
                        if (db.a(jSONObject2, str12)) {
                            jSONObject3 = jSONObject2.getJSONObject(str12);
                            cr_a_a.a = a(jSONObject3.getString("able"), false);
                            str13 = str2;
                            if (jSONObject3.has(str13)) {
                                cr_a_a.c = jSONObject3.getJSONObject(str13);
                            }
                        }
                        if (db.a(jSONObject2, "001")) {
                            JSONObject jSONObject11111111110 = jSONObject2.getJSONObject("001");
                            cr$a$d cr_a_d17 = new cr$a$d();
                            a(jSONObject11111111110, cr_a_d17);
                            cr_a.y = cr_a_d17;
                        }
                        if (db.a(jSONObject2, "002")) {
                            JSONObject jSONObject11111111111 = jSONObject2.getJSONObject("002");
                            cr$a$c cr_a_c1113 = new cr$a$c();
                            a(jSONObject11111111111, cr_a_c1113);
                            cr_a.A = cr_a_c1113;
                        }
                        if (db.a(jSONObject2, "14S")) {
                            JSONObject jSONObject11111111112 = jSONObject2.getJSONObject("14S");
                            cr$a$c cr_a_c1114 = new cr$a$c();
                            a(jSONObject11111111112, cr_a_c1114);
                            cr_a.B = cr_a_c1114;
                        }
                        a(cr_a, jSONObject2);
                        if (db.a(jSONObject2, "14Z")) {
                            JSONObject jSONObject11111111113 = jSONObject2.getJSONObject("14Z");
                            cr$a$f cr_a_f17 = new cr$a$f();
                            a(jSONObject11111111113, cr_a_f17);
                            cr_a.G = cr_a_f17;
                        }
                        if (db.a(jSONObject2, "151")) {
                            JSONObject jSONObject11111111114 = jSONObject2.getJSONObject("151");
                            cr$a$e cr_a_e17 = new cr$a$e();
                            a(jSONObject11111111114, cr_a_e17);
                            cr_a.z = cr_a_e17;
                        }
                        a(cr_a, jSONObject2);
                        if (db.a(jSONObject2, "14N")) {
                            JSONObject jSONObject11111111115 = jSONObject2.getJSONObject("14N");
                            cr_a_b = new cr$a$b();
                            cr_a_b.a = a(jSONObject11111111115.optString("able"), false);
                            cr_a_b.b = jSONObject11111111115.optString("url");
                            cr_a_b.c = jSONObject11111111115.optString("md5");
                            if (cr_a_b.a) {
                                daVarA = dj.a();
                                if (daVarA != null) {
                                    ea eaVar17 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                    eaVar17.a(z);
                                    new dz(context, eaVar17, daVarA).a();
                                }
                            } else {
                                ef.a(context, "aiu");
                            }
                        }
                        a(context, jSONObject2);
                    }
                } else {
                    str10 = str5;
                    if (db.a(jSONObject, str10)) {
                        cr_a_a = new cr$a$a();
                        cr_a_a.a = false;
                        cr_a_a.b = false;
                        cr_a.x = cr_a_a;
                        jSONObject2 = jSONObject.getJSONObject(str10);
                        strArrSplit = str7.split(";");
                        if (strArrSplit != null) {
                            while (i2 < r8) {
                                if (jSONObject2.has(str15)) {
                                    cr_a.w.putOpt(str15, jSONObject2.get(str15));
                                }
                            }
                        }
                        str11 = str4;
                        if (db.a(jSONObject2, str11)) {
                            cr$a.a(cr_a, a(jSONObject2.getJSONObject(str11).optString("able"), false));
                        }
                        str12 = str3;
                        if (db.a(jSONObject2, str12)) {
                            jSONObject3 = jSONObject2.getJSONObject(str12);
                            cr_a_a.a = a(jSONObject3.getString("able"), false);
                            str13 = str2;
                            if (jSONObject3.has(str13)) {
                                cr_a_a.c = jSONObject3.getJSONObject(str13);
                            }
                        }
                        if (db.a(jSONObject2, "001")) {
                            JSONObject jSONObject11111111116 = jSONObject2.getJSONObject("001");
                            cr$a$d cr_a_d18 = new cr$a$d();
                            a(jSONObject11111111116, cr_a_d18);
                            cr_a.y = cr_a_d18;
                        }
                        if (db.a(jSONObject2, "002")) {
                            JSONObject jSONObject11111111117 = jSONObject2.getJSONObject("002");
                            cr$a$c cr_a_c1115 = new cr$a$c();
                            a(jSONObject11111111117, cr_a_c1115);
                            cr_a.A = cr_a_c1115;
                        }
                        if (db.a(jSONObject2, "14S")) {
                            JSONObject jSONObject11111111118 = jSONObject2.getJSONObject("14S");
                            cr$a$c cr_a_c1116 = new cr$a$c();
                            a(jSONObject11111111118, cr_a_c1116);
                            cr_a.B = cr_a_c1116;
                        }
                        a(cr_a, jSONObject2);
                        if (db.a(jSONObject2, "14Z")) {
                            JSONObject jSONObject11111111119 = jSONObject2.getJSONObject("14Z");
                            cr$a$f cr_a_f18 = new cr$a$f();
                            a(jSONObject11111111119, cr_a_f18);
                            cr_a.G = cr_a_f18;
                        }
                        if (db.a(jSONObject2, "151")) {
                            JSONObject jSONObject111111111110 = jSONObject2.getJSONObject("151");
                            cr$a$e cr_a_e18 = new cr$a$e();
                            a(jSONObject111111111110, cr_a_e18);
                            cr_a.z = cr_a_e18;
                        }
                        a(cr_a, jSONObject2);
                        if (db.a(jSONObject2, "14N")) {
                            JSONObject jSONObject111111111111 = jSONObject2.getJSONObject("14N");
                            cr_a_b = new cr$a$b();
                            cr_a_b.a = a(jSONObject111111111111.optString("able"), false);
                            cr_a_b.b = jSONObject111111111111.optString("url");
                            cr_a_b.c = jSONObject111111111111.optString("md5");
                            if (cr_a_b.a) {
                                daVarA = dj.a();
                                if (daVarA != null) {
                                    ea eaVar18 = new ea(cr_a_b.b, cr_a_b.c, "", cr$a.a(cr_a));
                                    eaVar18.a(z);
                                    new dz(context, eaVar18, daVarA).a();
                                }
                            } else {
                                ef.a(context, "aiu");
                            }
                        }
                        a(context, jSONObject2);
                    }
                }
            }
        }
        return cr_a;
    }

    public static cr$a a(Context context, da daVar, String str, Map<String, String> map) {
        return a(context, daVar, str, map, false);
    }

    public static boolean a(String str, boolean z) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = URLDecoder.decode(str).split("/");
                return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    private static void a(Context context, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("15K");
            boolean zA = a(jSONObject2.optString("isTargetAble"), false);
            if (!a(jSONObject2.optString("able"), false)) {
                cw.a().b(context);
            } else {
                cw.a().a(context, zA);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String a(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null || !jSONObject.has(str) || jSONObject.getString(str).equals("[]")) {
            return "";
        }
        return jSONObject.optString(str);
    }

    private static void a(JSONObject jSONObject, cr$a$b cr_a_b) {
        if (cr_a_b != null) {
            try {
                String strA = a(jSONObject, "m");
                String strA2 = a(jSONObject, "u");
                String strA3 = a(jSONObject, "v");
                String strA4 = a(jSONObject, "able");
                String strA5 = a(jSONObject, "on");
                cr_a_b.c = strA;
                cr_a_b.b = strA2;
                cr_a_b.d = strA3;
                cr_a_b.a = a(strA4, false);
                cr_a_b.e = a(strA5, true);
            } catch (Throwable th) {
                dl.a(th, "at", "pe");
            }
        }
    }

    private static void a(JSONObject jSONObject, cr$a$f cr_a_f) {
        if (cr_a_f != null) {
            try {
                String strA = a(jSONObject, "md5");
                String strA2 = a(jSONObject, "md5info");
                String strA3 = a(jSONObject, "url");
                String strA4 = a(jSONObject, "able");
                String strA5 = a(jSONObject, "on");
                String strA6 = a(jSONObject, "mobileable");
                cr_a_f.e = strA;
                cr_a_f.f = strA2;
                cr_a_f.d = strA3;
                cr_a_f.a = a(strA4, false);
                cr_a_f.b = a(strA5, false);
                cr_a_f.c = a(strA6, false);
            } catch (Throwable th) {
                dl.a(th, "at", "pes");
            }
        }
    }

    private static void a(JSONObject jSONObject, cr$a$c cr_a_c) {
        if (jSONObject != null) {
            try {
                String strA = a(jSONObject, "md5");
                String strA2 = a(jSONObject, "url");
                cr_a_c.b = strA;
                cr_a_c.a = strA2;
            } catch (Throwable th) {
                dl.a(th, "at", "psc");
            }
        }
    }

    private static void a(JSONObject jSONObject, cr$a$d cr_a_d) {
        if (jSONObject != null) {
            try {
                String strA = a(jSONObject, "md5");
                String strA2 = a(jSONObject, "url");
                String strA3 = a(jSONObject, "sdkversion");
                if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strA2) && !TextUtils.isEmpty(strA3)) {
                    cr_a_d.a = strA2;
                    cr_a_d.b = strA;
                    cr_a_d.c = strA3;
                }
            } catch (Throwable th) {
                dl.a(th, "at", "psu");
            }
        }
    }

    private static void a(JSONObject jSONObject, cr$a$e cr_a_e) {
        if (cr_a_e == null || jSONObject == null) {
            return;
        }
        cr_a_e.a = a(jSONObject.optString("able"), false);
    }

    private static void a(cr$a cr_a, JSONObject jSONObject) {
        try {
            if (db.a(jSONObject, "11B")) {
                cr_a.h = jSONObject.getJSONObject("11B");
            }
            if (db.a(jSONObject, "11C")) {
                cr_a.k = jSONObject.getJSONObject("11C");
            }
            if (db.a(jSONObject, "11I")) {
                cr_a.l = jSONObject.getJSONObject("11I");
            }
            if (db.a(jSONObject, "11H")) {
                cr_a.m = jSONObject.getJSONObject("11H");
            }
            if (db.a(jSONObject, "11E")) {
                cr_a.n = jSONObject.getJSONObject("11E");
            }
            if (db.a(jSONObject, "11F")) {
                cr_a.o = jSONObject.getJSONObject("11F");
            }
            if (db.a(jSONObject, "13A")) {
                cr_a.q = jSONObject.getJSONObject("13A");
            }
            if (db.a(jSONObject, "13J")) {
                cr_a.i = jSONObject.getJSONObject("13J");
            }
            if (db.a(jSONObject, "11G")) {
                cr_a.p = jSONObject.getJSONObject("11G");
            }
            if (db.a(jSONObject, "006")) {
                cr_a.r = jSONObject.getJSONObject("006");
            }
            if (db.a(jSONObject, "010")) {
                cr_a.s = jSONObject.getJSONObject("010");
            }
            if (db.a(jSONObject, "11Z")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("11Z");
                cr$a$b cr_a_b = new cr$a$b();
                a(jSONObject2, cr_a_b);
                cr_a.C = cr_a_b;
            }
            if (db.a(jSONObject, "135")) {
                cr_a.j = jSONObject.getJSONObject("135");
            }
            if (db.a(jSONObject, "13S")) {
                cr_a.g = jSONObject.getJSONObject("13S");
            }
            if (db.a(jSONObject, "121")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("121");
                cr$a$b cr_a_b2 = new cr$a$b();
                a(jSONObject3, cr_a_b2);
                cr_a.D = cr_a_b2;
            }
            if (db.a(jSONObject, "122")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("122");
                cr$a$b cr_a_b3 = new cr$a$b();
                a(jSONObject4, cr_a_b3);
                cr_a.E = cr_a_b3;
            }
            if (db.a(jSONObject, "123")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("123");
                cr$a$b cr_a_b4 = new cr$a$b();
                a(jSONObject5, cr_a_b4);
                cr_a.F = cr_a_b4;
            }
            if (db.a(jSONObject, "011")) {
                cr_a.c = jSONObject.getJSONObject("011");
            }
            if (db.a(jSONObject, "012")) {
                cr_a.d = jSONObject.getJSONObject("012");
            }
            if (db.a(jSONObject, "013")) {
                cr_a.e = jSONObject.getJSONObject("013");
            }
            if (db.a(jSONObject, "014")) {
                cr_a.f = jSONObject.getJSONObject("014");
            }
            if (db.a(jSONObject, "145")) {
                cr_a.t = jSONObject.getJSONObject("145");
            }
            if (db.a(jSONObject, "14B")) {
                cr_a.u = jSONObject.getJSONObject("14B");
            }
            if (db.a(jSONObject, "14D")) {
                cr_a.v = jSONObject.getJSONObject("14D");
            }
        } catch (Throwable th) {
            Cdo.c(th, "at", "pe");
        }
    }
}
