package z60;

import android.content.Context;
import android.graphics.Typeface;
import com.huawei.hms.mlsdk.common.internal.client.event.Vv.fTxWeNWwRqg;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilderFactory;
import oa.w9;
import org.scilab.forge.jlatexmath.FontAlreadyLoadedException;
import org.scilab.forge.jlatexmath.ResourceParseException;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DocumentBuilderFactory f47696d = DocumentBuilderFactory.newInstance();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ArrayList f47697e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f47698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f47699g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f47700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Element f47701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f47702c;

    static {
        HashMap map = new HashMap();
        f47698f = map;
        HashMap map2 = new HashMap();
        f47699g = map2;
        k2.a.d0(0, map, "numbers", 1, "capitals");
        map.put("small", 2);
        map.put("unicode", 3);
        map2.put("Kern", new s(1));
        map2.put("Lig", new s(2));
        map2.put("NextLarger", new s(3));
        map2.put("Extension", new s(0));
    }

    public static w6.c a(String str) {
        Context context = w9.f32436a;
        if (context == null) {
            throw new NullPointerException("Please call `#init(Context)` method to initialize jLatexMath");
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "org/scilab/forge/jlatexmath/" + str);
        HashMap map = d2.f47487d;
        return new w6.c(typefaceCreateFromAsset, 0, 100.0f);
    }

    public static String b(String str, Element element) {
        String attribute = element.getAttribute(str);
        if (attribute.equals("")) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, null);
        }
        return attribute;
    }

    public static float c(String str, Element element) {
        try {
            return (float) Double.parseDouble(b(str, element));
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, "has an invalid real value!");
        }
    }

    public static int d(String str, Element element) {
        try {
            return Integer.parseInt(b(str, element));
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, "has an invalid integer value!");
        }
    }

    public static float e(String str, Element element) {
        String attribute = element.getAttribute(str);
        if (attribute.equals("")) {
            return 0.0f;
        }
        try {
            return (float) Double.parseDouble(attribute);
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, "has an invalid float value!");
        }
    }

    public static int f(String str, Element element, int i11) {
        String attribute = element.getAttribute(str);
        if (attribute.equals("")) {
            return i11;
        }
        try {
            return Integer.parseInt(attribute);
        } catch (NumberFormatException unused) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", element.getTagName(), str, "has an invalid integer value!");
        }
    }

    public final b0[] g(b0[] b0VarArr) {
        Element element = (Element) this.f47701b.getElementsByTagName("FontDescriptions").item(0);
        if (element != null) {
            NodeList elementsByTagName = element.getElementsByTagName("Metrics");
            for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
                String strB = b("include", (Element) elementsByTagName.item(i11));
                b0VarArr = this.f47702c == null ? h(b0VarArr, w9.a(strB), strB) : h(b0VarArr, w9.a(strB), strB);
            }
        }
        return b0VarArr;
    }

    public final HashMap i() {
        String strB;
        HashMap map = new HashMap();
        Element element = (Element) this.f47701b.getElementsByTagName("SymbolMappings").item(0);
        if (element == null) {
            throw new XMLResourceParseException("SymbolMappings", 0);
        }
        NodeList elementsByTagName = element.getElementsByTagName("Mapping");
        for (int i11 = 0; i11 < elementsByTagName.getLength(); i11++) {
            String strB2 = b("include", (Element) elementsByTagName.item(i11));
            try {
                Object obj = this.f47702c;
                DocumentBuilderFactory documentBuilderFactory = f47696d;
                NodeList elementsByTagName2 = (obj == null ? documentBuilderFactory.newDocumentBuilder().parse(w9.a(strB2)).getDocumentElement() : documentBuilderFactory.newDocumentBuilder().parse(w9.a(strB2)).getDocumentElement()).getElementsByTagName("SymbolMapping");
                for (int i12 = 0; i12 < elementsByTagName2.getLength(); i12++) {
                    Element element2 = (Element) elementsByTagName2.item(i12);
                    String strB3 = b(DiagnosticsEntry.NAME_KEY, element2);
                    int iD = d("ch", element2);
                    String strB4 = b("fontId", element2);
                    try {
                        strB = b("boldId", element2);
                    } catch (ResourceParseException unused) {
                        strB = null;
                    }
                    ArrayList arrayList = f47697e;
                    if (strB == null) {
                        int iIndexOf = arrayList.indexOf(strB4);
                        map.put(strB3, new m(iIndexOf, iIndexOf, (char) iD));
                    } else {
                        map.put(strB3, new m(arrayList.indexOf(strB4), arrayList.indexOf(strB), (char) iD));
                    }
                }
            } catch (Exception unused2) {
                throw new XMLResourceParseException(df.f.l("Cannot find the file ", strB2, "!"));
            }
        }
        return map;
    }

    public final b0[] h(b0[] b0VarArr, InputStream inputStream, String str) {
        String strB;
        String strB2;
        String strB3;
        String strB4;
        String strB5;
        b0 b0Var;
        int i11;
        NodeList elementsByTagName;
        int i12;
        String strB6;
        int i13;
        char c8;
        int i14;
        if (inputStream == null) {
            return b0VarArr;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(b0VarArr));
        try {
            Element documentElement = f47696d.newDocumentBuilder().parse(inputStream).getDocumentElement();
            String str2 = DiagnosticsEntry.NAME_KEY;
            String strB7 = b(DiagnosticsEntry.NAME_KEY, documentElement);
            String strB8 = b(DiagnosticsEntry.ID_KEY, documentElement);
            ArrayList arrayList2 = f47697e;
            if (arrayList2.indexOf(strB8) >= 0) {
                throw new FontAlreadyLoadedException(df.f.l("Font ", strB8, " is already loaded !"));
            }
            arrayList2.add(strB8);
            float fC = c("space", documentElement);
            float fC2 = c("xHeight", documentElement);
            float fC3 = c("quad", documentElement);
            int iF = f("skewChar", documentElement, -1);
            int iF2 = f("unicode", documentElement, 0);
            try {
                strB = b("boldVersion", documentElement);
            } catch (ResourceParseException unused) {
                strB = null;
            }
            try {
                strB2 = b("romanVersion", documentElement);
            } catch (ResourceParseException unused2) {
                strB2 = null;
            }
            try {
                try {
                    try {
                        strB3 = b("ssVersion", documentElement);
                        while (true) {
                            String str3 = "fontId";
                            if (i12 >= elementsByTagName.getLength()) {
                                int i15 = i11;
                                arrayList.add(b0Var);
                                for (int i16 = i15; i16 < arrayList.size(); i16++) {
                                    b0 b0Var2 = (b0) arrayList.get(i16);
                                    String str4 = b0Var2.f47464t;
                                    int i17 = b0Var2.f47446a;
                                    int iIndexOf = arrayList2.indexOf(str4);
                                    if (iIndexOf == -1) {
                                        iIndexOf = i17;
                                    }
                                    b0Var2.f47459o = iIndexOf;
                                    int iIndexOf2 = arrayList2.indexOf(b0Var2.f47465u);
                                    if (iIndexOf2 == -1) {
                                        iIndexOf2 = i17;
                                    }
                                    b0Var2.f47460p = iIndexOf2;
                                    int iIndexOf3 = arrayList2.indexOf(b0Var2.f47466v);
                                    if (iIndexOf3 == -1) {
                                        iIndexOf3 = i17;
                                    }
                                    b0Var2.f47461q = iIndexOf3;
                                    int iIndexOf4 = arrayList2.indexOf(b0Var2.f47467w);
                                    if (iIndexOf4 == -1) {
                                        iIndexOf4 = i17;
                                    }
                                    b0Var2.f47462r = iIndexOf4;
                                    int iIndexOf5 = arrayList2.indexOf(b0Var2.f47468x);
                                    if (iIndexOf5 != -1) {
                                        i17 = iIndexOf5;
                                    }
                                    b0Var2.f47463s = i17;
                                }
                                HashMap map = new HashMap();
                                Element element = (Element) this.f47701b.getElementsByTagName("TextStyleMappings").item(i15);
                                if (element != null) {
                                    NodeList elementsByTagName2 = element.getElementsByTagName("TextStyleMapping");
                                    int i18 = i15;
                                    while (true) {
                                        if (i18 < elementsByTagName2.getLength()) {
                                            Element element2 = (Element) elementsByTagName2.item(i18);
                                            String strB9 = b(str2, element2);
                                            try {
                                                strB6 = b("bold", element2);
                                            } catch (ResourceParseException unused3) {
                                                strB6 = null;
                                            }
                                            String str5 = fTxWeNWwRqg.OHCCikxyviIt;
                                            NodeList elementsByTagName3 = element2.getElementsByTagName(str5);
                                            NodeList nodeList = elementsByTagName2;
                                            m[] mVarArr = new m[4];
                                            String str6 = str2;
                                            int i19 = 0;
                                            while (i19 < elementsByTagName3.getLength()) {
                                                Element element3 = (Element) elementsByTagName3.item(i19);
                                                int i21 = i19;
                                                String strB10 = b(str3, element3);
                                                NodeList nodeList2 = elementsByTagName3;
                                                int iD = d("start", element3);
                                                String strB11 = b("code", element3);
                                                String str7 = str3;
                                                Object obj = f47698f.get(strB11);
                                                if (obj == null) {
                                                    throw new XMLResourceParseException("DefaultTeXFont.xml", str5, "code", df.f.l("contains an unknown \"range name\" '", strB11, "'!"));
                                                }
                                                if (strB6 == null) {
                                                    int iIntValue = ((Integer) obj).intValue();
                                                    int iIndexOf6 = arrayList2.indexOf(strB10);
                                                    mVarArr[iIntValue] = new m(iIndexOf6, iIndexOf6, (char) iD);
                                                } else {
                                                    mVarArr[((Integer) obj).intValue()] = new m(arrayList2.indexOf(strB10), arrayList2.indexOf(strB6), (char) iD);
                                                }
                                                i19 = i21 + 1;
                                                elementsByTagName3 = nodeList2;
                                                str3 = str7;
                                            }
                                            map.put(strB9, mVarArr);
                                            i18++;
                                            elementsByTagName2 = nodeList;
                                            str2 = str6;
                                        }
                                    }
                                }
                                this.f47700a = map;
                                return (b0[]) arrayList.toArray(b0VarArr);
                            }
                            Element element4 = (Element) elementsByTagName.item(i12);
                            char cD = (char) d("code", element4);
                            int i22 = i11;
                            float fE = e("width", element4);
                            float fE2 = e("height", element4);
                            float fE3 = e("depth", element4);
                            NodeList nodeList3 = elementsByTagName;
                            float fE4 = e("italic", element4);
                            float[] fArr = new float[4];
                            fArr[i22] = fE;
                            fArr[1] = fE2;
                            fArr[2] = fE3;
                            fArr[3] = fE4;
                            HashMap map2 = b0Var.f47455j;
                            float[][] fArr2 = b0Var.f47452g;
                            if (map2 == null) {
                                fArr2[cD] = fArr;
                            } else if (map2.containsKey(Character.valueOf(cD))) {
                                fArr2[((Character) map2.get(Character.valueOf(cD))).charValue()] = fArr;
                            } else {
                                char size = (char) map2.size();
                                map2.put(Character.valueOf(cD), Character.valueOf(size));
                                fArr2[size] = fArr;
                            }
                            NodeList childNodes = element4.getChildNodes();
                            int i23 = i22;
                            while (i23 < childNodes.getLength()) {
                                Node nodeItem = childNodes.item(i23);
                                NodeList nodeList4 = childNodes;
                                if (nodeItem.getNodeType() != 3) {
                                    Element element5 = (Element) nodeItem;
                                    Object obj2 = f47699g.get(element5.getTagName());
                                    if (obj2 == null) {
                                        throw new XMLResourceParseException("DefaultTeXFont.xml: a <Char>-element has an unknown child element '" + element5.getTagName() + "'!");
                                    }
                                    switch (((s) obj2).f47681a) {
                                        case 0:
                                            i13 = i23;
                                            i14 = i12;
                                            c8 = cD;
                                            int[] iArr = {f("top", element5, -1), f("mid", element5, -1), d("rep", element5), f("bot", element5, -1)};
                                            int[][] iArr2 = b0Var.f47454i;
                                            if (map2 == null) {
                                                iArr2[c8] = iArr;
                                            } else if (map2.containsKey(Character.valueOf(c8))) {
                                                iArr2[((Character) map2.get(Character.valueOf(c8))).charValue()] = iArr;
                                            } else {
                                                char size2 = (char) map2.size();
                                                map2.put(Character.valueOf(c8), Character.valueOf(size2));
                                                iArr2[size2] = iArr;
                                            }
                                            break;
                                        case 1:
                                            i13 = i23;
                                            b0Var.f47451f.put(new a0(cD, (char) d("code", element5)), new Float(c("val", element5)));
                                            break;
                                        case 2:
                                            i13 = i23;
                                            b0Var.f47450e.put(new a0(cD, (char) d("code", element5)), new Character((char) d("ligCode", element5)));
                                            break;
                                        default:
                                            String strB12 = b("fontId", element5);
                                            char cD2 = (char) d("code", element5);
                                            int iIndexOf7 = arrayList2.indexOf(strB12);
                                            m[] mVarArr2 = b0Var.f47453h;
                                            if (map2 == null) {
                                                i13 = i23;
                                                mVarArr2[cD] = new m(iIndexOf7, iIndexOf7, cD2);
                                            } else {
                                                i13 = i23;
                                                if (map2.containsKey(Character.valueOf(cD))) {
                                                    mVarArr2[((Character) map2.get(Character.valueOf(cD))).charValue()] = new m(iIndexOf7, iIndexOf7, cD2);
                                                } else {
                                                    char size3 = (char) map2.size();
                                                    map2.put(Character.valueOf(cD), Character.valueOf(size3));
                                                    mVarArr2[size3] = new m(iIndexOf7, iIndexOf7, cD2);
                                                }
                                            }
                                            break;
                                    }
                                    i23 = i13 + 1;
                                    childNodes = nodeList4;
                                    i12 = i14;
                                    cD = c8;
                                } else {
                                    i13 = i23;
                                }
                                i14 = i12;
                                c8 = cD;
                                i23 = i13 + 1;
                                childNodes = nodeList4;
                                i12 = i14;
                                cD = c8;
                            }
                            i12++;
                            i11 = i22;
                            elementsByTagName = nodeList3;
                        }
                    } catch (ResourceParseException unused4) {
                        strB3 = null;
                    }
                    strB4 = b("ttVersion", documentElement);
                } catch (ResourceParseException unused5) {
                    strB4 = null;
                }
                strB5 = b("itVersion", documentElement);
            } catch (ResourceParseException unused6) {
                strB5 = null;
            }
            i11 = 0;
            b0Var = new b0(arrayList2.indexOf(strB8), this.f47702c, str.substring(0, str.lastIndexOf(AgentHeaderCreator.AGENT_DIVIDER) + 1) + strB7, iF2, fC2, fC, fC3, strB, strB2, strB3, strB4, strB5);
            if (iF != -1) {
                b0Var.k = (char) iF;
            }
            elementsByTagName = documentElement.getElementsByTagName("Char");
            i12 = 0;
        } catch (Exception e10) {
            StringBuilder sbO = df.f.o("Cannot find the file ", str, "!");
            sbO.append(e10.toString());
            throw new XMLResourceParseException(sbO.toString());
        }
    }
}
