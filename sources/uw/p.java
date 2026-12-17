package uw;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f41700a = new HashMap();

    public final String a() {
        return (String) this.f41700a.get("verify_password_request");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f41700a.containsKey("verify_password_request") != pVar.f41700a.containsKey("verify_password_request")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(pVar.a())) {
                return false;
            }
            return true;
        }
        if (pVar.a() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        return "VerifyPasswordDialogFragmentArgs{verifyPasswordRequest=" + a() + "}";
    }
}
