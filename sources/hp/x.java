package hp;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22469a;

    public x(int i11) {
        HashMap map = new HashMap();
        this.f22469a = map;
        map.put("type", Integer.valueOf(i11));
    }

    public final int a() {
        return ((Integer) this.f22469a.get("type")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f22469a.containsKey("type") == xVar.f22469a.containsKey("type") && a() == xVar.a()) {
            return true;
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.home_to_feature_intro_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f22469a;
        if (map.containsKey("type")) {
            bundle.putInt("type", ((Integer) map.get("type")).intValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return ((a() + 31) * 31) + R.id.home_to_feature_intro_dialog;
    }

    public final String toString() {
        return "HomeToFeatureIntroDialog(actionId=2131362745){type=" + a() + "}";
    }
}
