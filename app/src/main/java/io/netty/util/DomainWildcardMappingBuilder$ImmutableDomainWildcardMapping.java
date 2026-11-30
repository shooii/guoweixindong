package io.netty.util;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DomainWildcardMappingBuilder$ImmutableDomainWildcardMapping<V> implements Mapping<String, V> {
    private static final String REPR_HEADER = "ImmutableDomainWildcardMapping(default: ";
    private static final String REPR_MAP_CLOSING = ")";
    private static final String REPR_MAP_OPENING = ", map: ";
    private final V defaultValue;
    private final Map<String, V> map;

    public DomainWildcardMappingBuilder$ImmutableDomainWildcardMapping(V v, Map<String, V> map) {
        this.defaultValue = v;
        this.map = new LinkedHashMap(map);
    }

    public static String normalize(String str) {
        return DomainNameMapping.normalizeHostname(str);
    }

    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public V map2(String str) {
        V v;
        if (str != null) {
            String strNormalize = normalize(str);
            V v2 = this.map.get(strNormalize);
            if (v2 != null) {
                return v2;
            }
            int iIndexOf = strNormalize.indexOf(46);
            if (iIndexOf != -1 && (v = this.map.get(strNormalize.substring(iIndexOf))) != null) {
                return v;
            }
        }
        return this.defaultValue;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(REPR_HEADER);
        sb.append(this.defaultValue);
        sb.append(", map: {");
        for (Map$Entry<String, V> map$Entry : this.map.entrySet()) {
            String key = map$Entry.getKey();
            if (key.charAt(0) == '.') {
                key = "*".concat(key);
            }
            sb.append(key);
            sb.append('=');
            sb.append(map$Entry.getValue());
            sb.append(", ");
        }
        sb.setLength(sb.length() - 2);
        sb.append('}');
        sb.append(REPR_MAP_CLOSING);
        return sb.toString();
    }

    @Override // io.netty.util.Mapping
    public /* bridge */ /* synthetic */ Object map(String str) {
        return map2(str);
    }
}
