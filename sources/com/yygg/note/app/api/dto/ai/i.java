package com.yygg.note.app.api.dto.ai;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a {
    private final long beforeTimestamp;
    private final int limit;
    private final String noteId;
    private final String sessionId;

    public i(String str, String str2, int i11, long j11) {
        this.noteId = str;
        this.sessionId = str2;
        this.limit = i11;
        this.beforeTimestamp = j11;
    }

    public long beforeTimestamp() {
        return this.beforeTimestamp;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.limit == iVar.limit && this.beforeTimestamp == iVar.beforeTimestamp && Objects.equals(this.noteId, iVar.noteId) && Objects.equals(this.sessionId, iVar.sessionId)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.limit;
        long j11 = this.beforeTimestamp;
        String str = this.noteId;
        String str2 = this.sessionId;
        return Objects.hashCode(str2) + a2.b.b(df.f.c(i11 * 31, 31, j11), 31, str);
    }

    public int limit() {
        return this.limit;
    }

    public String noteId() {
        return this.noteId;
    }

    public String sessionId() {
        return this.sessionId;
    }

    public final String toString() {
        Object[] objArr = {this.noteId, this.sessionId, Integer.valueOf(this.limit), Long.valueOf(this.beforeTimestamp)};
        String[] strArrSplit = "noteId;sessionId;limit;beforeTimestamp".length() == 0 ? new String[0] : "noteId;sessionId;limit;beforeTimestamp".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(i.class, sb2, "[");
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
