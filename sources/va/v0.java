package va;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f42909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f42912e;

    public v0(w0 w0Var, String str, boolean z5) {
        this.f42912e = w0Var;
        p9.e0.d(str);
        this.f42908a = str;
        this.f42909b = z5;
    }

    public final boolean a() {
        if (!this.f42910c) {
            this.f42910c = true;
            this.f42911d = this.f42912e.J().getBoolean(this.f42908a, this.f42909b);
        }
        return this.f42911d;
    }

    public final void b(boolean z5) {
        SharedPreferences.Editor editorEdit = this.f42912e.J().edit();
        editorEdit.putBoolean(this.f42908a, z5);
        editorEdit.apply();
        this.f42911d = z5;
    }
}
