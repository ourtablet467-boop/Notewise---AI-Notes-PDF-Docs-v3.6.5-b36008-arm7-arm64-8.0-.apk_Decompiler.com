package com.yygg.note.app.jni.pdfiumutility;

import java.util.Objects;
import k2.a;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class JNIPdfBookmark extends a {
    private final JNIPdfBookmark[] children;
    private final JNIPdfLink link;
    private final String title;

    public JNIPdfBookmark(String str, JNIPdfBookmark[] jNIPdfBookmarkArr, JNIPdfLink jNIPdfLink) {
        this.title = str;
        this.children = jNIPdfBookmarkArr;
        this.link = jNIPdfLink;
    }

    public JNIPdfBookmark[] children() {
        return this.children;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof JNIPdfBookmark) {
            JNIPdfBookmark jNIPdfBookmark = (JNIPdfBookmark) obj;
            if (Objects.equals(this.title, jNIPdfBookmark.title) && Objects.equals(this.children, jNIPdfBookmark.children) && Objects.equals(this.link, jNIPdfBookmark.link)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.title;
        JNIPdfBookmark[] jNIPdfBookmarkArr = this.children;
        JNIPdfLink jNIPdfLink = this.link;
        return Objects.hashCode(jNIPdfLink) + ((Objects.hashCode(jNIPdfBookmarkArr) + (Objects.hashCode(str) * 31)) * 31);
    }

    public JNIPdfLink link() {
        return this.link;
    }

    public String title() {
        return this.title;
    }

    public final String toString() {
        Object[] objArr = {this.title, this.children, this.link};
        String[] strArrSplit = "title;children;link".length() == 0 ? new String[0] : "title;children;link".split(";");
        StringBuilder sb2 = new StringBuilder("JNIPdfBookmark[");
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
}
