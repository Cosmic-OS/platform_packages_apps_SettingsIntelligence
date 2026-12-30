/*
 * SPDX-FileCopyrightText: Cosmic-OS
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.settings.intelligence;

import android.app.Activity;
import android.app.Application;
import android.view.View;
import android.view.ViewGroup;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import app.cosmic.core.Globe;
import app.cosmic.glass.GlassKind;
import app.cosmic.pages.CosmicPages;
import app.cosmic.pages.Dresser;
import app.cosmic.pages.PageBook;
import app.cosmic.pages.PageHero;

import com.android.settings.intelligence.search.SearchFragment;

/** Puts the search of Settings under the sky of the theme, like Settings itself. */
public class SettingsIntelligenceApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        CosmicPages.install(this, new SearchPage());
    }

    private static class SearchPage implements PageBook {
        /** It is about everything, so it has the system's planet. */
        private final Globe mPlanet = PageHero.Companion.planet(0xFFC4CAD8, 11);

        @Override
        public Globe planetOf(Activity activity, Fragment fragment) {
            return mPlanet;
        }

        @Override
        public boolean dress(Activity activity, Fragment fragment, View view, Dresser dresser) {
            if (!(fragment instanceof SearchFragment)) {
                return false;
            }
            final float density = view.getResources().getDisplayMetrics().density;
            dresser.glass(view.findViewById(R.id.search_bar), 36, GlassKind.CARD);

            // The results are on one pane, which is only as high as they are.
            final View list = view.findViewById(R.id.list_results);
            final ViewGroup.MarginLayoutParams room =
                    (ViewGroup.MarginLayoutParams) list.getLayoutParams();
            final int side = (int) (16 * density);
            room.setMargins(side, (int) (12 * density), side, 0);
            list.setLayoutParams(room);
            list.setClipToOutline(true);
            dresser.glass(list, 26, GlassKind.CARD);
            ViewCompat.setOnApplyWindowInsetsListener(list, null);
            ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.layout_results),
                    (results, windowInsets) -> {
                        final Insets bars = windowInsets.getInsets(
                                WindowInsetsCompat.Type.systemBars()
                                        | WindowInsetsCompat.Type.displayCutout());
                        results.setPadding(0, 0, 0, bars.bottom);
                        return windowInsets;
                    });

            final View nothing = view.findViewById(R.id.no_results_layout);
            dresser.wear(nothing, () -> {
                dresser.ink(nothing);
                return kotlin.Unit.INSTANCE;
            });
            return true;
        }
    }
}
