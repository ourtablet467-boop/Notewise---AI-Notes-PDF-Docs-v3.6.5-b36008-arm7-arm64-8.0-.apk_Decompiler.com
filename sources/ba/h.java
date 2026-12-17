package ba;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.sb;
import ia.v;
import ia.z;
import java.util.Arrays;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends q9.a {
    public static final Parcelable.Creator<h> CREATOR = new android.support.v4.media.a(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f2583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f2584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f2585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f2586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f2587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2588i;

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    /* JADX WARN: Code duplicated, block: B:37:0x004b  */
    public h(String str, String str2, byte[] bArr, d dVar, c cVar, e eVar, a aVar, String str3) {
        boolean z5;
        v vVarG = bArr == null ? null : v.g(bArr.length, bArr);
        boolean z11 = false;
        if (dVar == null || cVar != null || eVar != null) {
            if (dVar != null || cVar == null || eVar != null) {
                if (dVar != null || cVar != null || eVar == null) {
                    z5 = false;
                }
                e0.a("Must provide a response object.", z5);
                if (eVar == null || (str != null && vVarG != null)) {
                    z11 = true;
                }
                e0.a("Must provide id and rawId if not an error response.", z11);
                this.f2581b = str;
                this.f2582c = str2;
                this.f2583d = vVarG;
                this.f2584e = dVar;
                this.f2585f = cVar;
                this.f2586g = eVar;
                this.f2587h = aVar;
                this.f2588i = str3;
            }
        }
        z5 = true;
        e0.a("Must provide a response object.", z5);
        if (eVar == null) {
            z11 = true;
        } else {
            z11 = true;
        }
        e0.a("Must provide id and rawId if not an error response.", z11);
        this.f2581b = str;
        this.f2582c = str2;
        this.f2583d = vVarG;
        this.f2584e = dVar;
        this.f2585f = cVar;
        this.f2586g = eVar;
        this.f2587h = aVar;
        this.f2588i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (e0.k(this.f2581b, hVar.f2581b) && e0.k(this.f2582c, hVar.f2582c) && e0.k(this.f2583d, hVar.f2583d) && e0.k(this.f2584e, hVar.f2584e) && e0.k(this.f2585f, hVar.f2585f) && e0.k(this.f2586g, hVar.f2586g) && e0.k(this.f2587h, hVar.f2587h) && e0.k(this.f2588i, hVar.f2588i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2581b, this.f2582c, this.f2583d, this.f2585f, this.f2584e, this.f2586g, this.f2587h, this.f2588i});
    }

    public final String toString() {
        v vVar = this.f2583d;
        String strB = w9.b.b(vVar == null ? null : vVar.h());
        String strValueOf = String.valueOf(this.f2584e);
        String strValueOf2 = String.valueOf(this.f2585f);
        String strValueOf3 = String.valueOf(this.f2586g);
        String strValueOf4 = String.valueOf(this.f2587h);
        StringBuilder sbY = k2.a.Y("PublicKeyCredential{\n id='", this.f2581b, "', \n type='", this.f2582c, "', \n rawId=");
        a2.b.q(sbY, strB, ", \n registerResponse=", strValueOf, ", \n signResponse=");
        a2.b.q(sbY, strValueOf2, ", \n errorResponse=", strValueOf3, ", \n extensionsClientOutputs=");
        return s.f.q(sbY, strValueOf4, ", \n authenticatorAttachment='", this.f2588i, "'}");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        z.f23278a.getClass();
        if (ia.a.f23226b == null) {
            ia.a.f23226b = new sb();
        }
        synchronized (ia.a.f23225a) {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }
}
