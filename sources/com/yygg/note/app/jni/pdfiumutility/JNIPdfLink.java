package com.yygg.note.app.jni.pdfiumutility;

import java.util.Objects;
import k2.a;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class JNIPdfLink extends a {
    public static final int PDFIUM_ACTION_GOTO = 1;
    public static final int PDFIUM_ACTION_URI = 3;
    private final int action;
    private final int destPageIndex;
    private final String uriPath;

    public JNIPdfLink(int i11, String str, int i12) {
        this.action = i11;
        this.uriPath = str;
        this.destPageIndex = i12;
    }

    public int action() {
        return this.action;
    }

    public int destPageIndex() {
        return this.destPageIndex;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof JNIPdfLink) {
            JNIPdfLink jNIPdfLink = (JNIPdfLink) obj;
            if (this.action == jNIPdfLink.action && this.destPageIndex == jNIPdfLink.destPageIndex && Objects.equals(this.uriPath, jNIPdfLink.uriPath)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.action;
        int i12 = this.destPageIndex;
        return Objects.hashCode(this.uriPath) + (((i11 * 31) + i12) * 31);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.action), this.uriPath, Integer.valueOf(this.destPageIndex)};
        String[] strArrSplit = "action;uriPath;destPageIndex".length() == 0 ? new String[0] : "action;uriPath;destPageIndex".split(";");
        StringBuilder sb2 = new StringBuilder("JNIPdfLink[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public String uriPath() {
        return this.uriPath;
    }
}
