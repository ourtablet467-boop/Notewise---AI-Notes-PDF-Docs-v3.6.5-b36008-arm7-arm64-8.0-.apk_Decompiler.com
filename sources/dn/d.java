package dn;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17030a = new HashMap();

    public final String a() {
        return (String) this.f17030a.get("initially_selected_language");
    }

    public final int b() {
        return ((Integer) this.f17030a.get("selection_mode_number")).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        HashMap map = dVar.f17030a;
        HashMap map2 = this.f17030a;
        if (map2.containsKey("initially_selected_language") != map.containsKey("initially_selected_language")) {
            return false;
        }
        if (a() == null) {
            if (dVar.a() != null) {
                return false;
            }
            return map2.containsKey("selection_mode_number") == map.containsKey("selection_mode_number");
        }
        if (!a().equals(dVar.a())) {
            return false;
        }
        if (map2.containsKey("selection_mode_number") == map.containsKey("selection_mode_number") && b() == dVar.b()) {
        }
        return false;
    }

    public final int hashCode() {
        return b() + (((a() != null ? a().hashCode() : 0) + 31) * 31);
    }

    public final String toString() {
        return "LanguagePickerBottomSheetFragmentArgs{initiallySelectedLanguage=" + a() + ", selectionModeNumber=" + b() + "}";
    }
}
