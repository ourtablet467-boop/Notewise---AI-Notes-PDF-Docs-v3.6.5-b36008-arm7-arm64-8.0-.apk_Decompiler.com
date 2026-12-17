package k50;

import com.onesignal.common.IVU.hoJsJDhUUYm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import na.t0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k {
    public static void a(StringBuilder sb2, Object obj, d50.a aVar) {
        Intrinsics.checkNotNullParameter(sb2, "<this>");
        if (aVar != null) {
            sb2.append((CharSequence) aVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb2.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb2.append(((Character) obj).charValue());
        } else {
            sb2.append((CharSequence) obj.toString());
        }
    }

    public static String b(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("    ", "indent");
        Intrinsics.checkNotNullParameter(str, "<this>");
        return j50.k.e(j50.k.f(new a50.d(str, 3), new c60.k(13)), "\n");
    }

    public static String c(String str) {
        Comparable comparable;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("", "newIndent");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listH = j50.k.h(new a50.d(str, 3));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (!r.s((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p40.m.e(arrayList, 10));
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList.get(i12);
            i12++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!t0.c(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Intrinsics.checkNotNullParameter(arrayList2, "<this>");
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listH.size();
        int iF = p40.m.f(listH);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listH) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                p40.m.k();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i11 == 0 || i11 == iF) && r.s(str3)) {
                str3 = null;
            } else {
                Intrinsics.checkNotNullParameter(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(a2.b.f(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                String line = str3.substring(length4);
                Intrinsics.checkNotNullExpressionValue(line, "substring(...)");
                if (line != null) {
                    Intrinsics.checkNotNullParameter(line, "line");
                    str3 = line;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i11 = i13;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        p40.p.B(arrayList3, sb2, "\n", "", "", null);
        return sb2.toString();
    }

    public static String d(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("|", "marginPrefix");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("", "newIndent");
        Intrinsics.checkNotNullParameter("|", "marginPrefix");
        if (r.s("|")) {
            throw new IllegalArgumentException(hoJsJDhUUYm.NKQiYbboIJ);
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listH = j50.k.h(new a50.d(str, 3));
        int length = str.length();
        listH.size();
        int iF = p40.m.f(listH);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : listH) {
            int i12 = i11 + 1;
            String line = null;
            if (i11 < 0) {
                p40.m.k();
                throw null;
            }
            String str2 = (String) obj;
            if ((i11 != 0 && i11 != iF) || !r.s(str2)) {
                int length2 = str2.length();
                int i13 = 0;
                while (true) {
                    if (i13 >= length2) {
                        i13 = -1;
                        break;
                    }
                    if (!t0.c(str2.charAt(i13))) {
                        break;
                    }
                    i13++;
                }
                if (i13 != -1 && r.I(str2, i13, "|", false)) {
                    int length3 = "|".length() + i13;
                    Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type java.lang.String");
                    line = str2.substring(length3);
                    Intrinsics.checkNotNullExpressionValue(line, "substring(...)");
                }
                if (line != null) {
                    Intrinsics.checkNotNullParameter(line, "line");
                } else {
                    line = str2;
                }
            }
            if (line != null) {
                arrayList.add(line);
            }
            i11 = i12;
        }
        StringBuilder sb2 = new StringBuilder(length);
        p40.p.B(arrayList, sb2, "\n", "", "", null);
        return sb2.toString();
    }
}
