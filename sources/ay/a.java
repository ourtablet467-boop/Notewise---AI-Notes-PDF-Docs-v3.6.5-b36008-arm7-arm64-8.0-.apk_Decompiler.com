package ay;

import android.util.Range;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Arrays;
import java.util.stream.Stream;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a {
    /* JADX INFO: Fake field, exist only in values array */
    VI("ar"),
    /* JADX INFO: Fake field, exist only in values array */
    CS("cs"),
    /* JADX INFO: Fake field, exist only in values array */
    DE("de"),
    /* JADX INFO: Fake field, exist only in values array */
    EL("el"),
    EN("en"),
    /* JADX INFO: Fake field, exist only in values array */
    ES("es"),
    /* JADX INFO: Fake field, exist only in values array */
    FA("fa"),
    /* JADX INFO: Fake field, exist only in values array */
    FR("fr"),
    /* JADX INFO: Fake field, exist only in values array */
    HU("hu"),
    /* JADX INFO: Fake field, exist only in values array */
    ID(DiagnosticsEntry.ID_KEY),
    /* JADX INFO: Fake field, exist only in values array */
    IT("it"),
    /* JADX INFO: Fake field, exist only in values array */
    JA("ja"),
    /* JADX INFO: Fake field, exist only in values array */
    KO("ko"),
    /* JADX INFO: Fake field, exist only in values array */
    NL("nl"),
    /* JADX INFO: Fake field, exist only in values array */
    PL("pl"),
    /* JADX INFO: Fake field, exist only in values array */
    TH("pt"),
    /* JADX INFO: Fake field, exist only in values array */
    VI("ru"),
    /* JADX INFO: Fake field, exist only in values array */
    TH("th"),
    /* JADX INFO: Fake field, exist only in values array */
    VI("tr"),
    /* JADX INFO: Fake field, exist only in values array */
    TH("uk"),
    /* JADX INFO: Fake field, exist only in values array */
    VI("vi"),
    ZH_HANS("zh-Hans"),
    ZH_HANT("zh-Hant");


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f1 f1783f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1785b;

    a(String str) {
        this.f1785b = str;
    }

    public static a a() {
        Range range = oz.a.f33645a;
        r0.d dVarB = j.m.b();
        String lowerCase = (!dVarB.f37219a.f37220a.isEmpty() ? dVarB.b(0) : oz.a.d()).toLanguageTag().toLowerCase();
        if (b(lowerCase) != null) {
            return b(lowerCase);
        }
        String str = lowerCase.split("[-_]")[0];
        if (b(str) != null) {
            return b(str);
        }
        if (str.equals("zh")) {
            if (!lowerCase.contains("hans")) {
                if (!lowerCase.contains("hant")) {
                    if (!lowerCase.contains("cn")) {
                        if (!lowerCase.contains("hk")) {
                            if (lowerCase.contains("tw")) {
                            }
                        }
                    }
                }
                return ZH_HANT;
            }
            return ZH_HANS;
        }
        return EN;
    }

    public static a b(String str) {
        for (a aVar : values()) {
            if (aVar.f1785b.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    static {
        Stream stream = Arrays.stream(values());
        int i11 = f1.f41183c;
        f1783f = (f1) stream.collect(uc.b0.f41128a);
    }
}
