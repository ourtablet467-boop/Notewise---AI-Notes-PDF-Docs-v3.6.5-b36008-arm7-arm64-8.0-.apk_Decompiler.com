package ew;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f18656a = new HashMap();

    public final String a() {
        return (String) this.f18656a.get("audio_id");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f18656a.containsKey("audio_id") != wVar.f18656a.containsKey("audio_id")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(wVar.a())) {
                return false;
            }
            return true;
        }
        if (wVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        return "RenameAudioDialogFragmentArgs{audioId=" + a() + "}";
    }
}
