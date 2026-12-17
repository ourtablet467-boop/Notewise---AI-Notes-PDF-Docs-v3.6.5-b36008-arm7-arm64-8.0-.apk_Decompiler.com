package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43418a;

    public r(String str) {
        HashMap map = new HashMap();
        this.f43418a = map;
        map.put("current_selected_color", str);
    }

    public final String a() {
        return (String) this.f43418a.get("current_selected_color");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f43418a.containsKey("current_selected_color") != rVar.f43418a.containsKey("current_selected_color")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(rVar.a())) {
                return false;
            }
            return true;
        }
        if (rVar.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_color_picker_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43418a;
        if (map.containsKey("current_selected_color")) {
            bundle.putString("current_selected_color", (String) map.get("current_selected_color"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_color_picker_dialog);
    }

    public final String toString() {
        return "OpenColorPickerDialog(actionId=2131363264){currentSelectedColor=" + a() + "}";
    }
}
