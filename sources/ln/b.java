package ln;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;
import u4.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f27805a;

    public b() {
        HashMap map = new HashMap();
        this.f27805a = map;
        map.put("setup_mode", 3);
    }

    public final int a() {
        return ((Integer) this.f27805a.get("setup_mode")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f27805a.containsKey("setup_mode") == bVar.f27805a.containsKey("setup_mode") && a() == bVar.a()) {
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
        HashMap map = this.f27805a;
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
