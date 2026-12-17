package z60;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.io.InputStream;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilderFactory;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f47541b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Element f47542a;

    public g2(InputStream inputStream, String str) {
        try {
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setIgnoringElementContentWhitespace(true);
            documentBuilderFactoryNewInstance.setIgnoringComments(true);
            this.f47542a = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(inputStream).getDocumentElement();
            HashMap map = f47541b;
            k2.a.d0(0, map, "ord", 1, "op");
            k2.a.d0(2, map, "bin", 3, "rel");
            k2.a.d0(4, map, "open", 5, "close");
            k2.a.d0(6, map, "punct", 10, "acc");
        } catch (Exception e10) {
            throw new XMLResourceParseException(str, e10);
        }
    }

    public final HashMap a() {
        HashMap map = new HashMap();
        NodeList elementsByTagName = this.f47542a.getElementsByTagName("Symbol");
        for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
            Element element = (Element) elementsByTagName.item(i11);
            String attribute = element.getAttribute(DiagnosticsEntry.NAME_KEY);
            if (attribute.equals("")) {
                throw new XMLResourceParseException("TeXSymbols.xml", element.getTagName(), DiagnosticsEntry.NAME_KEY, null);
            }
            String attribute2 = element.getAttribute("type");
            if (attribute2.equals("")) {
                throw new XMLResourceParseException("TeXSymbols.xml", element.getTagName(), "type", null);
            }
            String attribute3 = element.getAttribute("del");
            if (attribute3 != null) {
                attribute3.equals("true");
            }
            Object obj = f47541b.get(attribute2);
            if (obj == null) {
                throw new XMLResourceParseException("TeXSymbols.xml", "Symbol", "type", df.f.l("has an unknown value '", attribute2, "'!"));
            }
            map.put(attribute, new z1(attribute, ((Integer) obj).intValue()));
        }
        return map;
    }
}
