package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43422a;

    public t(String str) {
        HashMap map = new HashMap();
        this.f43422a = map;
        map.put("existing_tag_id", str);
    }

    public final String a() {
        return (String) this.f43422a.get("existing_tag_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        if (this.f43422a.containsKey("existing_tag_id") != tVar.f43422a.containsKey("existing_tag_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(tVar.a())) {
                return false;
            }
            return true;
        }
        if (tVar.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_edit_tag_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43422a;
        if (map.containsKey("existing_tag_id")) {
            bundle.putString("existing_tag_id", (String) map.get("existing_tag_id"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_edit_tag_dialog);
    }

    public final String toString() {
        return "OpenEditTagDialog(actionId=2131363269){existingTagId=" + a() + "}";
    }
}
