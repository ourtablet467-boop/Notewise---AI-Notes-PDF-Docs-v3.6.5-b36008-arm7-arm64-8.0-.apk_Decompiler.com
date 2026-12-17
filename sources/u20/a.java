package u20;

import b10.e;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f40800e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f40804d;

    static {
        a("", null, null, b10.a.f2064e);
    }

    public a(String str, String str2, String str3, e eVar) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f40801a = str;
        this.f40802b = str2;
        this.f40803c = str3;
        if (eVar == null) {
            throw new NullPointerException("Null attributes");
        }
        this.f40804d = eVar;
    }

    public static a a(String str, String str2, String str3, e eVar) {
        Objects.requireNonNull(str, DiagnosticsEntry.NAME_KEY);
        Objects.requireNonNull(eVar, "attributes");
        return new a(str, str2, str3, eVar);
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            String str3 = aVar.f40803c;
            String str4 = aVar.f40802b;
            if (this.f40801a.equals(aVar.f40801a) && ((str = this.f40802b) != null ? str.equals(str4) : str4 == null) && ((str2 = this.f40803c) != null ? str2.equals(str3) : str3 == null) && this.f40804d.equals(aVar.f40804d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f40801a.hashCode() ^ 1000003) * 1000003;
        String str = this.f40802b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f40803c;
        return ((iHashCode2 ^ (str2 != null ? str2.hashCode() : 0)) * 1000003) ^ this.f40804d.hashCode();
    }

    public final String toString() {
        return "InstrumentationScopeInfo{name=" + this.f40801a + ", version=" + this.f40802b + ", schemaUrl=" + this.f40803c + ", attributes=" + this.f40804d + "}";
    }
}
