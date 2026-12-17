package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43316a;

    public g0(String str, String str2) {
        HashMap map = new HashMap();
        this.f43316a = map;
        map.put("existing_tag_id", str);
        map.put("library_item_id", str2);
    }

    public final String a() {
        return (String) this.f43316a.get("existing_tag_id");
    }

    public final String b() {
        return (String) this.f43316a.get("library_item_id");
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
        if (obj == null || g0.class != obj.getClass()) {
            return false;
        }
        g0 g0Var = (g0) obj;
        HashMap map = g0Var.f43316a;
        HashMap map2 = this.f43316a;
        if (map2.containsKey("existing_tag_id") != map.containsKey("existing_tag_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(g0Var.a())) {
                return false;
            }
            if (map2.containsKey("library_item_id") != map.containsKey("library_item_id")) {
                return false;
            }
            if (b() != null) {
                if (!b().equals(g0Var.b())) {
                    return false;
                }
                return true;
            }
            if (g0Var.b() != null) {
                return false;
            }
            return true;
        }
        if (g0Var.a() != null) {
            return false;
        }
        if (map2.containsKey("library_item_id") != map.containsKey("library_item_id")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(g0Var.b())) {
                return false;
            }
            return true;
        }
        if (g0Var.b() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_edit_library_tag_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43316a;
        if (map.containsKey("existing_tag_id")) {
            bundle.putString("existing_tag_id", (String) map.get("existing_tag_id"));
        }
        if (map.containsKey("library_item_id")) {
            bundle.putString("library_item_id", (String) map.get("library_item_id"));
        }
        return bundle;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((a() != null ? a().hashCode() : 0) + 31) * 31;
        if (b() != null) {
            iHashCode = b().hashCode();
        }
        return s.f.j(iHashCode2, iHashCode, 31, R.id.open_edit_library_tag_dialog);
    }

    public final String toString() {
        return "OpenEditLibraryTagDialog(actionId=2131363268){existingTagId=" + a() + ", libraryItemId=" + b() + "}";
    }
}
