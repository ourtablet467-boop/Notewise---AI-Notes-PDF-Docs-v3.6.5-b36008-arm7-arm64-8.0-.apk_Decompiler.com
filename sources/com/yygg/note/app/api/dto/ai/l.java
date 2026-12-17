package com.yygg.note.app.api.dto.ai;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends k2.a {
    private final String insight;
    private final String ocrText;

    public l(String str, String str2) {
        this.ocrText = str;
        this.insight = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (Objects.equals(this.ocrText, lVar.ocrText) && Objects.equals(this.insight, lVar.insight)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.ocrText;
        String str2 = this.insight;
        return Objects.hashCode(str2) + (Objects.hashCode(str) * 31);
    }

    public String insight() {
        return this.insight;
    }

    public String ocrText() {
        return this.ocrText;
    }

    public final String toString() {
        Object[] objArr = {this.ocrText, this.insight};
        String[] strArrSplit = "ocrText;insight".length() == 0 ? new String[0] : "ocrText;insight".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(l.class, sb2, "[");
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
