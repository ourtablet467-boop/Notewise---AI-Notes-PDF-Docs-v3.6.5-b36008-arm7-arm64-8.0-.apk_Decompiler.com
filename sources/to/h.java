package to;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;
import u4.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f40469a;

    public h(String str) {
        HashMap map = new HashMap();
        this.f40469a = map;
        map.put("initially_selected_language", str);
        map.put("selection_mode_number", 1);
    }

    public final String a() {
        return (String) this.f40469a.get("initially_selected_language");
    }

    public final int b() {
        return ((Integer) this.f40469a.get("selection_mode_number")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        HashMap map = hVar.f40469a;
        HashMap map2 = this.f40469a;
        if (map2.containsKey("initially_selected_language") != map.containsKey("initially_selected_language")) {
            return false;
        }
        if (a() == null) {
            if (hVar.a() != null) {
                return false;
            }
            return map2.containsKey("selection_mode_number") == map.containsKey("selection_mode_number");
        }
        if (!a().equals(hVar.a())) {
            return false;
        }
        if (map2.containsKey("selection_mode_number") == map.containsKey("selection_mode_number") && b() == hVar.b()) {
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_language_picker_bottom_sheet_fragment;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f40469a;
        if (map.containsKey("initially_selected_language")) {
            bundle.putString("initially_selected_language", (String) map.get("initially_selected_language"));
        }
        if (map.containsKey("selection_mode_number")) {
            bundle.putInt("selection_mode_number", ((Integer) map.get("selection_mode_number")).intValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return ((b() + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31) + R.id.open_language_picker_bottom_sheet_fragment;
    }

    public final String toString() {
        return "OpenLanguagePickerBottomSheetFragment(actionId=2131363280){initiallySelectedLanguage=" + a() + ", selectionModeNumber=" + b() + "}";
    }
}
