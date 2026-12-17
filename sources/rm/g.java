package rm;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p40.a0;
import p40.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class g implements Parcelable, Serializable {
    public static final f CREATOR = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f38312c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f38313b;

    static {
        a0.a();
        f38312c = new g(t.f34278b);
    }

    public g(Map data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f38313b = data;
    }

    public final String a() {
        Map map = this.f38313b;
        if (map.isEmpty()) {
            return "{}";
        }
        String string = new JSONObject(a0.n(map)).toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.tonyodev.fetch2core.Extras");
        return Intrinsics.areEqual(this.f38313b, ((g) obj).f38313b);
    }

    public int hashCode() {
        return this.f38313b.hashCode();
    }

    public String toString() {
        return a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(new HashMap(this.f38313b));
    }
}
