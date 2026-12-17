package rw;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f38423a = new HashMap();

    public final String a() {
        return (String) this.f38423a.get("initially_selected_language");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f38423a.containsKey("initially_selected_language") != dVar.f38423a.containsKey("initially_selected_language")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(dVar.a())) {
                return false;
            }
            return true;
        }
        if (dVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        return "OcrLanguagePickerBottomSheetFragmentArgs{initiallySelectedLanguage=" + a() + "}";
    }
}
