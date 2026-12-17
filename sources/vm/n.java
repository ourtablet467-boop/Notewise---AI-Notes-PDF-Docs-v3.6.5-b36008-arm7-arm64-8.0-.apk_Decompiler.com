package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43410a;

    public n() {
        HashMap map = new HashMap();
        this.f43410a = map;
        map.put("initial_query", null);
    }

    public final String a() {
        return (String) this.f43410a.get("initial_query");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f43410a.containsKey("initial_query") != nVar.f43410a.containsKey("initial_query")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(nVar.a())) {
                return false;
            }
            return true;
        }
        if (nVar.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.navigate_to_marketplace_search_fragment;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43410a;
        if (map.containsKey("initial_query")) {
            bundle.putString("initial_query", (String) map.get("initial_query"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.navigate_to_marketplace_search_fragment);
    }

    public final String toString() {
        return "NavigateToMarketplaceSearchFragment(actionId=2131363061){initialQuery=" + a() + "}";
    }
}
