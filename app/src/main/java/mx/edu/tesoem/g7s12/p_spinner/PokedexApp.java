package mx.edu.tesoem.g7s12.p_spinner;

import android.app.Application;
import com.google.android.material.color.DynamicColors;

/** Material You: obtiene los colores dinámicos del sistema Android 12+. */
public final class PokedexApp extends Application {
    @Override public void onCreate() {
        super.onCreate();
        DynamicColors.applyToActivitiesIfAvailable(this);
    }
}
