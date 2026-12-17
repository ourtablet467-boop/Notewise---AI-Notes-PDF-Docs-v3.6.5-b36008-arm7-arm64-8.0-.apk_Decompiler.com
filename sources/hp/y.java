package hp;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22472a;

    public y() {
        HashMap map = new HashMap();
        this.f22472a = map;
        map.put("setup_mode", 1);
    }

    public final int a() {
        return ((Integer) this.f22472a.get("setup_mode")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f22472a.containsKey("setup_mode") == yVar.f22472a.containsKey("setup_mode") && a() == yVar.a()) {
            return true;
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.home_to_feature_setup_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f22472a;
        if (map.containsKey("setup_mode")) {
            bundle.putInt("setup_mode", ((Integer) map.get("setup_mode")).intValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return ((a() + 31) * 31) + R.id.home_to_feature_setup_dialog;
    }

    public final String toString() {
        return "HomeToFeatureSetupDialog(actionId=2131362746){setupMode=" + a() + "}";
    }
}
