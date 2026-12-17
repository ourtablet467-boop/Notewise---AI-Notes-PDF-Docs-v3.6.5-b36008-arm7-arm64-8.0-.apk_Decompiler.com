package gq;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f20705a = new HashMap();

    public final String a() {
        return (String) this.f20705a.get("collection_id");
    }

    public final String b() {
        return (String) this.f20705a.get("title");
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
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        HashMap map = eVar.f20705a;
        HashMap map2 = this.f20705a;
        if (map2.containsKey("title") != map.containsKey("title")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(eVar.b())) {
                return false;
            }
            if (map2.containsKey("collection_id") != map.containsKey("collection_id")) {
                return false;
            }
            if (a() != null) {
                if (!a().equals(eVar.a())) {
                    return false;
                }
                return true;
            }
            if (eVar.a() != null) {
                return false;
            }
            return true;
        }
        if (eVar.b() != null) {
            return false;
        }
        if (map2.containsKey("collection_id") != map.containsKey("collection_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(eVar.a())) {
                return false;
            }
            return true;
        }
        if (eVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((b() != null ? b().hashCode() : 0) + 31) * 31;
        if (a() != null) {
            iHashCode = a().hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        return "MarketplaceBrowseFragmentArgs{title=" + b() + ", collectionId=" + a() + "}";
    }
}
