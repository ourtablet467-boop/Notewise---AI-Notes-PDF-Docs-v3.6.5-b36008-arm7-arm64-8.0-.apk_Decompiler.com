package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;
import u0.lb.gMKEqXwFUcyne;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43408a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m(String str, String str2) {
        HashMap map = new HashMap();
        this.f43408a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        map.put("title", str);
        map.put("collection_id", str2);
    }

    public final String b() {
        return (String) this.f43408a.get("title");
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
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        HashMap map = mVar.f43408a;
        HashMap map2 = this.f43408a;
        if (map2.containsKey("title") != map.containsKey("title")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(mVar.b())) {
                return false;
            }
            if (map2.containsKey("collection_id") != map.containsKey("collection_id")) {
                return false;
            }
            if (a() != null) {
                if (!a().equals(mVar.a())) {
                    return false;
                }
                return true;
            }
            if (mVar.a() != null) {
                return false;
            }
            return true;
        }
        if (mVar.b() != null) {
            return false;
        }
        if (map2.containsKey("collection_id") != map.containsKey("collection_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(mVar.a())) {
                return false;
            }
            return true;
        }
        if (mVar.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.navigate_to_marketplace_browse_fragment;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43408a;
        if (map.containsKey("title")) {
            bundle.putString("title", (String) map.get("title"));
        }
        if (map.containsKey("collection_id")) {
            bundle.putString("collection_id", (String) map.get("collection_id"));
        }
        return bundle;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((b() != null ? b().hashCode() : 0) + 31) * 31;
        if (a() != null) {
            iHashCode = a().hashCode();
        }
        return s.f.j(iHashCode2, iHashCode, 31, R.id.navigate_to_marketplace_browse_fragment);
    }

    public final String toString() {
        return "NavigateToMarketplaceBrowseFragment(actionId=2131363060){title=" + b() + ", collectionId=" + a() + "}";
    }

    public final String a() {
        return (String) this.f43408a.get(gMKEqXwFUcyne.ZmxwP);
    }
}
