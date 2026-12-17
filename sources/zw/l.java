package zw;

import com.revenuecat.purchases.Package;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f48108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f48109c;

    public /* synthetic */ l(String str, int i11) {
        this.f48108b = i11;
        this.f48109c = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f48108b) {
            case 0:
                return ((Package) obj).getIdentifier().equals(this.f48109c);
            case 1:
                return ((dx.c) obj).x().equals(this.f48109c);
            default:
                dx.c cVar = (dx.c) obj;
                String str = this.f48109c;
                int length = str.length();
                int iCharCount = 0;
                while (iCharCount < length) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (!Character.isWhitespace(iCodePointAt)) {
                        if (!cVar.z().contains(str)) {
                            break;
                        }
                        return true;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                return false;
        }
    }
}
