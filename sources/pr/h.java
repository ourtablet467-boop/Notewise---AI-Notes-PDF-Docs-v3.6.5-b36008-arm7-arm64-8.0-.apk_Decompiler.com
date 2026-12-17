package pr;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f35578a = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public static h a(Bundle bundle) {
        h hVar = new h();
        if (!df.f.t(bundle, h.class, "note_id")) {
            throw new IllegalArgumentException("Required argument \"note_id\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("note_id");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        HashMap map = hVar.f35578a;
        map.put("note_id", string);
        if (!bundle.containsKey("pre_selected_page_ids")) {
            throw new IllegalArgumentException("Required argument \"pre_selected_page_ids\" is missing and does not have an android:defaultValue");
        }
        String[] stringArray = bundle.getStringArray("pre_selected_page_ids");
        if (stringArray == null) {
            throw new IllegalArgumentException("Argument \"pre_selected_page_ids\" is marked as non-null but was passed a null value.");
        }
        map.put("pre_selected_page_ids", stringArray);
        return hVar;
    }

    public final String b() {
        return (String) this.f35578a.get("note_id");
    }

    public final String[] c() {
        return (String[]) this.f35578a.get("pre_selected_page_ids");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        HashMap map = hVar.f35578a;
        HashMap map2 = this.f35578a;
        if (map2.containsKey("note_id") != map.containsKey("note_id")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(hVar.b())) {
                return false;
            }
            if (map2.containsKey("pre_selected_page_ids") != map.containsKey("pre_selected_page_ids")) {
                return false;
            }
            if (c() != null) {
                if (!c().equals(hVar.c())) {
                    return false;
                }
                return true;
            }
            if (hVar.c() != null) {
                return false;
            }
            return true;
        }
        if (hVar.b() != null) {
            return false;
        }
        if (map2.containsKey("pre_selected_page_ids") != map.containsKey("pre_selected_page_ids")) {
            return false;
        }
        if (c() != null) {
            if (!c().equals(hVar.c())) {
                return false;
            }
            return true;
        }
        if (hVar.c() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(c()) + (((b() != null ? b().hashCode() : 0) + 31) * 31);
    }

    public final String toString() {
        return "NoteExportDialogFragmentArgs{noteId=" + b() + ", preSelectedPageIds=" + c() + "}";
    }
}
