package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends k2.a {
    private final String collectionId;
    private final Integer color;
    private final String creatorId;
    private final Boolean isFreeForCloud;
    private final Integer limit;
    private final ay.a locale;
    private final int sortBy;
    private final int sortOrder;
    private final String startAfterTemplateId;

    public c0(ay.a aVar, String str, String str2, String str3, Boolean bool, int i11, int i12, Integer num, Integer num2) {
        this.locale = aVar;
        this.creatorId = str;
        this.collectionId = str2;
        this.startAfterTemplateId = str3;
        this.isFreeForCloud = bool;
        this.sortOrder = i11;
        this.sortBy = i12;
        this.color = num;
        this.limit = num2;
    }

    public String collectionId() {
        return this.collectionId;
    }

    public Integer color() {
        return this.color;
    }

    public String creatorId() {
        return this.creatorId;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.sortOrder == c0Var.sortOrder && this.sortBy == c0Var.sortBy && Objects.equals(this.locale, c0Var.locale) && Objects.equals(this.creatorId, c0Var.creatorId) && Objects.equals(this.collectionId, c0Var.collectionId) && Objects.equals(this.startAfterTemplateId, c0Var.startAfterTemplateId) && Objects.equals(this.isFreeForCloud, c0Var.isFreeForCloud) && Objects.equals(this.color, c0Var.color) && Objects.equals(this.limit, c0Var.limit)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.sortOrder;
        int i12 = this.sortBy;
        ay.a aVar = this.locale;
        String str = this.creatorId;
        String str2 = this.collectionId;
        String str3 = this.startAfterTemplateId;
        Boolean bool = this.isFreeForCloud;
        Integer num = this.color;
        Integer num2 = this.limit;
        return Objects.hashCode(num2) + ((Objects.hashCode(num) + ((Objects.hashCode(bool) + a2.b.b(a2.b.b(a2.b.b((Objects.hashCode(aVar) + (((i11 * 31) + i12) * 31)) * 31, 31, str), 31, str2), 31, str3)) * 31)) * 31);
    }

    public Boolean isFreeForCloud() {
        return this.isFreeForCloud;
    }

    public Integer limit() {
        return this.limit;
    }

    public ay.a locale() {
        return this.locale;
    }

    public int sortBy() {
        return this.sortBy;
    }

    public int sortOrder() {
        return this.sortOrder;
    }

    public String startAfterTemplateId() {
        return this.startAfterTemplateId;
    }

    public final String toString() {
        Object[] objArr = {this.locale, this.creatorId, this.collectionId, this.startAfterTemplateId, this.isFreeForCloud, Integer.valueOf(this.sortOrder), Integer.valueOf(this.sortBy), this.color, this.limit};
        String[] strArrSplit = "locale;creatorId;collectionId;startAfterTemplateId;isFreeForCloud;sortOrder;sortBy;color;limit".length() == 0 ? new String[0] : "locale;creatorId;collectionId;startAfterTemplateId;isFreeForCloud;sortOrder;sortBy;color;limit".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(c0.class, sb2, "[");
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
