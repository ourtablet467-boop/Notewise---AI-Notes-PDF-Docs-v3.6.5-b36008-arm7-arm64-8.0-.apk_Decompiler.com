package uq;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Arrays;
import java.util.stream.Stream;
import uc.b0;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a {
    /* JADX INFO: Fake field, exist only in values array */
    VI("ar", false),
    /* JADX INFO: Fake field, exist only in values array */
    TH("cs", true),
    /* JADX INFO: Fake field, exist only in values array */
    UK("de", true),
    /* JADX INFO: Fake field, exist only in values array */
    EL("el", false),
    /* JADX INFO: Fake field, exist only in values array */
    ES("en", true),
    /* JADX INFO: Fake field, exist only in values array */
    ES("es", true),
    /* JADX INFO: Fake field, exist only in values array */
    FA("fa", false),
    /* JADX INFO: Fake field, exist only in values array */
    FR("fr", true),
    /* JADX INFO: Fake field, exist only in values array */
    HU("hu", true),
    /* JADX INFO: Fake field, exist only in values array */
    ID(DiagnosticsEntry.ID_KEY, true),
    /* JADX INFO: Fake field, exist only in values array */
    IT("it", true),
    JA("ja", true),
    KO("ko", true),
    /* JADX INFO: Fake field, exist only in values array */
    NL("nl", true),
    /* JADX INFO: Fake field, exist only in values array */
    PL("pl", true),
    /* JADX INFO: Fake field, exist only in values array */
    UK("pt", true),
    /* JADX INFO: Fake field, exist only in values array */
    VI("ru", false),
    /* JADX INFO: Fake field, exist only in values array */
    TH("th", false),
    /* JADX INFO: Fake field, exist only in values array */
    VI("tr", true),
    /* JADX INFO: Fake field, exist only in values array */
    UK("uk", false),
    /* JADX INFO: Fake field, exist only in values array */
    VI("vi", true),
    ZH_HANS("zh-Hans", true),
    ZH_HANT("zh-Hant", true);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f1 f41512h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f41514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f41515c;

    a(String str, boolean z5) {
        this.f41514b = str;
        this.f41515c = z5;
    }

    public static a a(String str) {
        if (str == null) {
            return null;
        }
        for (a aVar : values()) {
            if (aVar.f41514b.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    static {
        Stream stream = Arrays.stream(values());
        int i11 = f1.f41183c;
        f41512h = (f1) stream.collect(b0.f41128a);
    }
}
