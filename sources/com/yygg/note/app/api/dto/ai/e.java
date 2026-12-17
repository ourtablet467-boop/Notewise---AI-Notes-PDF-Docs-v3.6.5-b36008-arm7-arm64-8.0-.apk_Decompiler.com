package com.yygg.note.app.api.dto.ai;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k2.a {
    private final String noteId;
    private final int questionCount;
    private final String sessionId;

    public e(String str, String str2, int i11) {
        this.noteId = str;
        this.sessionId = str2;
        this.questionCount = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.questionCount == eVar.questionCount && Objects.equals(this.noteId, eVar.noteId) && Objects.equals(this.sessionId, eVar.sessionId)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.questionCount;
        String str = this.noteId;
        String str2 = this.sessionId;
        return Objects.hashCode(str2) + a2.b.b(i11 * 31, 31, str);
    }

    public String noteId() {
        return this.noteId;
    }

    public int questionCount() {
        return this.questionCount;
    }

    public String sessionId() {
        return this.sessionId;
    }

    public final String toString() {
        Object[] objArr = {this.noteId, this.sessionId, Integer.valueOf(this.questionCount)};
        String[] strArrSplit = "noteId;sessionId;questionCount".length() == 0 ? new String[0] : "noteId;sessionId;questionCount".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(e.class, sb2, "[");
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
