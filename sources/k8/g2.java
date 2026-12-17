package k8;

import org.xml.sax.Attributes;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g2 implements Attributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public XmlPullParser f25968a;

    @Override // org.xml.sax.Attributes
    public final int getIndex(String str, String str2) {
        return -1;
    }

    @Override // org.xml.sax.Attributes
    public final int getLength() {
        return this.f25968a.getAttributeCount();
    }

    @Override // org.xml.sax.Attributes
    public final String getLocalName(int i11) {
        return this.f25968a.getAttributeName(i11);
    }

    @Override // org.xml.sax.Attributes
    public final String getQName(int i11) {
        XmlPullParser xmlPullParser = this.f25968a;
        String attributeName = xmlPullParser.getAttributeName(i11);
        if (xmlPullParser.getAttributePrefix(i11) == null) {
            return attributeName;
        }
        return xmlPullParser.getAttributePrefix(i11) + ':' + attributeName;
    }

    @Override // org.xml.sax.Attributes
    public final String getType(int i11) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final String getURI(int i11) {
        return this.f25968a.getAttributeNamespace(i11);
    }

    @Override // org.xml.sax.Attributes
    public final String getValue(int i11) {
        return this.f25968a.getAttributeValue(i11);
    }

    @Override // org.xml.sax.Attributes
    public final int getIndex(String str) {
        return -1;
    }

    @Override // org.xml.sax.Attributes
    public final String getType(String str, String str2) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final String getValue(String str, String str2) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final String getType(String str) {
        return null;
    }

    @Override // org.xml.sax.Attributes
    public final String getValue(String str) {
        return null;
    }
}
