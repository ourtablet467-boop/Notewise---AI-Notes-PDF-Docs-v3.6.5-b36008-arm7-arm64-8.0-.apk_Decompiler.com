package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43277a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public c0(String str) {
        HashMap map = new HashMap();
        this.f43277a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        map.put("note_id", str);
    }

    public final String a() {
        return (String) this.f43277a.get("note_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (this.f43277a.containsKey("note_id") != c0Var.f43277a.containsKey("note_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(c0Var.a())) {
                return false;
            }
            return true;
        }
        if (c0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.note_to_rename_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43277a;
        if (map.containsKey("note_id")) {
            bundle.putString("note_id", (String) map.get("note_id"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.note_to_rename_dialog);
    }

    public final String toString() {
        return "NoteToRenameDialog(actionId=2131363212){noteId=" + a() + "}";
    }
}
