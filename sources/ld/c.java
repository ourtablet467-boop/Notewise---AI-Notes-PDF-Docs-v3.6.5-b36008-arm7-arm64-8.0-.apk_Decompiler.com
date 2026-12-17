package ld;

import com.google.firebase.FirebaseException;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FirebaseException f27646b;

    public c(String str, FirebaseException firebaseException) {
        e0.d(str);
        this.f27645a = str;
        this.f27646b = firebaseException;
    }

    public static c a(b bVar) {
        e0.g(bVar);
        return new c(bVar.f27642a, null);
    }
}
