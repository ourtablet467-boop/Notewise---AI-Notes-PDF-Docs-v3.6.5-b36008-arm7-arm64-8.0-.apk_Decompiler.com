package n;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import o.z;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f29535b;

    public e(Context context, a aVar) {
        this.f29534a = context;
        this.f29535b = aVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f29535b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f29535b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new z(this.f29534a, this.f29535b.c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f29535b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f29535b.e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f29535b.f29520b;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f29535b.f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f29535b.f29521c;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f29535b.h();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f29535b.i();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f29535b.j(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f29535b.l(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f29535b.f29520b = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f29535b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z5) {
        this.f29535b.p(z5);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i11) {
        this.f29535b.k(i11);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i11) {
        this.f29535b.m(i11);
    }
}
