package oa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class aa {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static we.m a(String str) {
        List list;
        int length = str.length();
        boolean z5 = false;
        la.y.b(length >= 2, "Invalid path \"%s\"", str);
        if (length == 2) {
            if (str.charAt(0) == 1 && str.charAt(1) == 1) {
                z5 = true;
            }
            la.y.b(z5, "Non-empty path \"%s\" had length 2", str);
            list = Collections.EMPTY_LIST;
        } else {
            int length2 = str.length() - 2;
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            while (i11 < length) {
                int iIndexOf = str.indexOf(1, i11);
                if (iIndexOf < 0 || iIndexOf > length2) {
                    throw new IllegalArgumentException(df.f.l("Invalid encoded resource path: \"", str, "\""));
                }
                int i12 = iIndexOf + 1;
                char cCharAt = str.charAt(i12);
                if (cCharAt == 1) {
                    String strSubstring = str.substring(i11, iIndexOf);
                    if (sb2.length() != 0) {
                        sb2.append(strSubstring);
                        strSubstring = sb2.toString();
                        sb2.setLength(0);
                    }
                    arrayList.add(strSubstring);
                } else if (cCharAt == 16) {
                    sb2.append(str.substring(i11, iIndexOf));
                    sb2.append((char) 0);
                } else {
                    if (cCharAt != 17) {
                        throw new IllegalArgumentException(df.f.l("Invalid encoded resource path: \"", str, "\""));
                    }
                    sb2.append(str.substring(i11, i12));
                }
                i11 = iIndexOf + 2;
            }
            list = arrayList;
        }
        we.m mVar = we.m.f44224c;
        return list.isEmpty() ? we.m.f44224c : new we.m(list);
    }

    public static String b(we.e eVar) {
        StringBuilder sb2 = new StringBuilder();
        int size = eVar.f44200b.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (sb2.length() > 0) {
                sb2.append((char) 1);
                sb2.append((char) 1);
            }
            String strG = eVar.g(i11);
            int length = strG.length();
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = strG.charAt(i12);
                if (cCharAt == 0) {
                    sb2.append((char) 1);
                    sb2.append((char) 16);
                } else if (cCharAt != 1) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append((char) 1);
                    sb2.append((char) 17);
                }
            }
        }
        sb2.append((char) 1);
        sb2.append((char) 1);
        return sb2.toString();
    }
}
