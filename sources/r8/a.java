package r8;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import na.gg;
import q8.c;
import t8.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f37964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f37965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f37967f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37969b;

    static {
        String strA = gg.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f37964c = strA;
        String strA2 = gg.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strA3 = gg.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f37965d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new c("proto"), new c("json"))));
        f37966e = new a(strA, null);
        f37967f = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.f37968a = str;
        this.f37969b = str2;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }
}
