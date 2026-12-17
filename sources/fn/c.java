package fn;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;
import u4.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f19331a;

    public c() {
        HashMap map = new HashMap();
        this.f19331a = map;
        map.put("setup_mode", 2);
    }

    public final int a() {
        return ((Integer) this.f19331a.get("setup_mode")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f19331a.containsKey("setup_mode") == cVar.f19331a.containsKey("setup_mode") && a() == cVar.a()) {
            return true;
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_feature_setup_dialog_fragment;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f19331a;
        if (map.containsKey("setup_mode")) {
            bundle.putInt("setup_mode", ((Integer) map.get("setup_mode")).intValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return ((a() + 31) * 31) + R.id.open_feature_setup_dialog_fragment;
    }

    public final String toString() {
        return "OpenFeatureSetupDialogFragment(actionId=2131363275){setupMode=" + a() + "}";
    }
}
