package n;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f29522f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f29524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f29525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f29526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f29527e;

    public c(Context context, int i11) {
        super(context);
        this.f29523a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void a(Configuration configuration) {
        if (this.f29527e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f29526d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f29526d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f29524b == null) {
            this.f29524b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f29524b.setTo(theme);
            }
        }
        this.f29524b.applyStyle(this.f29523a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f29527e == null) {
            Configuration configuration = this.f29526d;
            if (configuration != null) {
                if (f29522f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f29522f = configuration2;
                }
                if (!configuration.equals(f29522f)) {
                    this.f29527e = createConfigurationContext(this.f29526d).getResources();
                }
            }
            this.f29527e = super.getResources();
        }
        return this.f29527e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f29525c == null) {
            this.f29525c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f29525c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f29524b;
        if (theme != null) {
            return theme;
        }
        if (this.f29523a == 0) {
            this.f29523a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f29524b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i11) {
        if (this.f29523a != i11) {
            this.f29523a = i11;
            b();
        }
    }
}
