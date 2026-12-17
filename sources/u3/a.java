package u3;

import cy.ppZw.ESQJm;
import java.util.Arrays;
import java.util.Objects;
import k2.g0;
import k2.i0;
import k2.s;
import k2.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements g0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f40812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f40813h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f40816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f40817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f40818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40819f;

    static {
        s sVar = new s();
        sVar.f25591n = i0.o("application/id3");
        f40812g = new t(sVar);
        s sVar2 = new s();
        sVar2.f25591n = i0.o("application/x-scte35");
        f40813h = new t(sVar2);
    }

    public a(String str, String str2, long j11, long j12, byte[] bArr) {
        this.f40814a = str;
        this.f40815b = str2;
        this.f40816c = j11;
        this.f40817d = j12;
        this.f40818e = bArr;
    }

    @Override // k2.g0
    public final byte[] c() {
        if (a() != null) {
            return this.f40818e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f40816c == aVar.f40816c && this.f40817d == aVar.f40817d && Objects.equals(this.f40814a, aVar.f40814a) && Objects.equals(this.f40815b, aVar.f40815b) && Arrays.equals(this.f40818e, aVar.f40818e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f40819f == 0) {
            String str = this.f40814a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f40815b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j11 = this.f40816c;
            int i11 = (iHashCode2 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f40817d;
            this.f40819f = Arrays.hashCode(this.f40818e) + ((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31);
        }
        return this.f40819f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f40814a + ", id=" + this.f40817d + ", durationMs=" + this.f40816c + ", value=" + this.f40815b;
    }

    @Override // k2.g0
    public final t a() {
        String str = this.f40814a;
        str.getClass();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -1468477611:
                if (str.equals("urn:scte:scte35:2014:bin")) {
                    b11 = 0;
                }
                break;
            case -795945609:
                if (str.equals("https://aomedia.org/emsg/ID3")) {
                    b11 = 1;
                }
                break;
            case 1303648457:
                if (str.equals(ESQJm.PEEg)) {
                    b11 = 2;
                }
                break;
        }
        switch (b11) {
            case 0:
                return f40813h;
            case 1:
            case 2:
                return f40812g;
            default:
                return null;
        }
    }
}
