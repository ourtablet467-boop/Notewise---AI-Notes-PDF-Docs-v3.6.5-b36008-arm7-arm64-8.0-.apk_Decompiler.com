package dw;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17168a = new HashMap();

    public final String a() {
        return (String) this.f17168a.get("existing_tag_id");
    }

    public final String b() {
        return (String) this.f17168a.get("library_item_id");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        HashMap map = lVar.f17168a;
        HashMap map2 = this.f17168a;
        if (map2.containsKey("existing_tag_id") != map.containsKey("existing_tag_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(lVar.a())) {
                return false;
            }
            if (map2.containsKey("library_item_id") != map.containsKey("library_item_id")) {
                return false;
            }
            if (b() != null) {
                if (!b().equals(lVar.b())) {
                    return false;
                }
                return true;
            }
            if (lVar.b() != null) {
                return false;
            }
            return true;
        }
        if (lVar.a() != null) {
            return false;
        }
        if (map2.containsKey("library_item_id") != map.containsKey("library_item_id")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(lVar.b())) {
                return false;
            }
            return true;
        }
        if (lVar.b() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((a() != null ? a().hashCode() : 0) + 31) * 31;
        if (b() != null) {
            iHashCode = b().hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        return "EditLibraryTagDialogFragmentArgs{existingTagId=" + a() + ", libraryItemId=" + b() + "}";
    }
}
