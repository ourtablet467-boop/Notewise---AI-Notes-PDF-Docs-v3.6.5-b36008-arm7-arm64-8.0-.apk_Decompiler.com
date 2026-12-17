package cr;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;
import u4.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15629a;

    public c(String str) {
        HashMap map = new HashMap();
        this.f15629a = map;
        map.put("initially_selected_language", str);
    }

    public final String a() {
        return (String) this.f15629a.get("initially_selected_language");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f15629a.containsKey("initially_selected_language") != cVar.f15629a.containsKey("initially_selected_language")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(cVar.a())) {
                return false;
            }
            return true;
        }
        if (cVar.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_ocr_language_picker_bottom_sheet_fragment;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f15629a;
        if (map.containsKey("initially_selected_language")) {
            bundle.putString("initially_selected_language", (String) map.get("initially_selected_language"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_ocr_language_picker_bottom_sheet_fragment);
    }

    public final String toString() {
        return "OpenOcrLanguagePickerBottomSheetFragment(actionId=2131363296){initiallySelectedLanguage=" + a() + "}";
    }
}
