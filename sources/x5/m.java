package x5;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f45069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f45070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f45071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f45072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f45073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f45074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f45075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f45076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f45077j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f45078l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f45068a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new o(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new o(this);
    }
}
