package s;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f38449b;

    public e(int i11, CharSequence charSequence) {
        this.f38448a = i11;
        this.f38449b = charSequence;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f38448a == eVar.f38448a) {
                CharSequence charSequence = eVar.f38449b;
                String string = null;
                CharSequence charSequence2 = this.f38449b;
                String string2 = charSequence2 != null ? charSequence2.toString() : null;
                if (charSequence != null) {
                    string = charSequence.toString();
                }
                if (string2 != null || string != null) {
                    if (string2 != null && string2.equals(string)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f38448a);
        CharSequence charSequence = this.f38449b;
        return Arrays.hashCode(new Object[]{numValueOf, charSequence != null ? charSequence.toString() : null});
    }
}
