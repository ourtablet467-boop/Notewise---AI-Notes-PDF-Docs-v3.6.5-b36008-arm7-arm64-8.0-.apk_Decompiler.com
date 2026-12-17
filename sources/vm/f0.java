package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43313a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f0(String str) {
        HashMap map = new HashMap();
        this.f43313a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"parent_folder_id\" is marked as non-null but was passed a null value.");
        }
        map.put("parent_folder_id", str);
    }

    public final String a() {
        return (String) this.f43313a.get("parent_folder_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass()) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (this.f43313a.containsKey("parent_folder_id") != f0Var.f43313a.containsKey("parent_folder_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(f0Var.a())) {
                return false;
            }
            return true;
        }
        if (f0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_create_new_folder_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43313a;
        if (map.containsKey("parent_folder_id")) {
            bundle.putString("parent_folder_id", (String) map.get("parent_folder_id"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_create_new_folder_dialog);
    }

    public final String toString() {
        return "OpenCreateNewFolderDialog(actionId=2131363266){parentFolderId=" + a() + "}";
    }
}
