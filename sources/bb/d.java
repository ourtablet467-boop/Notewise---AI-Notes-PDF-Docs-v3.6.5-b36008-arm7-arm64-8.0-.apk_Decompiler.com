package bb;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2603a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2604b;

    public d() {
        super(Matrix.class, "imageMatrixProperty");
        this.f2604b = new Matrix();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f2603a) {
            case 0:
                Matrix matrix = (Matrix) this.f2604b;
                matrix.set(((ImageView) obj).getImageMatrix());
                return matrix;
            default:
                ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
                return Float.valueOf(a.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f8996x0.getColorForState(extendedFloatingActionButton.getDrawableState(), ((sb.a) this.f2604b).f39168b.f8996x0.getDefaultColor()))));
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f2603a) {
            case 0:
                ((ImageView) obj).setImageMatrix((Matrix) obj2);
                break;
            default:
                ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) obj;
                Float f10 = (Float) obj2;
                int colorForState = extendedFloatingActionButton.f8996x0.getColorForState(extendedFloatingActionButton.getDrawableState(), ((sb.a) this.f2604b).f39168b.f8996x0.getDefaultColor());
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (a.a(0.0f, Color.alpha(colorForState) / 255.0f, f10.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
                if (f10.floatValue() != 1.0f) {
                    extendedFloatingActionButton.l(colorStateListValueOf);
                } else {
                    extendedFloatingActionButton.l(extendedFloatingActionButton.f8996x0);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(sb.a aVar) {
        super(Float.class, "LABEL_OPACITY_PROPERTY");
        this.f2604b = aVar;
    }
}
