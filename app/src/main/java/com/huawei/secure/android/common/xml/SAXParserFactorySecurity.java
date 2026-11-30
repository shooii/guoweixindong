package com.huawei.secure.android.common.xml;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SAXParserFactorySecurity {
    public static SAXParserFactory getInstance() throws SAXNotRecognizedException, SAXNotSupportedException, ParserConfigurationException, NullPointerException {
        SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/namespaces", true);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/namespace-prefixes", false);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/validation", false);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/string-interning", true);
        return sAXParserFactoryNewInstance;
    }
}
