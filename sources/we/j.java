package we;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f44210c = new j(Collections.singletonList("__name__"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f44211d = new j(Collections.singletonList("__update_time__"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f44212e = new j(Collections.singletonList("__create_time__"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f44213f = new j(Collections.EMPTY_LIST);

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static j m(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        boolean z5 = false;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\\') {
                i11++;
                if (i11 == str.length()) {
                    throw new IllegalArgumentException("Trailing escape character is not allowed");
                }
                sb2.append(str.charAt(i11));
            } else if (cCharAt == '.') {
                if (z5) {
                    sb2.append(cCharAt);
                } else {
                    String string = sb2.toString();
                    if (string.isEmpty()) {
                        throw new IllegalArgumentException(df.f.l("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
                    }
                    StringBuilder sb3 = new StringBuilder();
                    arrayList.add(string);
                    sb2 = sb3;
                }
            } else if (cCharAt == '`') {
                z5 = !z5;
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        String string2 = sb2.toString();
        if (string2.isEmpty()) {
            throw new IllegalArgumentException(df.f.l("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
        }
        arrayList.add(string2);
        return new j(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8 A[SYNTHETIC] */
    @Override // we.e
    public final String c() {
        int i11;
        char cCharAt;
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        while (true) {
            List list = this.f44200b;
            if (i12 >= list.size()) {
                return sb2.toString();
            }
            if (i12 > 0) {
                sb2.append(".");
            }
            String strReplace = ((String) list.get(i12)).replace("\\", "\\\\").replace("`", "\\`");
            if (!strReplace.isEmpty()) {
                char cCharAt2 = strReplace.charAt(0);
                if (cCharAt2 == '_' || (cCharAt2 >= 'a' && cCharAt2 <= 'z')) {
                    i11 = 1;
                    while (true) {
                        if (i11 >= strReplace.length()) {
                            cCharAt = strReplace.charAt(i11);
                            if (cCharAt == '_' && (cCharAt < 'a' || cCharAt > 'z')) {
                                if (cCharAt < 'A' || cCharAt > 'Z') {
                                    if (cCharAt >= '0' && cCharAt <= '9') {
                                    }
                                }
                            }
                            i11++;
                        }
                    }
                } else if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                    i11 = 1;
                    while (true) {
                        if (i11 >= strReplace.length()) {
                            cCharAt = strReplace.charAt(i11);
                            if (cCharAt == '_') {
                            }
                            i11++;
                        }
                    }
                }
                sb2.append(strReplace);
                i12++;
            }
            strReplace = df.f.g('`', "`", strReplace);
            sb2.append(strReplace);
            i12++;
        }
    }

    @Override // we.e
    public final e e(List list) {
        return new j(list);
    }
}
