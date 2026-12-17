package l0;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f26879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f26880b;

    public i(Resources resources, Resources.Theme theme) {
        this.f26879a = resources;
        this.f26880b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f26879a.equals(iVar.f26879a) && Objects.equals(this.f26880b, iVar.f26880b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f26879a, this.f26880b);
    }
}
