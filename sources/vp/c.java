package vp;

import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.util.Objects;
import s.f;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f43528d = new c(null, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f43529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f43530c;

    public c(f1 f1Var, f1 f1Var2) {
        this.f43529b = f1Var;
        this.f43530c = f1Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (Objects.equals(this.f43529b, cVar.f43529b) && Objects.equals(this.f43530c, cVar.f43530c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43530c) + (Objects.hashCode(this.f43529b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f43529b, this.f43530c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(c.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(pXMeoIIoiRI.twrE);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
