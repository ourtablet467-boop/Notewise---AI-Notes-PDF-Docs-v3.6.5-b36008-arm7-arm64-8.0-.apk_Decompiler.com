package sb;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f39174b;

    public /* synthetic */ b(Object obj, int i11) {
        this.f39173a = i11;
        this.f39174b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f39173a) {
            case 1:
                return ((Drawable.ConstantState) this.f39174b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f39173a) {
            case 0:
                return 0;
            case 1:
                return ((Drawable.ConstantState) this.f39174b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f39173a) {
            case 0:
                return (c) this.f39174b;
            case 1:
                x5.e eVar = new x5.e(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f39174b).newDrawable();
                eVar.f45029b = drawableNewDrawable;
                drawableNewDrawable.setCallback(eVar.f45028g);
                return eVar;
            default:
                return new z7.b(this);
        }
    }

    public b(c cVar) {
        this.f39173a = 0;
        this.f39174b = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.f39173a) {
            case 1:
                x5.e eVar = new x5.e(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f39174b).newDrawable(resources);
                eVar.f45029b = drawableNewDrawable;
                drawableNewDrawable.setCallback(eVar.f45028g);
                return eVar;
            case 2:
                return new z7.b(this);
            default:
                return super.newDrawable(resources);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f39173a) {
            case 1:
                x5.e eVar = new x5.e(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f39174b).newDrawable(resources, theme);
                eVar.f45029b = drawableNewDrawable;
                drawableNewDrawable.setCallback(eVar.f45028g);
                return eVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
