package com.yygg.note.app.api.dto.ai;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends k2.a {
    private final String imageData;
    private final double pointX;
    private final double pointY;

    public m(String str, double d11, double d12) {
        this.imageData = str;
        this.pointX = d11;
        this.pointY = d12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.pointX == mVar.pointX && this.pointY == mVar.pointY && Objects.equals(this.imageData, mVar.imageData)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        double d11 = this.pointX;
        double d12 = this.pointY;
        String str = this.imageData;
        return Objects.hashCode(str) + ((Double.hashCode(d12) + (Double.hashCode(d11) * 31)) * 31);
    }

    public String imageData() {
        return this.imageData;
    }

    public double pointX() {
        return this.pointX;
    }

    public double pointY() {
        return this.pointY;
    }

    public final String toString() {
        Object[] objArr = {this.imageData, Double.valueOf(this.pointX), Double.valueOf(this.pointY)};
        String[] strArrSplit = "imageData;pointX;pointY".length() == 0 ? new String[0] : "imageData;pointX;pointY".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(m.class, sb2, "[");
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
