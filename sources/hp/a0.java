package hp;

import android.os.Bundle;
import com.yygg.note.app.R;
import gt.ZllD.AZrwAcPg;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22315a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a0(String str) {
        HashMap map = new HashMap();
        this.f22315a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        map.put("note_id", str);
    }

    public final String a() {
        return (String) this.f22315a.get("note_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (this.f22315a.containsKey("note_id") != a0Var.f22315a.containsKey("note_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(a0Var.a())) {
                return false;
            }
            return true;
        }
        if (a0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.home_to_rename_note_dialog;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.home_to_rename_note_dialog);
    }

    public final String toString() {
        return "HomeToRenameNoteDialog(actionId=2131362752){noteId=" + a() + "}";
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f22315a;
        String str = AZrwAcPg.EDANPlwemmSvPOy;
        if (map.containsKey(str)) {
            bundle.putString(str, (String) map.get(str));
        }
        return bundle;
    }
}
