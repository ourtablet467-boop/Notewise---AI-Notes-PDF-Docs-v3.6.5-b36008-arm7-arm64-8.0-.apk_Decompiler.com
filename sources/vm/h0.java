package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43356a;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public h0(String str, String[] strArr) {
        HashMap map = new HashMap();
        this.f43356a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        map.put("note_id", str);
        if (strArr == null) {
            throw new IllegalArgumentException("Argument \"pre_selected_page_ids\" is marked as non-null but was passed a null value.");
        }
        map.put("pre_selected_page_ids", strArr);
    }

    public final String a() {
        return (String) this.f43356a.get("note_id");
    }

    public final String[] b() {
        return (String[]) this.f43356a.get("pre_selected_page_ids");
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
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        HashMap map = h0Var.f43356a;
        HashMap map2 = this.f43356a;
        if (map2.containsKey("note_id") != map.containsKey("note_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(h0Var.a())) {
                return false;
            }
            if (map2.containsKey("pre_selected_page_ids") != map.containsKey("pre_selected_page_ids")) {
                return false;
            }
            if (b() != null) {
                if (!b().equals(h0Var.b())) {
                    return false;
                }
                return true;
            }
            if (h0Var.b() != null) {
                return false;
            }
            return true;
        }
        if (h0Var.a() != null) {
            return false;
        }
        if (map2.containsKey("pre_selected_page_ids") != map.containsKey("pre_selected_page_ids")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(h0Var.b())) {
                return false;
            }
            return true;
        }
        if (h0Var.b() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_export_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43356a;
        if (map.containsKey("note_id")) {
            bundle.putString("note_id", (String) map.get("note_id"));
        }
        if (map.containsKey("pre_selected_page_ids")) {
            bundle.putStringArray("pre_selected_page_ids", (String[]) map.get("pre_selected_page_ids"));
        }
        return bundle;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(b()) + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31) + R.id.open_export_dialog;
    }

    public final String toString() {
        return "OpenExportDialog(actionId=2131363272){noteId=" + a() + ", preSelectedPageIds=" + b() + "}";
    }
}
