/*
 *    MedicLog - a simple app for recording medical measurements
 *
 *    This program is free software: you can redistribute it and/or modify
 *    it under the terms of the GNU General Public License as published by
 *    the Free Software Foundation, either version 3 of the License, or
 *    (at your option) any later version.
 *
 *    This program is distributed in the hope that it will be useful,
 *    but WITHOUT ANY WARRANTY; without even the implied warranty of
 *    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *    GNU General Public License for more details.
 *
 *    You should have received a copy of the GNU General Public License
 *    along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.paladyn.mediclog;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/**
 * From Android 15 (targetSdk 35) apps are drawn edge to edge: the content goes behind the
 * status bar, the action bar, the navigation bar and the keyboard. This pads the activity's
 * content so nothing is hidden behind them.
 */
final class SystemBarInsets {

    private SystemBarInsets() {
    }

    static void apply(Activity activity) {
        if (Build.VERSION.SDK_INT < 35) {
            return; // older versions already keep content clear of the system bars
        }
        View content = activity.findViewById(android.R.id.content);
        content.setOnApplyWindowInsetsListener((view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(
                    WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Insets ime = windowInsets.getInsets(WindowInsets.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, Math.max(bars.bottom, ime.bottom));
            return windowInsets;
        });
    }
}
