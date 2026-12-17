package z60;

import com.revenuecat.purchases.common.networking.Xf.jYGed;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilderFactory;
import oa.w9;
import org.scilab.forge.jlatexmath.SymbolMappingNotFoundException;
import org.scilab.forge.jlatexmath.TextStyleMappingNotFoundException;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements b2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f47659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f47660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f47661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static b0[] f47662j;
    public static final HashMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashMap f47663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ArrayList f47664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f47665n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f47666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f47667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f47668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f47669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f47670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f47671f;

    static {
        f47662j = new b0[0];
        ArrayList arrayList = new ArrayList();
        f47664m = arrayList;
        f47665n = new HashMap();
        InputStream inputStreamA = w9.a("DefaultTeXFont.xml");
        t tVar = new t();
        tVar.f47702c = null;
        DocumentBuilderFactory documentBuilderFactory = t.f47696d;
        documentBuilderFactory.setIgnoringElementContentWhitespace(true);
        documentBuilderFactory.setIgnoringComments(true);
        try {
            Element documentElement = documentBuilderFactory.newDocumentBuilder().parse(inputStreamA).getDocumentElement();
            tVar.f47701b = documentElement;
            arrayList.add(Character.UnicodeBlock.of('a'));
            f47662j = tVar.g(f47662j);
            HashMap map = new HashMap();
            Element element = (Element) documentElement.getElementsByTagName("Parameters").item(0);
            if (element == null) {
                throw new XMLResourceParseException("Parameters", 0);
            }
            NamedNodeMap attributes = element.getAttributes();
            for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                String name = ((Attr) attributes.item(i11)).getName();
                map.put(name, new Float(t.c(name, element)));
            }
            k = map;
            f47660h = tVar.f47700a;
            String[] strArr = new String[4];
            Element element2 = (Element) tVar.f47701b.getElementsByTagName("DefaultTextStyleMapping").item(0);
            if (element2 != null) {
                NodeList elementsByTagName = element2.getElementsByTagName("MapStyle");
                for (int i12 = 0; i12 < elementsByTagName.getLength(); i12++) {
                    Element element3 = (Element) elementsByTagName.item(i12);
                    String strB = t.b("code", element3);
                    Object obj = t.f47698f.get(strB);
                    if (obj == null) {
                        throw new XMLResourceParseException("DefaultTeXFont.xml", "MapStyle", "code", df.f.l("contains an unknown \"range name\" '", strB, "'!"));
                    }
                    String strB2 = t.b("textStyle", element3);
                    if (tVar.f47700a.get(strB2) == null) {
                        throw new XMLResourceParseException("DefaultTeXFont.xml", "MapStyle", "textStyle", df.f.l("contains an unknown text style '", strB2, "'!"));
                    }
                    m[] mVarArr = (m[]) tVar.f47700a.get(strB2);
                    int iIntValue = ((Integer) obj).intValue();
                    if (mVarArr[iIntValue] == null) {
                        throw new XMLResourceParseException(n2.q.j("DefaultTeXFont.xml: the default text style mapping '", strB2, "' for the range '", strB, "' contains no mapping for that range!"));
                    }
                    strArr[iIntValue] = strB2;
                }
            }
            f47659g = strArr;
            f47661i = tVar.i();
            HashMap map2 = new HashMap();
            Element element4 = (Element) tVar.f47701b.getElementsByTagName("GeneralSettings").item(0);
            if (element4 == null) {
                throw new XMLResourceParseException("GeneralSettings", 0);
            }
            ArrayList arrayList2 = t.f47697e;
            map2.put("mufontid", Integer.valueOf(arrayList2.indexOf(t.b("mufontid", element4))));
            map2.put("spacefontid", Integer.valueOf(arrayList2.indexOf(t.b("spacefontid", element4))));
            map2.put("scriptfactor", Float.valueOf(t.c("scriptfactor", element4)));
            map2.put("scriptscriptfactor", Float.valueOf(t.c("scriptscriptfactor", element4)));
            f47663l = map2;
            map2.put("textfactor", 1);
            int iIntValue2 = ((Number) map2.get("mufontid")).intValue();
            if (iIntValue2 >= 0) {
                b0[] b0VarArr = f47662j;
                if (iIntValue2 < b0VarArr.length && b0VarArr[iIntValue2] != null) {
                    return;
                }
            }
            throw new XMLResourceParseException("DefaultTeXFont.xml", "GeneralSettings", "mufontid", "contains an unknown font id!");
        } catch (Exception e10) {
            throw new XMLResourceParseException("DefaultTeXFont.xml", e10);
        }
    }

    public r(float f10) {
        this.f47666a = false;
        this.f47667b = false;
        this.f47668c = false;
        this.f47669d = false;
        this.f47670e = false;
        this.f47671f = f10;
    }

    public static void a(Object obj, Character.UnicodeBlock[] unicodeBlockArr, String str) {
        ArrayList arrayList;
        boolean z5 = false;
        int i11 = 0;
        while (true) {
            arrayList = f47664m;
            if (z5 || i11 >= unicodeBlockArr.length) {
                break;
            }
            z5 = arrayList.contains(unicodeBlockArr[i11]) || z5;
            i11++;
        }
        if (z5) {
            return;
        }
        f2.f47523n = true;
        InputStream inputStreamA = w9.a(str);
        t tVar = new t();
        tVar.f47702c = obj;
        DocumentBuilderFactory documentBuilderFactory = t.f47696d;
        documentBuilderFactory.setIgnoringElementContentWhitespace(true);
        documentBuilderFactory.setIgnoringComments(true);
        try {
            Element documentElement = documentBuilderFactory.newDocumentBuilder().parse(inputStreamA).getDocumentElement();
            tVar.f47701b = documentElement;
            f47662j = tVar.g(f47662j);
            Element element = (Element) documentElement.getElementsByTagName("TeXSymbols").item(0);
            if (element != null) {
                String strB = t.b("include", element);
                InputStream inputStreamA2 = w9.a(strB);
                HashMap map = z1.f47756h;
                z1.f47756h.putAll(new g2(inputStreamA2, strB).a());
            }
            Element element2 = (Element) documentElement.getElementsByTagName(jYGed.tLbQzyswOD).item(0);
            if (element2 != null) {
                String strB2 = t.b("include", element2);
                InputStream inputStreamA3 = w9.a(strB2);
                HashMap map2 = d2.f47487d;
                sd.d dVar = new sd.d(inputStreamA3, strB2);
                String[] strArr = d2.f47489f;
                String[] strArr2 = d2.f47490g;
                dVar.s(strArr, strArr2);
                dVar.t(d2.f47491h, strArr2);
            }
            f47660h.putAll(tVar.f47700a);
            f47661i.putAll(tVar.i());
            for (Character.UnicodeBlock unicodeBlock : unicodeBlockArr) {
                arrayList.add(unicodeBlock);
            }
            f2.f47523n = false;
        } catch (Exception e10) {
            throw new XMLResourceParseException(str, e10);
        }
    }

    public static t0 i(m mVar, float f10) {
        b0 b0Var = f47662j[mVar.f47603b];
        char c8 = mVar.f47602a;
        float[][] fArr = b0Var.f47452g;
        HashMap map = b0Var.f47455j;
        float[] fArr2 = map == null ? fArr[c8] : fArr[((Character) map.get(Character.valueOf(c8))).charValue()];
        float f11 = fArr2[0];
        float f12 = fArr2[1];
        float f13 = fArr2[2];
        float f14 = fArr2[3];
        HashMap map2 = d2.f47487d;
        return new t0(f11, f12, f13, f14, f10 * 1.0f, f10);
    }

    public static float l(String str) {
        Object obj = k.get(str);
        if (obj == null) {
            return 0.0f;
        }
        return ((Float) obj).floatValue();
    }

    public static float m(int i11) {
        if (i11 < 2) {
            return 1.0f;
        }
        HashMap map = f47663l;
        if (i11 < 4) {
            return ((Number) map.get("textfactor")).floatValue();
        }
        return i11 < 6 ? ((Number) map.get("scriptfactor")).floatValue() : ((Number) map.get("scriptscriptfactor")).floatValue();
    }

    public final r b() {
        return new r(this.f47671f, this.f47666a, this.f47667b, this.f47668c, this.f47669d, this.f47670e);
    }

    public final float c(int i11) {
        float fM = m(i11) * l("axisheight");
        HashMap map = d2.f47487d;
        return fM * 1.0f;
    }

    public final j d(int i11, String str) {
        Object obj = f47661i.get(str);
        if (obj != null) {
            return f((m) obj, i11);
        }
        throw new SymbolMappingNotFoundException(df.f.l("No mapping found for the symbol '", str, "'! Insert a <SymbolMapping>-element in 'DefaultTeXFont.xml'."));
    }

    public final j e(String str, int i11, char c8) {
        char c11;
        int i12;
        Object obj = f47660h.get(str);
        if (obj == null) {
            throw new TextStyleMappingNotFoundException(df.f.l("No mapping found for the text style '", str, "'! Insert a <TextStyleMapping>-element in 'DefaultTeXFont.xml'."));
        }
        m[] mVarArr = (m[]) obj;
        if (c8 >= '0' && c8 <= '9') {
            i12 = c8 - '0';
            c11 = 0;
        } else if (c8 >= 'a' && c8 <= 'z') {
            i12 = c8 - 'a';
            c11 = 2;
        } else if (c8 < 'A' || c8 > 'Z') {
            c11 = 3;
            i12 = c8;
        } else {
            i12 = c8 - 'A';
            c11 = 1;
        }
        m mVar = mVarArr[c11];
        if (mVar == null) {
            return g(c8, i11);
        }
        char c12 = (char) (mVar.f47602a + i12);
        int i13 = mVar.f47603b;
        return f(new m(i13, i13, c12), i11);
    }

    public final j f(m mVar, int i11) {
        float fM = m(i11);
        boolean z5 = this.f47666a;
        int i12 = z5 ? mVar.f47604c : mVar.f47603b;
        b0[] b0VarArr = f47662j;
        b0 b0Var = b0VarArr[i12];
        if (z5 && mVar.f47603b == mVar.f47604c) {
            i12 = b0Var.f47459o;
            b0Var = b0VarArr[i12];
            mVar = new m(i12, i11, mVar.f47602a);
        }
        if (this.f47667b) {
            i12 = b0Var.f47460p;
            b0Var = b0VarArr[i12];
            mVar = new m(i12, i11, mVar.f47602a);
        }
        if (this.f47668c) {
            i12 = b0Var.f47461q;
            b0Var = b0VarArr[i12];
            mVar = new m(i12, i11, mVar.f47602a);
        }
        if (this.f47669d) {
            i12 = b0Var.f47462r;
            b0Var = b0VarArr[i12];
            mVar = new m(i12, i11, mVar.f47602a);
        }
        if (this.f47670e) {
            i12 = b0Var.f47463s;
            b0Var = b0VarArr[i12];
            mVar = new m(i12, i11, mVar.f47602a);
        }
        return new j(mVar.f47602a, b0Var.a(), i12, i(mVar, 1.0f * fM));
    }

    public final j g(char c8, int i11) {
        String[] strArr = f47659g;
        if (c8 < '0' || c8 > '9') {
            return (c8 < 'a' || c8 > 'z') ? e(strArr[1], i11, c8) : e(strArr[2], i11, c8);
        }
        return e(strArr[0], i11, c8);
    }

    public final float h(int i11) {
        float fM = m(i11) * l("defaultrulethickness");
        HashMap map = d2.f47487d;
        return fM * 1.0f;
    }

    public final int j() {
        return ((Number) f47663l.get("mufontid")).intValue();
    }

    public final j k(j jVar, int i11) {
        b0 b0Var = f47662j[jVar.f47566d];
        char c8 = jVar.f47563a;
        m[] mVarArr = b0Var.f47453h;
        HashMap map = b0Var.f47455j;
        m mVar = map == null ? mVarArr[c8] : mVarArr[((Character) map.get(Character.valueOf(c8))).charValue()];
        return new j(mVar.f47602a, f47662j[mVar.f47603b].a(), mVar.f47603b, i(mVar, m(i11)));
    }

    public final float n(int i11) {
        float fM = m(i11) * l("subdrop");
        HashMap map = d2.f47487d;
        return fM * 1.0f;
    }

    public final float o(int i11) {
        float fM = m(i11) * l("supdrop");
        HashMap map = d2.f47487d;
        return fM * 1.0f;
    }

    public final float p(int i11, int i12) {
        b0 b0Var = f47662j[i12];
        float fM = m(i11);
        HashMap map = d2.f47487d;
        return b0Var.f47456l * fM * 1.0f;
    }

    public final boolean q(j jVar) {
        b0 b0Var = f47662j[jVar.f47566d];
        char c8 = jVar.f47563a;
        m[] mVarArr = b0Var.f47453h;
        HashMap map = b0Var.f47455j;
        return (map == null ? mVarArr[c8] : mVarArr[((Character) map.get(Character.valueOf(c8))).charValue()]) != null;
    }

    public r(float f10, boolean z5, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f47671f = f10;
        this.f47666a = z5;
        this.f47667b = z11;
        this.f47668c = z12;
        this.f47669d = z13;
        this.f47670e = z14;
    }
}
