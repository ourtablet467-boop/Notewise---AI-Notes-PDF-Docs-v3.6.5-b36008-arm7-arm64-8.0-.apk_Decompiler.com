package com.yygg.note.app.api.dto.ai;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a {
    private final Boolean isFromChatIntent;
    private final String language;
    private final String noteId;
    private final String sessionId;
    private final com.yygg.note.app.api.dto.proto.q voice;

    public g(String str, String str2, String str3, com.yygg.note.app.api.dto.proto.q qVar, Boolean bool) {
        this.noteId = str;
        this.sessionId = str2;
        this.language = str3;
        this.voice = qVar;
        this.isFromChatIntent = bool;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (Objects.equals(this.noteId, gVar.noteId) && Objects.equals(this.sessionId, gVar.sessionId) && Objects.equals(this.language, gVar.language) && Objects.equals(this.voice, gVar.voice) && Objects.equals(this.isFromChatIntent, gVar.isFromChatIntent)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.noteId;
        String str2 = this.sessionId;
        String str3 = this.language;
        com.yygg.note.app.api.dto.proto.q qVar = this.voice;
        Boolean bool = this.isFromChatIntent;
        return Objects.hashCode(bool) + ((Objects.hashCode(qVar) + a2.b.b(a2.b.b(Objects.hashCode(str) * 31, 31, str2), 31, str3)) * 31);
    }

    public Boolean isFromChatIntent() {
        return this.isFromChatIntent;
    }

    public String language() {
        return this.language;
    }

    public String noteId() {
        return this.noteId;
    }

    public String sessionId() {
        return this.sessionId;
    }

    public final String toString() {
        Object[] objArr = {this.noteId, this.sessionId, this.language, this.voice, this.isFromChatIntent};
        String[] strArrSplit = "noteId;sessionId;language;voice;isFromChatIntent".length() == 0 ? new String[0] : "noteId;sessionId;language;voice;isFromChatIntent".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(g.class, sb2, "[");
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

    public com.yygg.note.app.api.dto.proto.q voice() {
        return this.voice;
    }
}
