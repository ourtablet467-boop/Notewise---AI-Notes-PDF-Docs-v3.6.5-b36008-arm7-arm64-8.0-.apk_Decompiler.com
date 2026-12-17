package b10;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2082b;

    public /* synthetic */ h(Object obj, int i11) {
        this.f2081a = i11;
        this.f2082b = obj;
    }

    @Override // b10.i
    public final String a() {
        switch (this.f2081a) {
            case 0:
                return (String) ((List) this.f2082b).stream().map(new ap.e(27)).collect(Collectors.joining(", ", "[", "]"));
            case 1:
                return (String) ((List) this.f2082b).stream().map(new ap.e(28)).collect(Collectors.joining(", ", "[", "]"));
            default:
                return (String) this.f2082b;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f2081a) {
            case 0:
                if (this == obj) {
                    return true;
                }
                return (obj instanceof i) && Objects.equals((List) this.f2082b, ((i) obj).getValue());
            case 1:
                if (this == obj) {
                    return true;
                }
                return (obj instanceof i) && Objects.equals((List) this.f2082b, ((i) obj).getValue());
            default:
                if (this == obj) {
                    return true;
                }
                return (obj instanceof i) && Objects.equals((String) this.f2082b, ((i) obj).getValue());
        }
    }

    @Override // b10.i
    public final int getType() {
        switch (this.f2081a) {
            case 0:
                return 6;
            case 1:
                return 5;
            default:
                return 1;
        }
    }

    @Override // b10.i
    public final Object getValue() {
        switch (this.f2081a) {
            case 0:
                return (List) this.f2082b;
            case 1:
                return (List) this.f2082b;
            default:
                return (String) this.f2082b;
        }
    }

    public final int hashCode() {
        switch (this.f2081a) {
            case 0:
                return ((List) this.f2082b).hashCode();
            case 1:
                return ((List) this.f2082b).hashCode();
            default:
                return ((String) this.f2082b).hashCode();
        }
    }

    public final String toString() {
        switch (this.f2081a) {
            case 0:
                return "KeyValueList{" + a() + "}";
            case 1:
                return "ValueArray{" + a() + "}";
            default:
                return a2.b.k(new StringBuilder("ValueString{"), (String) this.f2082b, "}");
        }
    }
}
