package com.yygg.note.app.api.dto.ai;

import java.util.Objects;
import jr.DA.SBbC;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends k2.a {
    private final ay.a appLanguage;
    private final String imageData;
    private final uq.a ocrLanguage;

    public k(String str, ay.a aVar, uq.a aVar2) {
        this.imageData = str;
        this.appLanguage = aVar;
        this.ocrLanguage = aVar2;
    }

    public ay.a appLanguage() {
        return this.appLanguage;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (Objects.equals(this.imageData, kVar.imageData) && Objects.equals(this.appLanguage, kVar.appLanguage) && Objects.equals(this.ocrLanguage, kVar.ocrLanguage)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.imageData;
        ay.a aVar = this.appLanguage;
        uq.a aVar2 = this.ocrLanguage;
        return Objects.hashCode(aVar2) + ((Objects.hashCode(aVar) + (Objects.hashCode(str) * 31)) * 31);
    }

    public String imageData() {
        return this.imageData;
    }

    public uq.a ocrLanguage() {
        return this.ocrLanguage;
    }

    public final String toString() {
        Object[] objArr = {this.imageData, this.appLanguage, this.ocrLanguage};
        String str = SBbC.YuGqRrap;
        String[] strArrSplit = str.length() == 0 ? new String[0] : str.split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(k.class, sb2, "[");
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
