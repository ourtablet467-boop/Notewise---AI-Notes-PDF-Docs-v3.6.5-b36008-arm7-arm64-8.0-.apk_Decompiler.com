package com.yygg.note.app.api.dto.ai;

import com.yygg.note.app.api.dto.proto.l0;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {
    private final l0 roiRect;

    public n(l0 l0Var) {
        this.roiRect = l0Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n) && Objects.equals(this.roiRect, ((n) obj).roiRect);
    }

    public final int hashCode() {
        return Objects.hashCode(this.roiRect);
    }

    public l0 roiRect() {
        return this.roiRect;
    }

    public final String toString() {
        Object[] objArr = {this.roiRect};
        String[] strArrSplit = "roiRect".length() == 0 ? new String[0] : "roiRect".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(n.class, sb2, "[");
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
