package wr;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;
import u4.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f44486a;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public i(String str, String str2) {
        HashMap map = new HashMap();
        this.f44486a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        map.put("note_id", str);
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"page_id\" is marked as non-null but was passed a null value.");
        }
        map.put("page_id", str2);
    }

    public final String a() {
        return (String) this.f44486a.get("note_id");
    }

    public final String b() {
        return (String) this.f44486a.get("page_id");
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
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        HashMap map = iVar.f44486a;
        HashMap map2 = this.f44486a;
        if (map2.containsKey("note_id") != map.containsKey("note_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(iVar.a())) {
                return false;
            }
            if (map2.containsKey("page_id") != map.containsKey("page_id")) {
                return false;
            }
            if (b() != null) {
                if (!b().equals(iVar.b())) {
                    return false;
                }
                return true;
            }
            if (iVar.b() != null) {
                return false;
            }
            return true;
        }
        if (iVar.a() != null) {
            return false;
        }
        if (map2.containsKey("page_id") != map.containsKey("page_id")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(iVar.b())) {
                return false;
            }
            return true;
        }
        if (iVar.b() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_create_outline_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f44486a;
        if (map.containsKey("note_id")) {
            bundle.putString("note_id", (String) map.get("note_id"));
        }
        if (map.containsKey("page_id")) {
            bundle.putString("page_id", (String) map.get("page_id"));
        }
        return bundle;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((a() != null ? a().hashCode() : 0) + 31) * 31;
        if (b() != null) {
            iHashCode = b().hashCode();
        }
        return s.f.j(iHashCode2, iHashCode, 31, R.id.open_create_outline_dialog);
    }

    public final String toString() {
        return "OpenCreateOutlineDialog(actionId=2131363267){noteId=" + a() + ", pageId=" + b() + "}";
    }
}
