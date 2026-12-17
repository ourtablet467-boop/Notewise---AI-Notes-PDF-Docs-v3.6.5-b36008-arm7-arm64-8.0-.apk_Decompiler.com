package ch;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4279a;

    public a(List list) {
        this.f4279a = list;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (this.f4279a.equals(((a) obj).f4279a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4279a.hashCode();
    }

    public final String toString() {
        return "RecognitionResult: ".concat(String.valueOf(this.f4279a.toString()));
    }
}
