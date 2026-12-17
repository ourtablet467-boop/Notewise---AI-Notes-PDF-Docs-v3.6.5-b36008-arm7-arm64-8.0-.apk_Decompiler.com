package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43423a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public t0(String str) {
        HashMap map = new HashMap();
        this.f43423a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"params\" is marked as non-null but was passed a null value.");
        }
        map.put("params", str);
    }

    public final String a() {
        return (String) this.f43423a.get("params");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t0.class != obj.getClass()) {
            return false;
        }
        t0 t0Var = (t0) obj;
        if (this.f43423a.containsKey("params") != t0Var.f43423a.containsKey("params")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(t0Var.a())) {
                return false;
            }
            return true;
        }
        if (t0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_unlock_premium_feature_dialog_no_pop;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43423a;
        if (map.containsKey("params")) {
            bundle.putString("params", (String) map.get("params"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_unlock_premium_feature_dialog_no_pop);
    }

    public final String toString() {
        return "OpenUnlockPremiumFeatureDialogNoPop(actionId=2131363340){params=" + a() + "}";
    }
}
