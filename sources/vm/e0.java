package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43307a;

    public e0(String str) {
        HashMap map = new HashMap();
        this.f43307a = map;
        map.put("current_selected_color", str);
    }

    public final boolean a() {
        return ((Boolean) this.f43307a.get("allow_add_to_presets")).booleanValue();
    }

    public final String b() {
        return (String) this.f43307a.get("current_selected_color");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        HashMap map = e0Var.f43307a;
        HashMap map2 = this.f43307a;
        if (map2.containsKey("current_selected_color") != map.containsKey("current_selected_color")) {
            return false;
        }
        if (b() == null) {
            if (e0Var.b() != null) {
                return false;
            }
            return map2.containsKey("allow_add_to_presets") == map.containsKey("allow_add_to_presets");
        }
        if (!b().equals(e0Var.b())) {
            return false;
        }
        if (map2.containsKey("allow_add_to_presets") == map.containsKey("allow_add_to_presets") && a() == e0Var.a()) {
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_color_picker_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43307a;
        if (map.containsKey("current_selected_color")) {
            bundle.putString("current_selected_color", (String) map.get("current_selected_color"));
        }
        if (map.containsKey("allow_add_to_presets")) {
            bundle.putBoolean("allow_add_to_presets", ((Boolean) map.get("allow_add_to_presets")).booleanValue());
            return bundle;
        }
        bundle.putBoolean("allow_add_to_presets", true);
        return bundle;
    }

    public final int hashCode() {
        return (((a() ? 1 : 0) + (((b() != null ? b().hashCode() : 0) + 31) * 31)) * 31) + R.id.open_color_picker_dialog;
    }

    public final String toString() {
        return "OpenColorPickerDialog(actionId=2131363264){currentSelectedColor=" + b() + ", allowAddToPresets=" + a() + "}";
    }
}
