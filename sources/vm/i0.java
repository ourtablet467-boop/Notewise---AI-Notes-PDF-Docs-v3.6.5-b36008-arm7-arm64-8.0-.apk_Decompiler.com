package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43359a;

    public i0(int i11) {
        HashMap map = new HashMap();
        this.f43359a = map;
        map.put("type", Integer.valueOf(i11));
    }

    public final int a() {
        return ((Integer) this.f43359a.get("type")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i0.class != obj.getClass()) {
            return false;
        }
        i0 i0Var = (i0) obj;
        if (this.f43359a.containsKey("type") == i0Var.f43359a.containsKey("type") && a() == i0Var.a()) {
            return true;
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_feature_intro_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43359a;
        if (map.containsKey("type")) {
            bundle.putInt("type", ((Integer) map.get("type")).intValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return ((a() + 31) * 31) + R.id.open_feature_intro_dialog;
    }

    public final String toString() {
        return "OpenFeatureIntroDialog(actionId=2131363274){type=" + a() + "}";
    }
}
