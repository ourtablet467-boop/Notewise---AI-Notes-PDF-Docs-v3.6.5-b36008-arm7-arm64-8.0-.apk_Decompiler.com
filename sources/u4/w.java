package u4;

import android.net.Uri;
import android.os.Bundle;
import c3.lLkm.QMGcFKCmWznq;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import na.ac;
import na.ag;
import na.ge;
import na.rc;
import x20.WOEw.iMNzeJvskFp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final k50.i f40946q = new k50.i("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final k50.i f40947r = new k50.i("\\{(.+?)\\}");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final k50.i f40948s = new k50.i("http[s]?://");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k50.i f40949t = new k50.i(".*");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k50.i f40950u = new k50.i("([^/]*?|)");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final k50.i f40951v = new k50.i("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f40955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f40956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o40.l f40957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o40.l f40958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f40959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f40960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f40961j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f40962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o40.l f40963m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f40964n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o40.l f40965o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f40966p;

    public static void a(String str, ArrayList arrayList, StringBuilder sb2) {
        int i11 = 0;
        for (ko.b0 b0VarA = k50.i.a(f40947r, str); b0VarA != null; b0VarA = b0VarA.s()) {
            k50.f fVarB = ((k50.h) b0VarA.f26542d).b(1);
            Intrinsics.checkNotNull(fVarB);
            arrayList.add(fVarB.f25840a);
            if (b0VarA.m().f22034b > i11) {
                String literal = str.substring(i11, b0VarA.m().f22034b);
                Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                Intrinsics.checkNotNullParameter(literal, "literal");
                String strQuote = Pattern.quote(literal);
                Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                sb2.append(strQuote);
            }
            String strPattern = f40950u.f25845b.pattern();
            Intrinsics.checkNotNullExpressionValue(strPattern, "pattern(...)");
            sb2.append(strPattern);
            i11 = b0VarA.m().f22035c + 1;
        }
        if (i11 < str.length()) {
            String literal2 = str.substring(i11);
            Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
            Intrinsics.checkNotNullParameter(literal2, "literal");
            String strQuote2 = Pattern.quote(literal2);
            Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
            sb2.append(strQuote2);
        }
    }

    public static void e(Bundle source, String key, String value, i iVar) {
        if (iVar == null) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            source.putString(key, value);
            return;
        }
        p0 p0Var = iVar.f40867a;
        Intrinsics.checkNotNullParameter(source, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        Intrinsics.checkNotNullParameter(source, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        p0Var.e(key, source, p0Var.d(value));
    }

    public static boolean f(Bundle source, String key, String str, i iVar) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!source.containsKey(key)) {
            return true;
        }
        if (iVar == null) {
            return false;
        }
        p0 p0Var = iVar.f40867a;
        Object objA = p0Var.a(source, key);
        Intrinsics.checkNotNullParameter(source, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(p0Var, "<this>");
        Intrinsics.checkNotNullParameter(source, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!source.containsKey(key)) {
            throw new IllegalArgumentException("There is no previous value in this savedState.");
        }
        p0Var.e(key, source, p0Var.c(objA, str));
        return false;
    }

    public static String g(String str) {
        if (k50.r.f(str, "\\Q", false) && k50.r.f(str, "\\E", false)) {
            return k50.r.D(str, ".*", "\\E.*\\Q");
        }
        return k50.r.f(str, "\\.\\*", false) ? k50.r.D(str, "\\.\\*", ".*") : str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o40.e] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, o40.e] */
    public final ArrayList b() {
        Collection collectionValues = ((Map) this.f40959h.getValue()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            p40.n.l(((v) it.next()).f40942b, arrayList);
        }
        return p40.p.H((List) this.k.getValue(), p40.p.H(arrayList, this.f40955d));
    }

    public final boolean c(ko.b0 b0Var, Bundle bundle, Map map) {
        String s4;
        ArrayList arrayList = this.f40955d;
        ArrayList arrayList2 = new ArrayList(p40.m.e(arrayList, 10));
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            int i13 = i11 + 1;
            String strDecode = null;
            if (i11 < 0) {
                p40.m.k();
                throw null;
            }
            String str = (String) obj;
            k50.f fVarB = ((k50.h) b0Var.f26542d).b(i13);
            if (fVarB != null && (s4 = fVarB.f25840a) != null) {
                Intrinsics.checkNotNullParameter(s4, "s");
                strDecode = Uri.decode(s4);
                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                e(bundle, str, strDecode, (i) map.get(str));
                arrayList2.add(o40.w.f31517a);
                i11 = i13;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof w)) {
            w wVar = (w) obj;
            if (Intrinsics.areEqual(this.f40952a, wVar.f40952a) && Intrinsics.areEqual(this.f40953b, wVar.f40953b) && Intrinsics.areEqual(this.f40954c, wVar.f40954c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f40952a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f40953b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f40954c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, o40.e] */
    public final boolean d(Uri uri, Bundle source, Map map) {
        ko.b0 b0Var;
        ?? r13;
        Object objValueOf;
        Object obj;
        String query;
        w wVar = this;
        for (Map.Entry entry : ((Map) wVar.f40959h.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            v vVar = (v) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (wVar.f40960i && (query = uri.getQuery()) != null && !Intrinsics.areEqual(query, uri.toString())) {
                queryParameters = ge.c(query);
            }
            o40.w wVar2 = o40.w.f31517a;
            p40.a0.a();
            boolean z5 = false;
            Bundle from = ag.a((o40.h[]) Arrays.copyOf(new o40.h[0], 0));
            Intrinsics.checkNotNullParameter(from, "source");
            ArrayList arrayList = vVar.f40942b;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayList.get(i11);
                i11++;
                String str2 = (String) obj2;
                boolean z11 = z5;
                i iVar = (i) map.get(str2);
                p0 p0Var = iVar != null ? iVar.f40867a : null;
                if ((p0Var instanceof e) && !iVar.f40869c) {
                    e eVar = (e) p0Var;
                    switch (eVar.f40841r) {
                        case 0:
                            obj = new boolean[0];
                            break;
                        case 1:
                        case 3:
                        case 5:
                        case 7:
                        default:
                            obj = p40.s.f34277b;
                            break;
                        case 2:
                            obj = new float[0];
                            break;
                        case 4:
                            obj = new int[0];
                            break;
                        case 6:
                            obj = new long[0];
                            break;
                        case 8:
                            obj = new String[0];
                            break;
                    }
                    eVar.e(str2, from, obj);
                }
                z5 = z11;
            }
            boolean z12 = z5;
            Iterator it = queryParameters.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                String pattern = vVar.f40941a;
                if (pattern != null) {
                    Intrinsics.checkNotNullParameter(pattern, "pattern");
                    Pattern nativePattern = Pattern.compile(pattern);
                    Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
                    Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
                    Intrinsics.checkNotNullParameter(str3, iMNzeJvskFp.tlfXVkRsSWO);
                    Matcher matcher = nativePattern.matcher(str3);
                    Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                    if (matcher.matches()) {
                        b0Var = new ko.b0(matcher, str3);
                    } else {
                        b0Var = null;
                    }
                } else {
                    b0Var = null;
                }
                if (b0Var == null) {
                    return z12;
                }
                ArrayList arrayList2 = vVar.f40942b;
                ArrayList arrayList3 = new ArrayList(p40.m.e(arrayList2, 10));
                int size2 = arrayList2.size();
                boolean z13 = z12;
                int i12 = z13 ? 1 : 0;
                while (i12 < size2) {
                    Object obj3 = arrayList2.get(i12);
                    i12++;
                    int i13 = r13 + 1;
                    if (r13 < 0) {
                        r13 = z13;
                        p40.m.k();
                        throw null;
                    }
                    String str4 = (String) obj3;
                    Iterator it2 = it;
                    k50.f fVarB = ((k50.h) b0Var.f26542d).b(i13);
                    String str5 = fVarB != null ? fVarB.f25840a : null;
                    if (str5 == null) {
                        r13 = z13;
                        r13 = z13;
                        str5 = "";
                    }
                    r13 = z13;
                    r13 = z13;
                    i iVar2 = (i) map.get(str4);
                    try {
                        Intrinsics.checkNotNullParameter(from, "source");
                        if (ac.a(from, str4)) {
                            objValueOf = Boolean.valueOf(f(from, str4, str5, iVar2));
                        } else {
                            e(from, str4, str5, iVar2);
                            objValueOf = wVar2;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    arrayList3.add(objValueOf);
                    map = map;
                    r13 = i13;
                    it = it2;
                }
                r13 = z13;
                map = map;
            }
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(from, "from");
            source.putAll(from);
            wVar = this;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00ef  */
    public w(String str, String str2, String mimeType) {
        List listC;
        List listM;
        boolean z5;
        this.f40952a = str;
        this.f40953b = str2;
        this.f40954c = mimeType;
        ArrayList arrayList = new ArrayList();
        this.f40955d = arrayList;
        final int i11 = 0;
        this.f40957f = rc.b(new Function0(this) { // from class: u4.s

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f40931c;

            {
                this.f40931c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [k50.h] */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v8, types: [int] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i12 = i11;
                ?? r11 = 1;
                int i13 = 0;
                w wVar = this.f40931c;
                switch (i12) {
                    case 0:
                        String str3 = wVar.f40956e;
                        if (str3 == null) {
                            return null;
                        }
                        k50.j jVar = k50.j.IGNORE_CASE;
                        return new k50.i(str3, 0);
                    case 1:
                        String str4 = wVar.f40952a;
                        return Boolean.valueOf(str4 != null && w.f40951v.d(str4));
                    case 2:
                        String uriString = wVar.f40952a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) wVar.f40958g.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(uriString);
                            Intrinsics.checkNotNullParameter(uriString, "uriString");
                            Uri uri = Uri.parse(uriString);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            Iterator<String> it = uri.getQueryParameterNames().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                StringBuilder sb2 = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(next);
                                if (queryParameters.size() > r11) {
                                    throw new IllegalArgumentException(n2.q.j("Query parameter ", next, " must only be present once in ", uriString, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                                }
                                String str5 = (String) p40.p.y(queryParameters);
                                if (str5 == null) {
                                    wVar.f40960i = r11;
                                    str5 = next;
                                }
                                ko.b0 b0VarA = k50.i.a(w.f40947r, str5);
                                v vVar = new v();
                                int i14 = i13;
                                ?? r12 = r11;
                                while (b0VarA != null) {
                                    k50.f fVarB = ((k50.h) b0VarA.f26542d).b(r12);
                                    Intrinsics.checkNotNull(fVarB);
                                    String name = fVarB.f25840a;
                                    ?? r16 = r12;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    vVar.f40942b.add(name);
                                    if (b0VarA.m().f22034b > i14) {
                                        String literal = str5.substring(i14, b0VarA.m().f22034b);
                                        Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                                        Intrinsics.checkNotNullParameter(literal, "literal");
                                        String strQuote = Pattern.quote(literal);
                                        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                                        sb2.append(strQuote);
                                    }
                                    sb2.append("([\\s\\S]+?)?");
                                    i14 = b0VarA.m().f22035c + 1;
                                    b0VarA = b0VarA.s();
                                    r12 = r16 == true ? 1 : 0;
                                }
                                ?? r17 = r12;
                                if (i14 < str5.length()) {
                                    String literal2 = str5.substring(i14);
                                    Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
                                    Intrinsics.checkNotNullParameter(literal2, "literal");
                                    String strQuote2 = Pattern.quote(literal2);
                                    Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
                                    sb2.append(strQuote2);
                                }
                                sb2.append("$");
                                String string = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                vVar.f40941a = w.g(string);
                                linkedHashMap.put(next, vVar);
                                r11 = r17 == true ? 1 : 0;
                                i13 = 0;
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String uriString2 = wVar.f40952a;
                        if (uriString2 == null) {
                            return null;
                        }
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri2 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri3 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                        String fragment = uri3.getFragment();
                        StringBuilder sb3 = new StringBuilder();
                        Intrinsics.checkNotNull(fragment);
                        w.a(fragment, arrayList2, sb3);
                        return new o40.h(arrayList2, sb3.toString());
                    case 4:
                        o40.h hVar = (o40.h) wVar.f40961j.getValue();
                        return (hVar == null || (list = (List) hVar.f31491b) == null) ? new ArrayList() : list;
                    case 5:
                        o40.h hVar2 = (o40.h) wVar.f40961j.getValue();
                        if (hVar2 != null) {
                            return (String) hVar2.f31492c;
                        }
                        return null;
                    case 6:
                        String str6 = (String) wVar.f40962l.getValue();
                        if (str6 == null) {
                            return null;
                        }
                        k50.j jVar2 = k50.j.IGNORE_CASE;
                        return new k50.i(str6, 0);
                    default:
                        String str7 = wVar.f40964n;
                        if (str7 != null) {
                            return new k50.i(str7);
                        }
                        return null;
                }
            }
        });
        final int i12 = 1;
        this.f40958g = rc.b(new Function0(this) { // from class: u4.s

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f40931c;

            {
                this.f40931c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [k50.h] */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v8, types: [int] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i13 = i12;
                ?? r11 = 1;
                int i14 = 0;
                w wVar = this.f40931c;
                switch (i13) {
                    case 0:
                        String str3 = wVar.f40956e;
                        if (str3 == null) {
                            return null;
                        }
                        k50.j jVar = k50.j.IGNORE_CASE;
                        return new k50.i(str3, 0);
                    case 1:
                        String str4 = wVar.f40952a;
                        return Boolean.valueOf(str4 != null && w.f40951v.d(str4));
                    case 2:
                        String uriString = wVar.f40952a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) wVar.f40958g.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(uriString);
                            Intrinsics.checkNotNullParameter(uriString, "uriString");
                            Uri uri = Uri.parse(uriString);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            Iterator<String> it = uri.getQueryParameterNames().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                StringBuilder sb2 = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(next);
                                if (queryParameters.size() > r11) {
                                    throw new IllegalArgumentException(n2.q.j("Query parameter ", next, " must only be present once in ", uriString, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                                }
                                String str5 = (String) p40.p.y(queryParameters);
                                if (str5 == null) {
                                    wVar.f40960i = r11;
                                    str5 = next;
                                }
                                ko.b0 b0VarA = k50.i.a(w.f40947r, str5);
                                v vVar = new v();
                                int i15 = i14;
                                ?? r12 = r11;
                                while (b0VarA != null) {
                                    k50.f fVarB = ((k50.h) b0VarA.f26542d).b(r12);
                                    Intrinsics.checkNotNull(fVarB);
                                    String name = fVarB.f25840a;
                                    ?? r16 = r12;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    vVar.f40942b.add(name);
                                    if (b0VarA.m().f22034b > i15) {
                                        String literal = str5.substring(i15, b0VarA.m().f22034b);
                                        Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                                        Intrinsics.checkNotNullParameter(literal, "literal");
                                        String strQuote = Pattern.quote(literal);
                                        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                                        sb2.append(strQuote);
                                    }
                                    sb2.append("([\\s\\S]+?)?");
                                    i15 = b0VarA.m().f22035c + 1;
                                    b0VarA = b0VarA.s();
                                    r12 = r16 == true ? 1 : 0;
                                }
                                ?? r17 = r12;
                                if (i15 < str5.length()) {
                                    String literal2 = str5.substring(i15);
                                    Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
                                    Intrinsics.checkNotNullParameter(literal2, "literal");
                                    String strQuote2 = Pattern.quote(literal2);
                                    Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
                                    sb2.append(strQuote2);
                                }
                                sb2.append("$");
                                String string = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                vVar.f40941a = w.g(string);
                                linkedHashMap.put(next, vVar);
                                r11 = r17 == true ? 1 : 0;
                                i14 = 0;
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String uriString2 = wVar.f40952a;
                        if (uriString2 == null) {
                            return null;
                        }
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri2 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri3 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                        String fragment = uri3.getFragment();
                        StringBuilder sb3 = new StringBuilder();
                        Intrinsics.checkNotNull(fragment);
                        w.a(fragment, arrayList2, sb3);
                        return new o40.h(arrayList2, sb3.toString());
                    case 4:
                        o40.h hVar = (o40.h) wVar.f40961j.getValue();
                        return (hVar == null || (list = (List) hVar.f31491b) == null) ? new ArrayList() : list;
                    case 5:
                        o40.h hVar2 = (o40.h) wVar.f40961j.getValue();
                        if (hVar2 != null) {
                            return (String) hVar2.f31492c;
                        }
                        return null;
                    case 6:
                        String str6 = (String) wVar.f40962l.getValue();
                        if (str6 == null) {
                            return null;
                        }
                        k50.j jVar2 = k50.j.IGNORE_CASE;
                        return new k50.i(str6, 0);
                    default:
                        String str7 = wVar.f40964n;
                        if (str7 != null) {
                            return new k50.i(str7);
                        }
                        return null;
                }
            }
        });
        o40.f fVar = o40.f.f31489c;
        final int i13 = 2;
        this.f40959h = rc.a(fVar, new Function0(this) { // from class: u4.s

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f40931c;

            {
                this.f40931c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [k50.h] */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v8, types: [int] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i14 = i13;
                ?? r11 = 1;
                int i15 = 0;
                w wVar = this.f40931c;
                switch (i14) {
                    case 0:
                        String str3 = wVar.f40956e;
                        if (str3 == null) {
                            return null;
                        }
                        k50.j jVar = k50.j.IGNORE_CASE;
                        return new k50.i(str3, 0);
                    case 1:
                        String str4 = wVar.f40952a;
                        return Boolean.valueOf(str4 != null && w.f40951v.d(str4));
                    case 2:
                        String uriString = wVar.f40952a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) wVar.f40958g.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(uriString);
                            Intrinsics.checkNotNullParameter(uriString, "uriString");
                            Uri uri = Uri.parse(uriString);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            Iterator<String> it = uri.getQueryParameterNames().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                StringBuilder sb2 = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(next);
                                if (queryParameters.size() > r11) {
                                    throw new IllegalArgumentException(n2.q.j("Query parameter ", next, " must only be present once in ", uriString, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                                }
                                String str5 = (String) p40.p.y(queryParameters);
                                if (str5 == null) {
                                    wVar.f40960i = r11;
                                    str5 = next;
                                }
                                ko.b0 b0VarA = k50.i.a(w.f40947r, str5);
                                v vVar = new v();
                                int i16 = i15;
                                ?? r12 = r11;
                                while (b0VarA != null) {
                                    k50.f fVarB = ((k50.h) b0VarA.f26542d).b(r12);
                                    Intrinsics.checkNotNull(fVarB);
                                    String name = fVarB.f25840a;
                                    ?? r16 = r12;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    vVar.f40942b.add(name);
                                    if (b0VarA.m().f22034b > i16) {
                                        String literal = str5.substring(i16, b0VarA.m().f22034b);
                                        Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                                        Intrinsics.checkNotNullParameter(literal, "literal");
                                        String strQuote = Pattern.quote(literal);
                                        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                                        sb2.append(strQuote);
                                    }
                                    sb2.append("([\\s\\S]+?)?");
                                    i16 = b0VarA.m().f22035c + 1;
                                    b0VarA = b0VarA.s();
                                    r12 = r16 == true ? 1 : 0;
                                }
                                ?? r17 = r12;
                                if (i16 < str5.length()) {
                                    String literal2 = str5.substring(i16);
                                    Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
                                    Intrinsics.checkNotNullParameter(literal2, "literal");
                                    String strQuote2 = Pattern.quote(literal2);
                                    Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
                                    sb2.append(strQuote2);
                                }
                                sb2.append("$");
                                String string = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                vVar.f40941a = w.g(string);
                                linkedHashMap.put(next, vVar);
                                r11 = r17 == true ? 1 : 0;
                                i15 = 0;
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String uriString2 = wVar.f40952a;
                        if (uriString2 == null) {
                            return null;
                        }
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri2 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri3 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                        String fragment = uri3.getFragment();
                        StringBuilder sb3 = new StringBuilder();
                        Intrinsics.checkNotNull(fragment);
                        w.a(fragment, arrayList2, sb3);
                        return new o40.h(arrayList2, sb3.toString());
                    case 4:
                        o40.h hVar = (o40.h) wVar.f40961j.getValue();
                        return (hVar == null || (list = (List) hVar.f31491b) == null) ? new ArrayList() : list;
                    case 5:
                        o40.h hVar2 = (o40.h) wVar.f40961j.getValue();
                        if (hVar2 != null) {
                            return (String) hVar2.f31492c;
                        }
                        return null;
                    case 6:
                        String str6 = (String) wVar.f40962l.getValue();
                        if (str6 == null) {
                            return null;
                        }
                        k50.j jVar2 = k50.j.IGNORE_CASE;
                        return new k50.i(str6, 0);
                    default:
                        String str7 = wVar.f40964n;
                        if (str7 != null) {
                            return new k50.i(str7);
                        }
                        return null;
                }
            }
        });
        final int i14 = 3;
        this.f40961j = rc.a(fVar, new Function0(this) { // from class: u4.s

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f40931c;

            {
                this.f40931c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [k50.h] */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v8, types: [int] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i15 = i14;
                ?? r11 = 1;
                int i16 = 0;
                w wVar = this.f40931c;
                switch (i15) {
                    case 0:
                        String str3 = wVar.f40956e;
                        if (str3 == null) {
                            return null;
                        }
                        k50.j jVar = k50.j.IGNORE_CASE;
                        return new k50.i(str3, 0);
                    case 1:
                        String str4 = wVar.f40952a;
                        return Boolean.valueOf(str4 != null && w.f40951v.d(str4));
                    case 2:
                        String uriString = wVar.f40952a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) wVar.f40958g.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(uriString);
                            Intrinsics.checkNotNullParameter(uriString, "uriString");
                            Uri uri = Uri.parse(uriString);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            Iterator<String> it = uri.getQueryParameterNames().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                StringBuilder sb2 = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(next);
                                if (queryParameters.size() > r11) {
                                    throw new IllegalArgumentException(n2.q.j("Query parameter ", next, " must only be present once in ", uriString, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                                }
                                String str5 = (String) p40.p.y(queryParameters);
                                if (str5 == null) {
                                    wVar.f40960i = r11;
                                    str5 = next;
                                }
                                ko.b0 b0VarA = k50.i.a(w.f40947r, str5);
                                v vVar = new v();
                                int i17 = i16;
                                ?? r12 = r11;
                                while (b0VarA != null) {
                                    k50.f fVarB = ((k50.h) b0VarA.f26542d).b(r12);
                                    Intrinsics.checkNotNull(fVarB);
                                    String name = fVarB.f25840a;
                                    ?? r16 = r12;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    vVar.f40942b.add(name);
                                    if (b0VarA.m().f22034b > i17) {
                                        String literal = str5.substring(i17, b0VarA.m().f22034b);
                                        Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                                        Intrinsics.checkNotNullParameter(literal, "literal");
                                        String strQuote = Pattern.quote(literal);
                                        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                                        sb2.append(strQuote);
                                    }
                                    sb2.append("([\\s\\S]+?)?");
                                    i17 = b0VarA.m().f22035c + 1;
                                    b0VarA = b0VarA.s();
                                    r12 = r16 == true ? 1 : 0;
                                }
                                ?? r17 = r12;
                                if (i17 < str5.length()) {
                                    String literal2 = str5.substring(i17);
                                    Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
                                    Intrinsics.checkNotNullParameter(literal2, "literal");
                                    String strQuote2 = Pattern.quote(literal2);
                                    Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
                                    sb2.append(strQuote2);
                                }
                                sb2.append("$");
                                String string = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                vVar.f40941a = w.g(string);
                                linkedHashMap.put(next, vVar);
                                r11 = r17 == true ? 1 : 0;
                                i16 = 0;
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String uriString2 = wVar.f40952a;
                        if (uriString2 == null) {
                            return null;
                        }
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri2 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri3 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                        String fragment = uri3.getFragment();
                        StringBuilder sb3 = new StringBuilder();
                        Intrinsics.checkNotNull(fragment);
                        w.a(fragment, arrayList2, sb3);
                        return new o40.h(arrayList2, sb3.toString());
                    case 4:
                        o40.h hVar = (o40.h) wVar.f40961j.getValue();
                        return (hVar == null || (list = (List) hVar.f31491b) == null) ? new ArrayList() : list;
                    case 5:
                        o40.h hVar2 = (o40.h) wVar.f40961j.getValue();
                        if (hVar2 != null) {
                            return (String) hVar2.f31492c;
                        }
                        return null;
                    case 6:
                        String str6 = (String) wVar.f40962l.getValue();
                        if (str6 == null) {
                            return null;
                        }
                        k50.j jVar2 = k50.j.IGNORE_CASE;
                        return new k50.i(str6, 0);
                    default:
                        String str7 = wVar.f40964n;
                        if (str7 != null) {
                            return new k50.i(str7);
                        }
                        return null;
                }
            }
        });
        final int i15 = 4;
        this.k = rc.a(fVar, new Function0(this) { // from class: u4.s

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f40931c;

            {
                this.f40931c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [k50.h] */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v8, types: [int] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i16 = i15;
                ?? r11 = 1;
                int i17 = 0;
                w wVar = this.f40931c;
                switch (i16) {
                    case 0:
                        String str3 = wVar.f40956e;
                        if (str3 == null) {
                            return null;
                        }
                        k50.j jVar = k50.j.IGNORE_CASE;
                        return new k50.i(str3, 0);
                    case 1:
                        String str4 = wVar.f40952a;
                        return Boolean.valueOf(str4 != null && w.f40951v.d(str4));
                    case 2:
                        String uriString = wVar.f40952a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) wVar.f40958g.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(uriString);
                            Intrinsics.checkNotNullParameter(uriString, "uriString");
                            Uri uri = Uri.parse(uriString);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            Iterator<String> it = uri.getQueryParameterNames().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                StringBuilder sb2 = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(next);
                                if (queryParameters.size() > r11) {
                                    throw new IllegalArgumentException(n2.q.j("Query parameter ", next, " must only be present once in ", uriString, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                                }
                                String str5 = (String) p40.p.y(queryParameters);
                                if (str5 == null) {
                                    wVar.f40960i = r11;
                                    str5 = next;
                                }
                                ko.b0 b0VarA = k50.i.a(w.f40947r, str5);
                                v vVar = new v();
                                int i18 = i17;
                                ?? r12 = r11;
                                while (b0VarA != null) {
                                    k50.f fVarB = ((k50.h) b0VarA.f26542d).b(r12);
                                    Intrinsics.checkNotNull(fVarB);
                                    String name = fVarB.f25840a;
                                    ?? r16 = r12;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    vVar.f40942b.add(name);
                                    if (b0VarA.m().f22034b > i18) {
                                        String literal = str5.substring(i18, b0VarA.m().f22034b);
                                        Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                                        Intrinsics.checkNotNullParameter(literal, "literal");
                                        String strQuote = Pattern.quote(literal);
                                        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                                        sb2.append(strQuote);
                                    }
                                    sb2.append("([\\s\\S]+?)?");
                                    i18 = b0VarA.m().f22035c + 1;
                                    b0VarA = b0VarA.s();
                                    r12 = r16 == true ? 1 : 0;
                                }
                                ?? r17 = r12;
                                if (i18 < str5.length()) {
                                    String literal2 = str5.substring(i18);
                                    Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
                                    Intrinsics.checkNotNullParameter(literal2, "literal");
                                    String strQuote2 = Pattern.quote(literal2);
                                    Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
                                    sb2.append(strQuote2);
                                }
                                sb2.append("$");
                                String string = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                vVar.f40941a = w.g(string);
                                linkedHashMap.put(next, vVar);
                                r11 = r17 == true ? 1 : 0;
                                i17 = 0;
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String uriString2 = wVar.f40952a;
                        if (uriString2 == null) {
                            return null;
                        }
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri2 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri3 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                        String fragment = uri3.getFragment();
                        StringBuilder sb3 = new StringBuilder();
                        Intrinsics.checkNotNull(fragment);
                        w.a(fragment, arrayList2, sb3);
                        return new o40.h(arrayList2, sb3.toString());
                    case 4:
                        o40.h hVar = (o40.h) wVar.f40961j.getValue();
                        return (hVar == null || (list = (List) hVar.f31491b) == null) ? new ArrayList() : list;
                    case 5:
                        o40.h hVar2 = (o40.h) wVar.f40961j.getValue();
                        if (hVar2 != null) {
                            return (String) hVar2.f31492c;
                        }
                        return null;
                    case 6:
                        String str6 = (String) wVar.f40962l.getValue();
                        if (str6 == null) {
                            return null;
                        }
                        k50.j jVar2 = k50.j.IGNORE_CASE;
                        return new k50.i(str6, 0);
                    default:
                        String str7 = wVar.f40964n;
                        if (str7 != null) {
                            return new k50.i(str7);
                        }
                        return null;
                }
            }
        });
        final int i16 = 5;
        this.f40962l = rc.a(fVar, new Function0(this) { // from class: u4.s

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f40931c;

            {
                this.f40931c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [k50.h] */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v8, types: [int] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i17 = i16;
                ?? r11 = 1;
                int i18 = 0;
                w wVar = this.f40931c;
                switch (i17) {
                    case 0:
                        String str3 = wVar.f40956e;
                        if (str3 == null) {
                            return null;
                        }
                        k50.j jVar = k50.j.IGNORE_CASE;
                        return new k50.i(str3, 0);
                    case 1:
                        String str4 = wVar.f40952a;
                        return Boolean.valueOf(str4 != null && w.f40951v.d(str4));
                    case 2:
                        String uriString = wVar.f40952a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) wVar.f40958g.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(uriString);
                            Intrinsics.checkNotNullParameter(uriString, "uriString");
                            Uri uri = Uri.parse(uriString);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            Iterator<String> it = uri.getQueryParameterNames().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                StringBuilder sb2 = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(next);
                                if (queryParameters.size() > r11) {
                                    throw new IllegalArgumentException(n2.q.j("Query parameter ", next, " must only be present once in ", uriString, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                                }
                                String str5 = (String) p40.p.y(queryParameters);
                                if (str5 == null) {
                                    wVar.f40960i = r11;
                                    str5 = next;
                                }
                                ko.b0 b0VarA = k50.i.a(w.f40947r, str5);
                                v vVar = new v();
                                int i19 = i18;
                                ?? r12 = r11;
                                while (b0VarA != null) {
                                    k50.f fVarB = ((k50.h) b0VarA.f26542d).b(r12);
                                    Intrinsics.checkNotNull(fVarB);
                                    String name = fVarB.f25840a;
                                    ?? r16 = r12;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    vVar.f40942b.add(name);
                                    if (b0VarA.m().f22034b > i19) {
                                        String literal = str5.substring(i19, b0VarA.m().f22034b);
                                        Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                                        Intrinsics.checkNotNullParameter(literal, "literal");
                                        String strQuote = Pattern.quote(literal);
                                        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                                        sb2.append(strQuote);
                                    }
                                    sb2.append("([\\s\\S]+?)?");
                                    i19 = b0VarA.m().f22035c + 1;
                                    b0VarA = b0VarA.s();
                                    r12 = r16 == true ? 1 : 0;
                                }
                                ?? r17 = r12;
                                if (i19 < str5.length()) {
                                    String literal2 = str5.substring(i19);
                                    Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
                                    Intrinsics.checkNotNullParameter(literal2, "literal");
                                    String strQuote2 = Pattern.quote(literal2);
                                    Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
                                    sb2.append(strQuote2);
                                }
                                sb2.append("$");
                                String string = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                vVar.f40941a = w.g(string);
                                linkedHashMap.put(next, vVar);
                                r11 = r17 == true ? 1 : 0;
                                i18 = 0;
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String uriString2 = wVar.f40952a;
                        if (uriString2 == null) {
                            return null;
                        }
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri2 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri3 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                        String fragment = uri3.getFragment();
                        StringBuilder sb3 = new StringBuilder();
                        Intrinsics.checkNotNull(fragment);
                        w.a(fragment, arrayList2, sb3);
                        return new o40.h(arrayList2, sb3.toString());
                    case 4:
                        o40.h hVar = (o40.h) wVar.f40961j.getValue();
                        return (hVar == null || (list = (List) hVar.f31491b) == null) ? new ArrayList() : list;
                    case 5:
                        o40.h hVar2 = (o40.h) wVar.f40961j.getValue();
                        if (hVar2 != null) {
                            return (String) hVar2.f31492c;
                        }
                        return null;
                    case 6:
                        String str6 = (String) wVar.f40962l.getValue();
                        if (str6 == null) {
                            return null;
                        }
                        k50.j jVar2 = k50.j.IGNORE_CASE;
                        return new k50.i(str6, 0);
                    default:
                        String str7 = wVar.f40964n;
                        if (str7 != null) {
                            return new k50.i(str7);
                        }
                        return null;
                }
            }
        });
        final int i17 = 6;
        this.f40963m = rc.b(new Function0(this) { // from class: u4.s

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f40931c;

            {
                this.f40931c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [k50.h] */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v8, types: [int] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i18 = i17;
                ?? r11 = 1;
                int i19 = 0;
                w wVar = this.f40931c;
                switch (i18) {
                    case 0:
                        String str3 = wVar.f40956e;
                        if (str3 == null) {
                            return null;
                        }
                        k50.j jVar = k50.j.IGNORE_CASE;
                        return new k50.i(str3, 0);
                    case 1:
                        String str4 = wVar.f40952a;
                        return Boolean.valueOf(str4 != null && w.f40951v.d(str4));
                    case 2:
                        String uriString = wVar.f40952a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) wVar.f40958g.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(uriString);
                            Intrinsics.checkNotNullParameter(uriString, "uriString");
                            Uri uri = Uri.parse(uriString);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            Iterator<String> it = uri.getQueryParameterNames().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                StringBuilder sb2 = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(next);
                                if (queryParameters.size() > r11) {
                                    throw new IllegalArgumentException(n2.q.j("Query parameter ", next, " must only be present once in ", uriString, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                                }
                                String str5 = (String) p40.p.y(queryParameters);
                                if (str5 == null) {
                                    wVar.f40960i = r11;
                                    str5 = next;
                                }
                                ko.b0 b0VarA = k50.i.a(w.f40947r, str5);
                                v vVar = new v();
                                int i110 = i19;
                                ?? r12 = r11;
                                while (b0VarA != null) {
                                    k50.f fVarB = ((k50.h) b0VarA.f26542d).b(r12);
                                    Intrinsics.checkNotNull(fVarB);
                                    String name = fVarB.f25840a;
                                    ?? r16 = r12;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    vVar.f40942b.add(name);
                                    if (b0VarA.m().f22034b > i110) {
                                        String literal = str5.substring(i110, b0VarA.m().f22034b);
                                        Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                                        Intrinsics.checkNotNullParameter(literal, "literal");
                                        String strQuote = Pattern.quote(literal);
                                        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                                        sb2.append(strQuote);
                                    }
                                    sb2.append("([\\s\\S]+?)?");
                                    i110 = b0VarA.m().f22035c + 1;
                                    b0VarA = b0VarA.s();
                                    r12 = r16 == true ? 1 : 0;
                                }
                                ?? r17 = r12;
                                if (i110 < str5.length()) {
                                    String literal2 = str5.substring(i110);
                                    Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
                                    Intrinsics.checkNotNullParameter(literal2, "literal");
                                    String strQuote2 = Pattern.quote(literal2);
                                    Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
                                    sb2.append(strQuote2);
                                }
                                sb2.append("$");
                                String string = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                vVar.f40941a = w.g(string);
                                linkedHashMap.put(next, vVar);
                                r11 = r17 == true ? 1 : 0;
                                i19 = 0;
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String uriString2 = wVar.f40952a;
                        if (uriString2 == null) {
                            return null;
                        }
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri2 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri3 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                        String fragment = uri3.getFragment();
                        StringBuilder sb3 = new StringBuilder();
                        Intrinsics.checkNotNull(fragment);
                        w.a(fragment, arrayList2, sb3);
                        return new o40.h(arrayList2, sb3.toString());
                    case 4:
                        o40.h hVar = (o40.h) wVar.f40961j.getValue();
                        return (hVar == null || (list = (List) hVar.f31491b) == null) ? new ArrayList() : list;
                    case 5:
                        o40.h hVar2 = (o40.h) wVar.f40961j.getValue();
                        if (hVar2 != null) {
                            return (String) hVar2.f31492c;
                        }
                        return null;
                    case 6:
                        String str6 = (String) wVar.f40962l.getValue();
                        if (str6 == null) {
                            return null;
                        }
                        k50.j jVar2 = k50.j.IGNORE_CASE;
                        return new k50.i(str6, 0);
                    default:
                        String str7 = wVar.f40964n;
                        if (str7 != null) {
                            return new k50.i(str7);
                        }
                        return null;
                }
            }
        });
        final int i18 = 7;
        this.f40965o = rc.b(new Function0(this) { // from class: u4.s

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f40931c;

            {
                this.f40931c = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [k50.h] */
            /* JADX WARN: Type inference failed for: r16v1 */
            /* JADX WARN: Type inference failed for: r16v2 */
            /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, o40.e] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v10 */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v18 */
            /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v8, types: [int] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i19 = i18;
                ?? r11 = 1;
                int i110 = 0;
                w wVar = this.f40931c;
                switch (i19) {
                    case 0:
                        String str3 = wVar.f40956e;
                        if (str3 == null) {
                            return null;
                        }
                        k50.j jVar = k50.j.IGNORE_CASE;
                        return new k50.i(str3, 0);
                    case 1:
                        String str4 = wVar.f40952a;
                        return Boolean.valueOf(str4 != null && w.f40951v.d(str4));
                    case 2:
                        String uriString = wVar.f40952a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) wVar.f40958g.getValue()).booleanValue()) {
                            Intrinsics.checkNotNull(uriString);
                            Intrinsics.checkNotNullParameter(uriString, "uriString");
                            Uri uri = Uri.parse(uriString);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            Iterator<String> it = uri.getQueryParameterNames().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                StringBuilder sb2 = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(next);
                                if (queryParameters.size() > r11) {
                                    throw new IllegalArgumentException(n2.q.j("Query parameter ", next, " must only be present once in ", uriString, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                                }
                                String str5 = (String) p40.p.y(queryParameters);
                                if (str5 == null) {
                                    wVar.f40960i = r11;
                                    str5 = next;
                                }
                                ko.b0 b0VarA = k50.i.a(w.f40947r, str5);
                                v vVar = new v();
                                int i111 = i110;
                                ?? r12 = r11;
                                while (b0VarA != null) {
                                    k50.f fVarB = ((k50.h) b0VarA.f26542d).b(r12);
                                    Intrinsics.checkNotNull(fVarB);
                                    String name = fVarB.f25840a;
                                    ?? r16 = r12;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    vVar.f40942b.add(name);
                                    if (b0VarA.m().f22034b > i111) {
                                        String literal = str5.substring(i111, b0VarA.m().f22034b);
                                        Intrinsics.checkNotNullExpressionValue(literal, "substring(...)");
                                        Intrinsics.checkNotNullParameter(literal, "literal");
                                        String strQuote = Pattern.quote(literal);
                                        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                                        sb2.append(strQuote);
                                    }
                                    sb2.append("([\\s\\S]+?)?");
                                    i111 = b0VarA.m().f22035c + 1;
                                    b0VarA = b0VarA.s();
                                    r12 = r16 == true ? 1 : 0;
                                }
                                ?? r17 = r12;
                                if (i111 < str5.length()) {
                                    String literal2 = str5.substring(i111);
                                    Intrinsics.checkNotNullExpressionValue(literal2, "substring(...)");
                                    Intrinsics.checkNotNullParameter(literal2, "literal");
                                    String strQuote2 = Pattern.quote(literal2);
                                    Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
                                    sb2.append(strQuote2);
                                }
                                sb2.append("$");
                                String string = sb2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                vVar.f40941a = w.g(string);
                                linkedHashMap.put(next, vVar);
                                r11 = r17 == true ? 1 : 0;
                                i110 = 0;
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String uriString2 = wVar.f40952a;
                        if (uriString2 == null) {
                            return null;
                        }
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri2 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Intrinsics.checkNotNullParameter(uriString2, "uriString");
                        Uri uri3 = Uri.parse(uriString2);
                        Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                        String fragment = uri3.getFragment();
                        StringBuilder sb3 = new StringBuilder();
                        Intrinsics.checkNotNull(fragment);
                        w.a(fragment, arrayList2, sb3);
                        return new o40.h(arrayList2, sb3.toString());
                    case 4:
                        o40.h hVar = (o40.h) wVar.f40961j.getValue();
                        return (hVar == null || (list = (List) hVar.f31491b) == null) ? new ArrayList() : list;
                    case 5:
                        o40.h hVar2 = (o40.h) wVar.f40961j.getValue();
                        if (hVar2 != null) {
                            return (String) hVar2.f31492c;
                        }
                        return null;
                    case 6:
                        String str6 = (String) wVar.f40962l.getValue();
                        if (str6 == null) {
                            return null;
                        }
                        k50.j jVar2 = k50.j.IGNORE_CASE;
                        return new k50.i(str6, 0);
                    default:
                        String str7 = wVar.f40964n;
                        if (str7 != null) {
                            return new k50.i(str7);
                        }
                        return null;
                }
            }
        });
        String str3 = QMGcFKCmWznq.trFJvApJVu;
        if (str != null) {
            StringBuilder sb2 = new StringBuilder("^");
            k50.i iVar = f40946q;
            iVar.getClass();
            Intrinsics.checkNotNullParameter(str, str3);
            if (!iVar.f25845b.matcher(str).find()) {
                String strPattern = f40948s.f25845b.pattern();
                Intrinsics.checkNotNullExpressionValue(strPattern, "pattern(...)");
                sb2.append(strPattern);
            }
            ko.b0 b0VarA = k50.i.a(new k50.i("(\\?|#|$)"), str);
            if (b0VarA != null) {
                String strSubstring = str.substring(0, b0VarA.m().f22034b);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                a(strSubstring, arrayList, sb2);
                k50.i iVar2 = f40949t;
                iVar2.getClass();
                Intrinsics.checkNotNullParameter(sb2, str3);
                if (!iVar2.f25845b.matcher(sb2).find()) {
                    k50.i iVar3 = f40950u;
                    iVar3.getClass();
                    Intrinsics.checkNotNullParameter(sb2, str3);
                    if (!iVar3.f25845b.matcher(sb2).find()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                this.f40966p = z5;
                sb2.append("($|(\\?(.)*)|(#(.)*))");
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.f40956e = g(string);
        }
        if (mimeType == null) {
            return;
        }
        Intrinsics.checkNotNullParameter("^[\\s\\S]+/[\\s\\S]+$", "pattern");
        Pattern nativePattern = Pattern.compile("^[\\s\\S]+/[\\s\\S]+$");
        Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
        Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
        Intrinsics.checkNotNullParameter(mimeType, str3);
        if (nativePattern.matcher(mimeType).matches()) {
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            Intrinsics.checkNotNullParameter(AgentHeaderCreator.AGENT_DIVIDER, "pattern");
            Pattern nativePattern2 = Pattern.compile(AgentHeaderCreator.AGENT_DIVIDER);
            Intrinsics.checkNotNullExpressionValue(nativePattern2, "compile(...)");
            Intrinsics.checkNotNullParameter(nativePattern2, "nativePattern");
            Intrinsics.checkNotNullParameter(mimeType, str3);
            k50.r.E(0);
            Matcher matcher = nativePattern2.matcher(mimeType);
            if (!matcher.find()) {
                listC = ge.c(mimeType.toString());
            } else {
                ArrayList arrayList2 = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList2.add(mimeType.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList2.add(mimeType.subSequence(iEnd, mimeType.length()).toString());
                listC = arrayList2;
            }
            if (!listC.isEmpty()) {
                ListIterator listIterator = listC.listIterator(listC.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    } else if (((String) listIterator.previous()).length() != 0) {
                        listM = p40.p.M(listC, listIterator.nextIndex() + 1);
                    }
                }
                listM = p40.s.f34277b;
            } else {
                listM = p40.s.f34277b;
            }
            this.f40964n = k50.r.D(n2.q.j("^(", (String) listM.get(0), "|[*]+)/(", (String) listM.get(1), "|[*]+)$"), "*|[*]", "[\\s\\S]");
            return;
        }
        throw new IllegalArgumentException(df.f.l("The given mimeType ", mimeType, " does not match to required \"type/subtype\" format").toString());
    }
}
