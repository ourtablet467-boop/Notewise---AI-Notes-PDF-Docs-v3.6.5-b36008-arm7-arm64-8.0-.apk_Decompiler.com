package com.yygg.note.app.api.dto.ai;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends k2.a {
    private final String attachmentBase64;
    private final String attachmentMimeType;
    private final String displayMessage;
    private final String message;
    private final String noteId;
    private final String sessionId;

    public o(String str, String str2, String str3, String str4, String str5, String str6) {
        this.noteId = str;
        this.message = str2;
        this.displayMessage = str3;
        this.sessionId = str4;
        this.attachmentBase64 = str5;
        this.attachmentMimeType = str6;
    }

    public String attachmentBase64() {
        return this.attachmentBase64;
    }

    public String attachmentMimeType() {
        return this.attachmentMimeType;
    }

    public String displayMessage() {
        return this.displayMessage;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (Objects.equals(this.noteId, oVar.noteId) && Objects.equals(this.message, oVar.message) && Objects.equals(this.displayMessage, oVar.displayMessage) && Objects.equals(this.sessionId, oVar.sessionId) && Objects.equals(this.attachmentBase64, oVar.attachmentBase64) && Objects.equals(this.attachmentMimeType, oVar.attachmentMimeType)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.noteId;
        String str2 = this.message;
        String str3 = this.displayMessage;
        String str4 = this.sessionId;
        String str5 = this.attachmentBase64;
        String str6 = this.attachmentMimeType;
        return Objects.hashCode(str6) + a2.b.b(a2.b.b(a2.b.b(a2.b.b(Objects.hashCode(str) * 31, 31, str2), 31, str3), 31, str4), 31, str5);
    }

    public String message() {
        return this.message;
    }

    public String noteId() {
        return this.noteId;
    }

    public String sessionId() {
        return this.sessionId;
    }

    public final String toString() {
        Object[] objArr = {this.noteId, this.message, this.displayMessage, this.sessionId, this.attachmentBase64, this.attachmentMimeType};
        String[] strArrSplit = "noteId;message;displayMessage;sessionId;attachmentBase64;attachmentMimeType".length() == 0 ? new String[0] : "noteId;message;displayMessage;sessionId;attachmentBase64;attachmentMimeType".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(o.class, sb2, "[");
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
