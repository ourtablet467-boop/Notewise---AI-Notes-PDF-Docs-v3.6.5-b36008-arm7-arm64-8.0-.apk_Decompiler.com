package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43412a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public o(String str, String str2, String str3) {
        HashMap map = new HashMap();
        this.f43412a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"note_id\" is marked as non-null but was passed a null value.");
        }
        map.put("note_id", str);
        map.put("page_id", str2);
        map.put("search_keyword", str3);
    }

    public final String a() {
        return (String) this.f43412a.get("note_id");
    }

    public final String b() {
        return (String) this.f43412a.get("page_id");
    }

    public final String c() {
        return (String) this.f43412a.get("search_keyword");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        HashMap map = oVar.f43412a;
        HashMap map2 = this.f43412a;
        if (map2.containsKey("note_id") != map.containsKey("note_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(oVar.a())) {
                return false;
            }
            if (map2.containsKey("page_id") != map.containsKey("page_id")) {
                return false;
            }
            if (b() != null) {
                if (!b().equals(oVar.b())) {
                    return false;
                }
                if (map2.containsKey("search_keyword") != map.containsKey("search_keyword")) {
                    return false;
                }
                if (c() != null) {
                    if (!c().equals(oVar.c())) {
                        return false;
                    }
                    return true;
                }
                if (oVar.c() != null) {
                    return false;
                }
                return true;
            }
            if (oVar.b() != null) {
                return false;
            }
            if (map2.containsKey("search_keyword") != map.containsKey("search_keyword")) {
                return false;
            }
            if (c() != null) {
                if (!c().equals(oVar.c())) {
                    return false;
                }
                return true;
            }
            if (oVar.c() != null) {
                return false;
            }
            return true;
        }
        if (oVar.a() != null) {
            return false;
        }
        if (map2.containsKey("page_id") != map.containsKey("page_id")) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(oVar.b())) {
                return false;
            }
            if (map2.containsKey("search_keyword") != map.containsKey("search_keyword")) {
                return false;
            }
            if (c() != null) {
                if (!c().equals(oVar.c())) {
                    return false;
                }
                return true;
            }
            if (oVar.c() != null) {
                return false;
            }
            return true;
        }
        if (oVar.b() != null) {
            return false;
        }
        if (map2.containsKey("search_keyword") != map.containsKey("search_keyword")) {
            return false;
        }
        if (c() != null) {
            if (!c().equals(oVar.c())) {
                return false;
            }
            return true;
        }
        if (oVar.c() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.navigate_to_note_activity;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43412a;
        if (map.containsKey("note_id")) {
            bundle.putString("note_id", (String) map.get("note_id"));
        }
        if (map.containsKey("page_id")) {
            bundle.putString("page_id", (String) map.get("page_id"));
        }
        if (map.containsKey("search_keyword")) {
            bundle.putString("search_keyword", (String) map.get("search_keyword"));
        }
        return bundle;
    }

    public final int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((((a() != null ? a().hashCode() : 0) + 31) * 31) + (b() != null ? b().hashCode() : 0)) * 31;
        if (c() != null) {
            iHashCode = c().hashCode();
        }
        return s.f.j(iHashCode2, iHashCode, 31, R.id.navigate_to_note_activity);
    }

    public final String toString() {
        return "NavigateToNoteActivity(actionId=2131363063){noteId=" + a() + ", pageId=" + b() + ", searchKeyword=" + c() + "}";
    }
}
